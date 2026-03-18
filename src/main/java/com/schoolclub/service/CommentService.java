package com.schoolclub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.schoolclub.common.Result;
import com.schoolclub.entity.Comment;
import java.util.List;

public interface CommentService extends IService<Comment> {
    Result<String> createComment(Comment comment);
    Result<List<Comment>> listByActivity(Long activityId);
}
