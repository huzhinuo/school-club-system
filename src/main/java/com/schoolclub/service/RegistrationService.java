package com.schoolclub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.schoolclub.common.Result;
import com.schoolclub.entity.Activity;
import com.schoolclub.entity.Registration;
import java.util.List;

public interface RegistrationService extends IService<Registration> {
    Result<String> register(Long activityId, Long userId);
    Result<String> signIn(Long activityId, Long userId);
    Result<List<Activity>> getUserActivities(Long userId);
    Result<String> cancel(Long activityId, Long userId);
}
