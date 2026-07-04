package com.itcast.service;

import com.itcast.pojo.Emp;

import java.util.Map;

public interface LoginService {
    Map<String, Object> login(Emp emp);
}
