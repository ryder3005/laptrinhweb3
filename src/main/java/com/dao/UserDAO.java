package com.dao;

import com.entity.User;
import com.service.UserService;
import extension.CrudRepository;

import java.util.List;

public interface UserDAO extends CrudRepository<User, Integer> {
    User findByEmail(String email);
    User login(String email, String password);
}
