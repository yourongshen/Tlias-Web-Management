package com.itcast.service.impl;

import com.itcast.mapper.StudentMapper;
import com.itcast.pojo.PageResult;
import com.itcast.pojo.Student;
import com.itcast.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public PageResult<Student> list(Integer page, Integer pageSize, Integer clazzId, Integer degree, String name) {
        Long total = studentMapper.count(clazzId, degree, name);
        Integer start = (page - 1) * pageSize;
        List<Student> rows = studentMapper.list(start, pageSize, clazzId, degree, name);
        return new PageResult<>(total, rows);
    }

    @Override
    public void save(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.insert(student);
    }

    @Override
    public Student getById(Integer id) {
        return studentMapper.getById(id);
    }

    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        studentMapper.deleteByIds(ids);
    }

    @Override
    public void updateViolation(Integer id, Integer score) {
        studentMapper.updateViolation(id, score);
    }
}
