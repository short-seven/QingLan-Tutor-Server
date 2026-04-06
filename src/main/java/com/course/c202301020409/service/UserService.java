package com.course.c202301020409.service;

import com.course.c202301020409.model.User;

public interface UserService {
    // 注册登录相关
    public boolean register(User user);
    public User login(String username, String password);
    public User getUserByusername(String username);
}
