package com.schoolclub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("registration")
public class Registration {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long activityId;
    private Long userId;
    /**
     * 0-已报名, 1-已签到, 2-已签退, 3-已取消
     */
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime signInTime;
    private LocalDateTime signOutTime;
}
