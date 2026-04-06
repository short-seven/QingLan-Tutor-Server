package com.course.c202301020409.service.impl;

import com.course.c202301020409.mapper.UserMapper;
import com.course.c202301020409.model.User;
import com.course.c202301020409.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserMapper userMapper;

    @Override
    public boolean register(User user){
        //密码加密（TODO: 实际项目中请使用加密）
        user.setStatus(1);
        int result = userMapper.addUser(user);
        return result > 0;
    }

    @Override
    public User login(String username, String password){
        User user1 = userMapper.getUserByUserName(username);
        if (user1 != null && user1.getPassword().equals(password))
            return user1;
        return null;
    }

    @Override
    public User getUserByusername(String username){
        User user2 = userMapper.getUserByUserName(username);
        if (user2 != null)
            return user2;
        return null;
    }
}