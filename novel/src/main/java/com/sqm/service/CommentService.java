package com.sqm.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqm.entity.Comment;

import java.util.List;

public interface CommentService extends IService<Comment> {
    List<Comment> listByPostId(String postId);

    List<Comment> getCommentsByPostId(String postId);
}
