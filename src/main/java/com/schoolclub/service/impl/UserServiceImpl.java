package com.schoolclub.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.schoolclub.common.Constants;
import com.schoolclub.common.Result;
import com.schoolclub.entity.User;
import com.schoolclub.mapper.UserMapper;
import com.schoolclub.service.UserService;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public Result<User> login(String username, String password, HttpSession session) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        User user = baseMapper.selectOne(queryWrapper);
        if (user == null) {
            return Result.error(400, "用户不存在");
        }
        if (!user.getPassword().equals(password)) {
            return Result.error(400, "密码错误");
        }
        session.setAttribute(Constants.SESSION_USER, user);
        return Result.success(user);
    }

    @Override
    public Result<User> register(User user) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", user.getUsername());
        if (baseMapper.selectCount(queryWrapper) > 0) {
            return Result.error(400, "用户名已存在");
        }
        
        user.setRole(0); // 始终默认为学生
        baseMapper.insert(user);
        return Result.success(user);
    }

    @Override
    public Result<String> logout(HttpSession session) {
        session.removeAttribute(Constants.SESSION_USER);
        return Result.success("已退出登录");
    }

    @Override
    public Result<User> updateProfile(User user, HttpSession session) {
        User currentUser = (User) session.getAttribute(Constants.SESSION_USER);
        if (currentUser == null) {
            return Result.error(401, "未登录");
        }
        
        // 确保用户只能更新自己的个人资料
        // 在实际应用中，我们应该检查ID是否匹配，但这里我们信任会话中的用户ID
        // 假设传入的 'user' 对象包含要更新的字段
        
        User userToUpdate = baseMapper.selectById(currentUser.getId());
        if (userToUpdate == null) {
            return Result.error(404, "用户不存在");
        }

        // 如果提供了密码且不为空，则允许更新密码
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            userToUpdate.setPassword(user.getPassword());
        }
        
        // 允许更新用户名？如果更改了，可能需要检查唯一性
        if (user.getUsername() != null && !user.getUsername().isEmpty() && !user.getUsername().equals(userToUpdate.getUsername())) {
             QueryWrapper<User> queryWrapper = new QueryWrapper<>();
             queryWrapper.eq("username", user.getUsername());
             if (baseMapper.selectCount(queryWrapper) > 0) {
                 return Result.error(400, "用户名已存在");
             }
             userToUpdate.setUsername(user.getUsername());
        }

        baseMapper.updateById(userToUpdate);
        
        // 更新会话
        session.setAttribute(Constants.SESSION_USER, userToUpdate);
        
        return Result.success(userToUpdate);
    }
}
