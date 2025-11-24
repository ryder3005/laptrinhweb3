package com.dao;


import com.entity.Category;
import com.entity.User;
import extension.CrudRepository;

import java.util.List;

public interface CategoryDAO extends CrudRepository<Category, Integer> {
    List<Category> findByUserId(int userId);
}
