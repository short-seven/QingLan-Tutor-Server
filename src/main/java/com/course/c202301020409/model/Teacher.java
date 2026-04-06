package com.course.c202301020409.model;

import lombok.Data;

import java.util.Date;
import java.math.BigDecimal;
import java.util.List;

@Data
public class Teacher {
    private Integer id;
    private String real_name;
    private String gender;
    private String university;
    private String major;
    private String grade_level;
    private String id_card;
    private String student_card;
    private String contact_phone;
    private String wechat_id;
    private String teaching_style;
    private Integer experience_years;
    private BigDecimal hourly_rate;
    private String status;
    private Integer total_orders;
    private BigDecimal avg_rating;
    private Date created_at;
    private Date updated_at;

    private List<Review> reviewsList;
    private List<TeacherAvailableSlot> teacherAvailableSlotsList;
}