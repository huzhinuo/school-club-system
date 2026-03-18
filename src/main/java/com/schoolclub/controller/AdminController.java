package com.schoolclub.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.schoolclub.common.Result;
import com.schoolclub.entity.User;
import com.schoolclub.mapper.ActivityMapper;
import com.schoolclub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private ActivityMapper activityMapper;

    @Autowired
    private UserService userService;

    @GetMapping("/stats")
    public Result<List<Map<String, Object>>> stats() {
        return Result.success(activityMapper.selectClubActivityStats());
    }

    @GetMapping("/user/list")
    public Result<IPage<User>> listUsers(@RequestParam(defaultValue = "1") Integer page,
                                         @RequestParam(defaultValue = "10") Integer size) {
        Page<User> userPage = new Page<>(page, size);
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        // 列出学生 (0) 和社团管理员 (1)
        queryWrapper.in("role", 0, 1);
        return Result.success(userService.page(userPage, queryWrapper));
    }

    @PostMapping("/user/updateRole")
    public Result<String> updateUserRole(@RequestParam Long id, @RequestParam Integer role) {
        User user = userService.getById(id);
        if (user == null) {
            return Result.error(400, "用户不存在");
        }
        if (role != 0 && role != 1) {
            return Result.error(400, "非法角色");
        }
        user.setRole(role);
        userService.updateById(user);
        return Result.success("权限已更新");
    }

    @PostMapping("/user/delete")
    public Result<String> deleteUser(@RequestParam Long id) {
        userService.removeById(id);
        return Result.success("用户已删除");
    }
}
