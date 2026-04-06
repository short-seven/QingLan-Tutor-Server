package com.course.c202301020409.model;

import lombok.Data;
import java.util.Date;

@Data
public class BestAnswerComment {
    private Long commentId;      // comment_id
    private Long postId;         // post_id
    private String answerContent;
    private Integer answerUserId;
    private Boolean isTeacherAnswer;
    private Integer likesCount;
    private Boolean isAccepted;
    private Date createdAt;
    
    // 关联对象
    private Post post;
    private User answerUser;
}