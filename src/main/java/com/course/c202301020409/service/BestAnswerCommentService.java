package com.course.c202301020409.service;

import com.course.c202301020409.model.BestAnswerComment;

import java.util.List;

public interface BestAnswerCommentService {
    List<BestAnswerComment> listComments();

    BestAnswerComment getCommentById(Long id);

    List<BestAnswerComment> listCommentsByPostId(Long postId);

    boolean createComment(BestAnswerComment comment);

    boolean updateComment(BestAnswerComment comment);

    boolean deleteComment(Long id);

    // 点赞/取消点赞
    boolean likeComment(Long id);

    boolean unlikeComment(Long id);
}