package com.itcast.service;

import com.itcast.pojo.Emp;
import com.itcast.pojo.PageResult;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {
    //分页查询
    PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender,
                          LocalDate begin, LocalDate end);

    void save(Emp emp);

    Emp getById(Integer id);

    void update(Emp emp);

    void deleteById(Integer id);

    void deleteByIds(List<Integer> ids);

    List<Emp> listAll();
}
