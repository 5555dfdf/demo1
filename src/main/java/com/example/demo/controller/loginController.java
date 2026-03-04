package com.example.demo.controller;

import com.example.demo.pojo.Result;
import com.example.demo.pojo.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class loginController {

    @PostMapping("/data")
    public Result login(@RequestBody User user) {
        // 1. 打印接收到的数据
        System.out.println("接收到前端数据：用户名=" + user.getUsername() + ", 邮箱=" + user.getEmail());

        // 2. 假设 Result 是一个返回结果的封装类，比如包含 code, message, data
        // 这里根据你的 Result 类定义进行返回
        return Result.success("数据接收成功！");
    }
}