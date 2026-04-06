package com.course.c202301020409.model;

import lombok.Data;

import java.util.Date;

@Data
public class Review {
    private Integer id;
    private Integer order_id;
    private Integer student_id;
    private Integer teacher_id;
    private Byte rating;
    private String content;
    private String review_type;
    private Boolean is_anonymous;
    private Date created_at;
}