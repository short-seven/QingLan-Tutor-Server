package com.course.c202301020409.model;

import lombok.Data;

import java.util.Date;
@Data
public class QuestionPost {
    private Integer post_id;
    private int bounty;
    private String status;
    private int best_answer_id;
    private int view_count;
    private Date last_bump_time;
    private int has_image;
    private String subject_tag;
}
