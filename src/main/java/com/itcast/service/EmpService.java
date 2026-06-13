package com.itcast.service;

import com.itcast.pojo.Emp;
import com.itcast.pojo.PageResult;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public interface EmpService {
    //分页查询
    PageResult<Emp> page(Integer page, Integer pageSize,String name,Integer gender,
    LocalDate begin, LocalDate end);
}
