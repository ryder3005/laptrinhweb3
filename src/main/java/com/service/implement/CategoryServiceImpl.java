package com.service.implement;

import com.dao.CategoryDAO;
import com.dao.implement.CategoryDAOImpl;
import com.entity.Category;
import com.entity.User;
import extension.AbstractCrudService;
import jakarta.persistence.EntityManager;

import java.util.List;

public class CategoryServiceImpl extends AbstractCrudService<Category,Integer> implements com.service.CategoryService {

    CategoryDAO categoryDAO=null;
    public CategoryServiceImpl(EntityManager entityManager) {
        super(new CategoryDAOImpl(entityManager));
        categoryDAO=new CategoryDAOImpl(entityManager);
    }

    @Override
    public List<Category> findByUserId(int userId) {
        return categoryDAO.findByUserId(userId);
    }

    @Override
    public List<Category> getCategoriesByRole(User user) {
        if (user.getRoleId() == 3) { // Admin
            return findAll(); // Xem tất cả
        } else if (user.getRoleId() == 2) { // Manager
            return categoryDAO.findByUserId(user.getId()); // Chỉ xem category chính mình
        } else { // User
            return findAll(); // User chỉ xem, không CRUD
        }
    }
}
