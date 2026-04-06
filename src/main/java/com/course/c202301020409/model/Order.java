package com.course.c202301020409.model;

import lombok.Data;

import java.util.Date;
import java.math.BigDecimal;

@Data
public class Order {
    private Integer id;
    private String order_number;
    private Integer student_id;
    private Integer teacher_id;
    private Integer subject_id;
    private Integer total_hours;
    private BigDecimal total_amount;
    private String order_status;
    private String teaching_mode;
    private String teaching_address;
    private Date start_date;
    private Date end_date;
    private Date created_at;
    private Date updated_at;

    // 关联对象（用于多对多关系查询）
    private Student student;
    private Teacher teacher;
}