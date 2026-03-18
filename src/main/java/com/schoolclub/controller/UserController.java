package com.schoolclub.controller;

import com.schoolclub.common.Constants;
import com.schoolclub.common.Result;
import com.schoolclub.entity.User;
import com.schoolclub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<User> login(@RequestParam String username, @RequestParam String password, HttpSession session) {
        return userService.login(username, password, session);
    }

    @PostMapping("/register")
    public Result<User> register(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/logout")
    public Result<String> logout(HttpSession session) {
        return userService.logout(session);
    }
    
    @GetMapping("/me")
    public Result<User> me(HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        if (user == null) {
            return Result.error(401, "Not logged in");
        }
        return Result.success(user);
    }

    @PostMapping("/update")
    public Result<User> update(@RequestBody User user, HttpSession session) {
        return userService.updateProfile(user, session);
    }
}
