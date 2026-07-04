package com.itcast.service;

import com.itcast.pojo.PageResult;
import com.itcast.pojo.Student;

import java.util.List;

public interface StudentService {
    PageResult<Student> list(Integer page, Integer pageSize, Integer clazzId, Integer degree, String name);

    void save(Student student);

    Student getById(Integer id);

    void update(Student student);

    void deleteByIds(List<Integer> ids);

    void updateViolation(Integer id, Integer score);
}
