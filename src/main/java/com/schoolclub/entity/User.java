package com.schoolclub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String username;
    private String password;
    /**
     * 0-学生, 1-社团管理员, 2-系统管理员
     */
    private Integer role;
    private Long clubId;
    private LocalDateTime createTime;
}
