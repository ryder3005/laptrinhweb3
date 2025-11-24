package com.service;

import com.entity.Category;
import com.entity.User;
import extension.AbstractCrudService;
import extension.CrudService;

import java.util.List;

public interface CategoryService extends CrudService<Category, Integer> {
    List<Category> findByUserId(int userId);
    List<Category> getCategoriesByRole(User user);
}
