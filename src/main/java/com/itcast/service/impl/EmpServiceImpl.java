package com.itcast.service.impl;

import com.itcast.mapper.EmpMapper;
import com.itcast.pojo.Emp;
import com.itcast.pojo.PageResult;
import com.itcast.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

//员工信息业务逻辑层实现类
@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Override
    public PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin,LocalDate end){
        Long total=empMapper.count();
        Integer start =(page-1)*pageSize;
        List<Emp> rows=empMapper.list(start,pageSize, name, gender, begin,end);
        return new PageResult<Emp>(total,rows);
    }
}
