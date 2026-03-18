package com.schoolclub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.schoolclub.entity.Comment;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CommentMapper extends BaseMapper<Comment> {
}
