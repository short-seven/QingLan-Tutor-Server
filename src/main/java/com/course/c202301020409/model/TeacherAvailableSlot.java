package com.course.c202301020409.model;

import lombok.Data;

import java.util.Date;
import java.sql.Time;

@Data
public class TeacherAvailableSlot {
    private Integer id;
    private Integer teacher_id;
    private Integer day_of_week;
    private Time start_time;
    private Time end_time;
    private Boolean is_available;
    private Date created_at;
}