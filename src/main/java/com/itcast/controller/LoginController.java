package com.itcast.controller;

import com.itcast.pojo.Emp;
import com.itcast.pojo.Result;
import com.itcast.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class LoginController {
    @Autowired
    private LoginService loginService;

    @PostMapping("/login")
    public Result login(@RequestBody Emp emp) {
        System.out.println("登录：" + emp.getUsername());
        Map<String, Object> loginMap = loginService.login(emp);
        if (loginMap == null) {
            return Result.erro("用户名或密码错误");
        }
        return Result.success(loginMap);
    }
}
