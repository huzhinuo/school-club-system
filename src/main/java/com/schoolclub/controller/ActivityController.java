package com.schoolclub.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.schoolclub.common.Constants;
import com.schoolclub.common.Result;
import com.schoolclub.dto.ActivityDTO;
import com.schoolclub.entity.Activity;
import com.schoolclub.entity.User;
import com.schoolclub.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/activity")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    @PostMapping("/create")
    public Result<Activity> create(@RequestBody Activity activity, HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        if (user == null) { // 应由拦截器处理，但再次检查
            return Result.error(401, "Not logged in");
        }
        if (user.getRole() == 0) {
             return Result.error(403, "Students cannot create activities");
        }
        // 如果是社团管理员 (role=1) 或系统管理员 (role=2)
        // 如果为空，设置默认 clubId，仅为了满足约束或逻辑
        if (activity.getClubId() == null) {
             activity.setClubId(1L); // 默认社团 ID 1
        }
        return activityService.createActivity(activity);
    }

    @PostMapping("/updateStatus")
    public Result<String> updateStatus(@RequestParam Long id, @RequestParam Integer status, HttpSession session) {
         User user = (User) session.getAttribute(Constants.SESSION_USER);
         // 权限检查逻辑...
        return activityService.updateStatus(id, status);
    }

    @GetMapping("/{id}")
    public Result<ActivityDTO> getDetail(@PathVariable Long id) {
        return activityService.getDetail(id);
    }

    @GetMapping("/list")
    public Result<Page<Activity>> list(@RequestParam(required = false) String title,
                                       @RequestParam(required = false) Integer status,
                                       @RequestParam(defaultValue = "1") Integer page,
                                       @RequestParam(defaultValue = "10") Integer size,
                                       HttpSession session) {
        // 如果用户是学生或未登录，并且未请求特定状态，则强制 status=2 (已发布)
        // 或者严格强制：学生只能看到已发布的内容。
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        if (user == null || user.getRole() == 0) {
            status = 2; // 仅已发布
        }
        return activityService.search(title, status, page, size);
    }

    @PostMapping("/update")
    public Result<Activity> update(@RequestBody Activity activity, HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        if (user == null) {
            return Result.error(401, "Not logged in");
        }
        // 仅管理员（角色 1 或 2）可以更新活动
        if (user.getRole() == 0) {
            return Result.error(403, "Permission denied");
        }
        return activityService.updateActivity(activity);
    }
}
