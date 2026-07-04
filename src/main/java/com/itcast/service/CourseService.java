package com.itcast.service;

import com.itcast.pojo.Course;
import com.itcast.pojo.PageResult;

import java.time.LocalDate;

public interface CourseService {
    PageResult<Course> list(Integer page, Integer pageSize, String name, Integer clazzId, Integer subject, Integer status);

    void save(Course course);

    Course getById(Integer id);

    void update(Course course);

    void deleteByIds(java.util.List<Integer> ids);
}
