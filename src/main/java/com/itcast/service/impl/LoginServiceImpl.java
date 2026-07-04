package com.itcast.service.impl;

import com.itcast.mapper.EmpMapper;
import com.itcast.pojo.Emp;
import com.itcast.service.LoginService;
import com.itcast.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private EmpMapper empMapper;

    @Override
    public Map<String, Object> login(Emp emp) {
        Emp loginEmp = empMapper.findByUsernameAndPassword(emp.getUsername(), emp.getPassword());
        if (loginEmp == null) {
            return null;
        }
        //生成JWT令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", loginEmp.getId());
        claims.put("username", loginEmp.getUsername());
        String token = JwtUtils.generateToken(claims);

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("id", loginEmp.getId());
        resultMap.put("username", loginEmp.getUsername());
        resultMap.put("name", loginEmp.getName());
        resultMap.put("token", token);

        return resultMap;
    }
}
