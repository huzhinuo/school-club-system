package com.schoolclub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.schoolclub.common.Result;
import com.schoolclub.entity.User;

import javax.servlet.http.HttpSession;

public interface UserService extends IService<User> {
    Result<User> login(String username, String password, HttpSession session);
    Result<User> register(User user);
    Result<String> logout(HttpSession session);
    Result<User> updateProfile(User user, HttpSession session);
}
