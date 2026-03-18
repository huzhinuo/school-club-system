package com.schoolclub.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.schoolclub.common.Result;
import com.schoolclub.dto.ActivityDTO;
import com.schoolclub.entity.Activity;

public interface ActivityService extends IService<Activity> {
    Result<Activity> createActivity(Activity activity);
    Result<String> updateStatus(Long id, Integer status);
    Result<ActivityDTO> getDetail(Long id);
    Result<Page<Activity>> search(String title, Integer status, Integer page, Integer size);
    Result<Activity> updateActivity(Activity activity);
}
