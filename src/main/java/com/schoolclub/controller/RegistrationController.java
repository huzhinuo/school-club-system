package com.schoolclub.controller;

import com.schoolclub.common.Constants;
import com.schoolclub.common.Result;
import com.schoolclub.entity.Activity;
import com.schoolclub.entity.User;
import com.schoolclub.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("/api/registration")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @PostMapping("/signup")
    public Result<String> signup(@RequestParam Long activityId, HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        if (user == null) {
            return Result.error(401, "Not logged in");
        }
        return registrationService.register(activityId, user.getId());
    }

    @PostMapping("/signin")
    public Result<String> signin(@RequestParam Long activityId, HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        if (user == null) {
            return Result.error(401, "Not logged in");
        }
        return registrationService.signIn(activityId, user.getId());
    }

    @GetMapping("/my")
    public Result<List<Activity>> myRegistrations(HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        if (user == null) {
            return Result.error(401, "Not logged in");
        }
        return registrationService.getUserActivities(user.getId());
    }
    
    @PostMapping("/cancel")
    public Result<String> cancel(@RequestParam Long activityId, HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        if (user == null) {
            return Result.error(401, "Not logged in");
        }
        return registrationService.cancel(activityId, user.getId());
    }
}
