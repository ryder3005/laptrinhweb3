package com.dao.implement;

import com.config.JpaConfig;
import com.dao.CategoryDAO;
import com.entity.Category;
import com.entity.User;
import extension.CrudRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceContext;
import extension.AbstractCrudRepository;
import java.util.List;

public class CategoryDAOImpl extends AbstractCrudRepository<Category, Integer> implements CategoryDAO {

    EntityManager entityManager;
    public CategoryDAOImpl(EntityManager entityManager) {
        super(entityManager, Category.class);
        this.entityManager = entityManager;
    }

    @Override
    public List<Category> findByUserId(int userId) {
        String jpql = "SELECT c FROM Category c WHERE c.user.id = :userId";
        return entityManager
                .createQuery(jpql, Category.class)
                .setParameter("userId", userId)
                .getResultList();
    }
}
