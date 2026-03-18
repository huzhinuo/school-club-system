package com.schoolclub.controller;

import com.schoolclub.common.Constants;
import com.schoolclub.common.Result;
import com.schoolclub.entity.Comment;
import com.schoolclub.entity.User;
import com.schoolclub.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("/api/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping("/create")
    public Result<String> create(@RequestBody Comment comment, HttpSession session) {
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        if (user == null) {
            return Result.error(401, "Not logged in");
        }
        comment.setUserId(user.getId());
        return commentService.createComment(comment);
    }

    @GetMapping("/list")
    public Result<List<Comment>> list(@RequestParam Long activityId) {
        return commentService.listByActivity(activityId);
    }
}
