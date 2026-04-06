package com.course.c202301020409.model;


import lombok.Data;

import java.util.Date;
@Data
public class Post {
    private Integer post_id;
    private Integer author_id;
    private String  post_type;
    private String  title;
    private String  content;
    private int   like_count;
    private int   comment_count;
    private int   is_stickied;
    private Date  created_at;
    private Date updated_at;
    private String status;
    private QuestionPost questionPost;
}
