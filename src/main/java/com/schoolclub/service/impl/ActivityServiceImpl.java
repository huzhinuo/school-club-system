package com.schoolclub.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.schoolclub.common.Result;
import com.schoolclub.dto.ActivityDTO;
import com.schoolclub.entity.Activity;
import com.schoolclub.mapper.ActivityMapper;
import com.schoolclub.service.ActivityService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;

@Service
public class ActivityServiceImpl extends ServiceImpl<ActivityMapper, Activity> implements ActivityService {

    @Override
    public Result<Activity> createActivity(Activity activity) {
        if (activity.getMaxPeople() <= 0) {
            return Result.error(400, "最大人数必须大于0");
        }
        if (activity.getStartTime().isBefore(LocalDateTime.now())) {
            return Result.error(400, "开始时间不能早于当前时间");
        }
        activity.setStatus(1); // 1-待审批
        activity.setCurrentPeople(0);
        baseMapper.insert(activity);
        return Result.success(activity);
    }

    @Override
    public Result<String> updateStatus(Long id, Integer status) {
        Activity activity = baseMapper.selectById(id);
        if (activity == null) {
            return Result.error(404, "活动未找到");
        }
        // 这里可以添加简单的状态机逻辑
        // 例如，不能直接从“已取消”变为“已发布”
        activity.setStatus(status);
        baseMapper.updateById(activity);
        return Result.success("状态已更新");
    }

    @Override
    public Result<ActivityDTO> getDetail(Long id) {
        ActivityDTO dto = baseMapper.selectActivityDetail(id);
        if (dto == null) {
            return Result.error(404, "活动未找到");
        }
        return Result.success(dto);
    }

    @Override
    public Result<Page<Activity>> search(String title, Integer status, Integer page, Integer size) {
        Page<Activity> p = new Page<>(page, size);
        QueryWrapper<Activity> query = new QueryWrapper<>();
        if (!StringUtils.isEmpty(title)) {
            query.like("title", title);
        }
        if (status != null) {
            query.eq("status", status);
        } else {
            // 如果未提供状态过滤器，则默认只显示已发布 (2) 的活动
            // 这是针对学生的快速修复。如果需要，管理面板应显式传递 status=null，
            // 但现在我们假设公共列表只显示已发布的活动。
            // 更好做法：在控制器中检查用户角色并传递标志。
            // 但由于需求是“学生只能看到已发布的”，如果 status 为空，我们可以在这里强制执行。
            // 等等，管理员可能想看所有活动。让我们在控制器中处理这个问题。
        }
        query.orderByDesc("create_time");
        return Result.success(baseMapper.selectPage(p, query));
    }

    @Override
    public Result<Activity> updateActivity(Activity activity) {
        Activity existingActivity = baseMapper.selectById(activity.getId());
        if (existingActivity == null) {
            return Result.error(404, "活动未找到");
        }
        
        // 管理员可以更新标题和时间
        if (activity.getTitle() != null && !activity.getTitle().isEmpty()) {
            existingActivity.setTitle(activity.getTitle());
        }
        if (activity.getStartTime() != null) {
            existingActivity.setStartTime(activity.getStartTime());
        }
        if (activity.getEndTime() != null) {
             existingActivity.setEndTime(activity.getEndTime());
        }
        
        // 可选：如果需要，更新内容和地点，但需求只提到了标题和时间
        if (activity.getContent() != null) {
            existingActivity.setContent(activity.getContent());
        }
        if (activity.getLocation() != null) {
            existingActivity.setLocation(activity.getLocation());
        }

        baseMapper.updateById(existingActivity);
        return Result.success(existingActivity);
    }
}
