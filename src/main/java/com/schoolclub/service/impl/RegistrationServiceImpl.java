package com.schoolclub.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.schoolclub.common.Result;
import com.schoolclub.entity.Activity;
import com.schoolclub.entity.Registration;
import com.schoolclub.mapper.ActivityMapper;
import com.schoolclub.mapper.RegistrationMapper;
import com.schoolclub.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.time.LocalDateTime;

@Service
public class RegistrationServiceImpl extends ServiceImpl<RegistrationMapper, Registration> implements RegistrationService {

    @Autowired
    private ActivityMapper activityMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result<String> register(Long activityId, Long userId) {
        // 1. 检查是否已报名
        QueryWrapper<Registration> query = new QueryWrapper<>();
        query.eq("activity_id", activityId).eq("user_id", userId);
        if (baseMapper.selectCount(query) > 0) {
            return Result.error(400, "您已报名该活动");
        }

        // 2. 锁定活动行（乐观锁或悲观锁，此处简化）
        // 理想情况下使用 select for update 或乐观锁版本
        Activity activity = activityMapper.selectById(activityId);
        if (activity == null) {
            return Result.error(404, "活动未找到");
        }
        if (activity.getCurrentPeople() >= activity.getMaxPeople()) {
            return Result.error(400, "活动人数已满");
        }
        
        // 3. 插入报名记录
        Registration reg = new Registration();
        reg.setActivityId(activityId);
        reg.setUserId(userId);
        reg.setStatus(0); // 已报名
        baseMapper.insert(reg);

        // 4. 更新活动人数
        activity.setCurrentPeople(activity.getCurrentPeople() + 1);
        activityMapper.updateById(activity);

        return Result.success("报名成功");
    }

    @Override
    public Result<String> signIn(Long activityId, Long userId) {
        QueryWrapper<Registration> query = new QueryWrapper<>();
        query.eq("activity_id", activityId).eq("user_id", userId);
        Registration reg = baseMapper.selectOne(query);
        if (reg == null) {
            return Result.error(404, "报名记录未找到");
        }
        
        if (reg.getStatus() != null && reg.getStatus() == 1) {
             return Result.error(400, "您已签到");
        }

        Activity activity = activityMapper.selectById(activityId);
        if (activity == null) {
            return Result.error(404, "活动不存在");
        }
        
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(activity.getStartTime())) {
            return Result.error(400, "活动尚未开始，无法签到");
        }
        if (now.isAfter(activity.getEndTime())) {
            return Result.error(400, "活动已结束，无法签到");
        }

        reg.setStatus(1); // 已签到
        reg.setSignInTime(LocalDateTime.now());
        baseMapper.updateById(reg);
        return Result.success("签到成功");
    }

    @Override
    public Result<List<Activity>> getUserActivities(Long userId) {
        // 这需要连接查询或两步查询。
        // 为了简单起见，我们在这里分两步进行，但自定义 Mapper XML 性能更好。
        QueryWrapper<Registration> query = new QueryWrapper<>();
        query.eq("user_id", userId);
        List<Registration> regs = baseMapper.selectList(query);
        
        if (regs.isEmpty()) {
            return Result.success(new ArrayList<>());
        }
        
        List<Long> activityIds = regs.stream().map(Registration::getActivityId).collect(Collectors.toList());
        List<Activity> activities = activityMapper.selectBatchIds(activityIds);
        
        // 将报名状态映射到活动
        Map<Long, Integer> statusMap = regs.stream()
            .collect(Collectors.toMap(Registration::getActivityId, Registration::getStatus));
            
        for (Activity activity : activities) {
            activity.setRegistrationStatus(statusMap.get(activity.getId()));
        }
        
        return Result.success(activities);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result<String> cancel(Long activityId, Long userId) {
        QueryWrapper<Registration> query = new QueryWrapper<>();
        query.eq("activity_id", activityId).eq("user_id", userId);
        Registration reg = baseMapper.selectOne(query);
        if (reg == null) {
            return Result.error(404, "未找到报名记录");
        }
        
        // 删除报名记录
        baseMapper.deleteById(reg.getId());
        
        // 减少人数
        Activity activity = activityMapper.selectById(activityId);
        if (activity != null && activity.getCurrentPeople() > 0) {
            activity.setCurrentPeople(activity.getCurrentPeople() - 1);
            activityMapper.updateById(activity);
        }
        
        return Result.success("已取消报名");
    }
}
