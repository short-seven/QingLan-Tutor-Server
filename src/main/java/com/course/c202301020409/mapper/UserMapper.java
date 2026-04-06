package com.course.c202301020409.mapper;

import com.course.c202301020409.model.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    // 注册/登录相关
    int addUser(User user);

    User getUserByUserName(@Param("username") String username);
}
