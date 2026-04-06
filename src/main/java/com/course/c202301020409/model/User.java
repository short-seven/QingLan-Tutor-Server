package com.course.c202301020409.model;

import lombok.Data;

import java.util.Date;
@Data
public class User {
    private Integer id;
    private String username;
    private String password;
    private String email;
    private String phone;
    private int status;
    private Date createTime;
    private Date updateTime;
}
