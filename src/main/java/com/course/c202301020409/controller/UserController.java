package com.course.c202301020409.controller;

import com.course.c202301020409.model.User;
import com.course.c202301020409.service.UserService;
import com.course.c202301020409.utlls.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    // 注册
    @RequestMapping("adduser")
    public Result adduser(String username, String password, String email, String phone, String realname, String avatar) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setPhone(phone);
        boolean result = userService.register(user);
        if (result) {
            return Result.ok("添加成功");
        }
        return Result.error("添加失败");
    }

    // 登录
    @RequestMapping("logincommit1")
    public Result logincommit(String username, String password) {
        // todo 登录验证
        User result = userService.login(username, password);
        if (result != null) {
            return Result.ok("登录成功").put("data", result);
        }
        return Result.error("登录失败");
    }

    // 获取用户信息
    @RequestMapping("getuserinfo")
    public Result getuserinfo(String username) {
        User result = userService.getUserByusername(username);
        if (result != null) {
            return Result.ok("获取用户详情成功").put("data", result);
        }
        return Result.error("获取用户详情失败");
    }
}
