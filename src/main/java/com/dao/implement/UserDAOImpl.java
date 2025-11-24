package com.dao.implement;

import com.config.JpaConfig;
import com.dao.UserDAO;
import com.entity.Category;
import com.entity.User;
import extension.AbstractCrudRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;

import java.util.List;

public class UserDAOImpl  extends AbstractCrudRepository<User,Integer> implements UserDAO {

    public UserDAOImpl(EntityManager entityManager) {
        super(entityManager, User.class);
    }


    @Override
    public User findByEmail(String email) {
        String jpql = "SELECT u FROM User u WHERE u.email = :email";
        List<User> results = entityManager.createQuery(jpql, User.class)
                .setParameter("email", email)
                .getResultList();
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public User login(String email, String password) {
        String jpql = "SELECT u FROM User u WHERE u.email = :email AND u.password = :password";
        try {
            return entityManager
                    .createQuery(jpql, User.class)
                    .setParameter("email", email)
                    .setParameter("password", password)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
