package com.service.implement;

import com.dao.UserDAO;
import com.dao.implement.UserDAOImpl;
import com.entity.User;
import com.service.UserService;
import extension.AbstractCrudService;
import extension.CrudRepository;
import extension.CrudService;
import jakarta.persistence.EntityManager;

import java.util.List;

public class UserServiceImpl extends AbstractCrudService<User, Integer> implements UserService{

    UserDAO userDAO=null;
    public UserServiceImpl(EntityManager entityManager) {
        super(new UserDAOImpl(entityManager));
        this.userDAO = (UserDAO) super.repository;  // Gán lại repository vào userDAO
    }

    @Override
    public User findByEmail(String email) {
        return userDAO.findByEmail(email);
    }

    @Override
    public User login(String email, String password) {
        return userDAO.login(email, password);
    }


}
