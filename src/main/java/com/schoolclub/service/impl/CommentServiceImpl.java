package com.schoolclub.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.schoolclub.common.Result;
import com.schoolclub.entity.Comment;
import com.schoolclub.mapper.CommentMapper;
import com.schoolclub.service.CommentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {

    @Override
    public Result<String> createComment(Comment comment) {
        // Simple sensitive word filter (stub)
        if (comment.getContent().contains("bad")) {
            return Result.error(400, "包含敏感词");
        }
        baseMapper.insert(comment);
        return Result.success("评论成功");
    }

    @Override
    public Result<List<Comment>> listByActivity(Long activityId) {
        QueryWrapper<Comment> query = new QueryWrapper<>();
        query.eq("activity_id", activityId).orderByDesc("create_time");
        return Result.success(baseMapper.selectList(query));
    }
}
