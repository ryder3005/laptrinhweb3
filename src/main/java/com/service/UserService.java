package com.service;

import com.entity.User;
import extension.CrudService;

import java.util.List;

public interface UserService  extends CrudService <User, Integer> {
    User findByEmail(String email);
    User login(String email, String password);
}
