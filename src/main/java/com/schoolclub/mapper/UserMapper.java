package com.schoolclub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.schoolclub.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
