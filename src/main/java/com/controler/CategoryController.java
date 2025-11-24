package com.controler;

import com.entity.Category;
import com.entity.User;
import com.service.CategoryService;
import com.service.implement.CategoryServiceImpl;
import jakarta.persistence.EntityManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = {"/user/home", "/manager/home", "/admin/home"})
public class CategoryController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        User currentUser = (User) session.getAttribute("account");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // Lấy EntityManager từ nguồn khác (ví dụ: EMF)
        EntityManager entityManager = (EntityManager) req.getAttribute("em");
        CategoryServiceImpl categoryService = new CategoryServiceImpl(entityManager);

        try {
            String action = req.getParameter("action");

            if ("view".equals(action)) {
                handleView(req, resp, currentUser, categoryService);
                return;
            }

            // Lấy danh sách category theo role
            List<Category> categories = categoryService.getCategoriesByRole(currentUser);
            req.setAttribute("categories", categories);
            req.setAttribute("currentUser", currentUser);
            System.out.println(req.getServletPath());
            req.setAttribute("originalServletPath", req.getServletPath());
            req.getRequestDispatcher("/views/category-list.jsp").forward(req, resp);

        } finally {
//            entityManager.close();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("originalServletPath", req.getServletPath());
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession(false);
        if (session == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        User currentUser = (User) session.getAttribute("account");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        EntityManager entityManager = (EntityManager)req.getAttribute("em");
        CategoryServiceImpl categoryService = new CategoryServiceImpl(entityManager);

        String action = req.getParameter("action");

        try {


            switch (action) {
                case "add":
                    handleAdd(req, currentUser, categoryService);
                    break;
                case "update":
                    handleUpdate(req, currentUser, categoryService);
                    break;
                case "delete":
                    handleDelete(req, currentUser, categoryService);
                    break;
                default:
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Action không hợp lệ!");
                    return;
            }



        } catch (SecurityException e) {
            entityManager.getTransaction().rollback();
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, e.getMessage());
            return;

        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Lỗi xử lý: " + e.getMessage());
            return;

        } finally {
            entityManager.close();
        }

        // Redirect về đúng trang theo role
        String rolePrefix = getRolePrefix(currentUser.getRoleId());
        resp.sendRedirect(req.getContextPath() + rolePrefix + "/home");
    }

    // 🟢 CREATE
    private void handleAdd(HttpServletRequest req, User currentUser,
                           CategoryServiceImpl categoryService) {
        String name = req.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên category không được để trống!");
        }

        Category category = new Category();
        category.setName(name.trim());
        category.setUser(currentUser);

        categoryService.save(category);
    }

    // 🔵 VIEW
    private void handleView(HttpServletRequest req, HttpServletResponse resp,
                            User currentUser, CategoryServiceImpl categoryService)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");
        if (idParam == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID không hợp lệ!");
            return;
        }

        int id = Integer.parseInt(idParam);
        Category category = categoryService.findById(id);

        if (category == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Category không tồn tại!");
            return;
        }

        // Kiểm tra quyền xem
        if (!canView(category, currentUser)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Bạn không có quyền xem!");
            return;
        }

        req.setAttribute("category", category);
        req.getRequestDispatcher("/views/category-detail.jsp").forward(req, resp);
    }

    // 🟡 UPDATE
    private void handleUpdate(HttpServletRequest req, User currentUser,
                              CategoryServiceImpl categoryService) {
        String idParam = req.getParameter("id");
        String name = req.getParameter("name");

        if (idParam == null || name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Dữ liệu không hợp lệ!");
        }

        int id = Integer.parseInt(idParam);
        Category category = categoryService.findById(id);

        if (category == null) {
            throw new IllegalArgumentException("Category không tồn tại!");
        }

        if (!canModify(category, currentUser)) {
            throw new SecurityException("Bạn không có quyền sửa category này!");
        }

        category.setName(name.trim());
        categoryService.update(category);
    }

    // 🔴 DELETE
    private void handleDelete(HttpServletRequest req, User currentUser,
                              CategoryServiceImpl categoryService) {
        String idParam = req.getParameter("id");
        if (idParam == null) {
            throw new IllegalArgumentException("ID không hợp lệ!");
        }

        int id = Integer.parseInt(idParam);
        Category category = categoryService.findById(id);

        if (category == null) {
            throw new IllegalArgumentException("Category không tồn tại!");
        }

        if (!canModify(category, currentUser)) {
            throw new SecurityException("Bạn không có quyền xóa category này!");
        }

        categoryService.delete(id);
    }

    // 🔐 Kiểm tra quyền XEM
    private boolean canView(Category category, User currentUser) {
        int roleId = currentUser.getRoleId();

        // Admin xem tất cả
        if (roleId == 3) return true;

        // User chỉ xem của mình
        if (roleId == 1) {
            return category.getUser().getId() == currentUser.getId();
        }

        // Manager xem của mình
        if (roleId == 2) {
            return category.getUser().getId() == currentUser.getId();
        }

        return false;
    }

    // 🔐 Kiểm tra quyền SỬA/XÓA
    private boolean canModify(Category category, User currentUser) {
        int roleId = currentUser.getRoleId();

        // Admin sửa/xóa tất cả
        if (roleId == 3) return true;

        // User và Manager chỉ sửa/xóa của mình
        return category.getUser().getId() == currentUser.getId();
    }

    // 🎯 Lấy prefix URL theo roleId
    private String getRolePrefix(int roleId) {
        switch (roleId) {
            case 1: return "/user";
            case 2: return "/manager";
            case 3: return "/admin";
            default: return "/user";
        }
    }
}