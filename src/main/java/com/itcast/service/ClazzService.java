package com.itcast.service;

import com.itcast.pojo.Clazz;
import com.itcast.pojo.PageResult;

import java.time.LocalDate;
import java.util.List;

public interface ClazzService {
    PageResult<Clazz> list(Integer page, Integer pageSize, String name, LocalDate begin, LocalDate end);

    void save(Clazz clazz);

    Clazz getById(Integer id);

    void update(Clazz clazz);

    void deleteById(Integer id);

    List<Clazz> findAll();
}
