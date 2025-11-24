package com;
import com.config.JpaConfig;
import com.dao.CategoryDAO;
import com.dao.UserDAO;
import com.dao.implement.CategoryDAOImpl;
import com.dao.implement.UserDAOImpl;
import com.entity.Category;
import com.entity.Product;
import com.entity.User;
import com.service.UserService;
import com.service.implement.UserServiceImpl;
import jakarta.persistence.*;
public class Main {
    public static void main(String[] args) {
        EntityManager em = JpaConfig.getEntityManager();
//
        em.getTransaction().begin();
//        User u = new User();
//        u.setName("trung");
//        u.setEmail("trung2@gmail.com");
//        u.setPassword("123456");
//
//        u.setRoleId(3);
//        em.persist(u);
//        em.getTransaction().commit();
//        em.close();
//
//        JpaConfig.close();
//        UserDAO userDAO= new UserDAOImpl();
        UserDAO userDAO = new UserDAOImpl(em);
        User user =userDAO.findById(1);

        CategoryDAO categoryDAO = new CategoryDAOImpl(em);
//        Category category =new Category();
//        category.setName("newcate");
//        category.setUser(user);
//        categoryDAO.save(category);
        em.getTransaction().commit();
        em.close();
//        System.out.println(category);
        System.out.println(user);

//        user.getCategories();

//        System.out.println(user);


    }
}
