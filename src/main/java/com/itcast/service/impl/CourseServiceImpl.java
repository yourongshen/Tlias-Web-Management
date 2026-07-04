package com.itcast.service.impl;

import com.itcast.mapper.CourseMapper;
import com.itcast.pojo.Course;
import com.itcast.pojo.PageResult;
import com.itcast.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseMapper courseMapper;

    @Override
    public PageResult<Course> list(Integer page, Integer pageSize, String name, Integer clazzId, Integer subject, Integer status) {
        Long total = courseMapper.count(name, clazzId, subject, status);
        Integer start = (page - 1) * pageSize;
        List<Course> rows = courseMapper.list(start, pageSize, name, clazzId, subject, status);
        return new PageResult<>(total, rows);
    }

    @Override
    public void save(Course course) {
        course.setCreateTime(LocalDateTime.now());
        course.setUpdateTime(LocalDateTime.now());
        courseMapper.insert(course);
    }

    @Override
    public Course getById(Integer id) {
        return courseMapper.getById(id);
    }

    @Override
    public void update(Course course) {
        course.setUpdateTime(LocalDateTime.now());
        courseMapper.update(course);
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        courseMapper.deleteByIds(ids);
    }
}
