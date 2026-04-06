
package com.course.c202301020409.model;

import lombok.Data;

import java.util.Date;

@Data
public class Student {
    private Integer id;
    private String real_name;
    private String gender;
    private String grade;
    private String school;
    private String contact_phone;
    private String parent_name;
    private String parent_phone;
    private String address;
    private String learning_status;
    private Date created_at;
    private Date updated_at;
}