package com.course.c202301020409.service.impl;

import com.course.c202301020409.mapper.BestAnswerCommentMapper;
import com.course.c202301020409.model.BestAnswerComment;
import com.course.c202301020409.service.BestAnswerCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BestAnswerCommentServiceImpl implements BestAnswerCommentService {
    @Autowired
    private BestAnswerCommentMapper bestAnswerCommentMapper;

    @Override
    public List<BestAnswerComment> listComments() {
        return bestAnswerCommentMapper.listComments();
    }

    @Override
    public BestAnswerComment getCommentById(Long id) {
        return bestAnswerCommentMapper.getCommentById(id);
    }

    @Override
    public List<BestAnswerComment> listCommentsByPostId(Long postId) {
        return bestAnswerCommentMapper.listCommentsByPostId(postId);
    }

    @Override
    public boolean createComment(BestAnswerComment comment) {
        int r = bestAnswerCommentMapper.insertComment(comment);
        return r > 0;
    }

    @Override
    public boolean updateComment(BestAnswerComment comment) {
        int r = bestAnswerCommentMapper.updateComment(comment);
        return r > 0;
    }

    @Override
    public boolean deleteComment(Long id) {
        int r = bestAnswerCommentMapper.deleteCommentById(id);
        return r > 0;
    }

    @Override
    public boolean likeComment(Long id) {
        int r = bestAnswerCommentMapper.incrementLikes(id);
        return r > 0;
    }

    @Override
    public boolean unlikeComment(Long id) {
        int r = bestAnswerCommentMapper.decrementLikes(id);
        return r > 0;
    }
}