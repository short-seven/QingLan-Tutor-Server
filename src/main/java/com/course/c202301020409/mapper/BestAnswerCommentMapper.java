package com.course.c202301020409.mapper;

import com.course.c202301020409.model.BestAnswerComment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BestAnswerCommentMapper {
    List<BestAnswerComment> listComments();

    BestAnswerComment getCommentById(@Param("id") Long id);

    List<BestAnswerComment> listCommentsByPostId(@Param("postId") Long postId);

    int insertComment(BestAnswerComment comment);

    int updateComment(BestAnswerComment comment);

    int deleteCommentById(@Param("id") Long id);

    // 增加/减少点赞
    int incrementLikes(@Param("id") Long id);

    int decrementLikes(@Param("id") Long id);
}