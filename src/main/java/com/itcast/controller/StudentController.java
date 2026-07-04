package com.itcast.controller;

import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;
import com.itcast.pojo.Student;
import com.itcast.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/students")
@Slf4j
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       Integer clazzId, Integer degree, String name) {
        log.info("学生分页查询：{},{},{},{},{}", page, pageSize, clazzId, degree, name);
        PageResult<Student> pageResult = studentService.list(page, pageSize, clazzId, degree, name);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result save(@RequestBody Student student) {
        System.out.println("新增学生：" + student);
        studentService.save(student);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        System.out.println("根据ID查询学生：" + id);
        Student student = studentService.getById(id);
        return Result.success(student);
    }

    @PutMapping
    public Result update(@RequestBody Student student) {
        System.out.println("修改学生：" + student);
        studentService.update(student);
        return Result.success();
    }

    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable String ids) {
        System.out.println("删除学生：" + ids);
        List<Integer> idList = Arrays.stream(ids.split(",")).map(Integer::parseInt).toList();
        studentService.deleteByIds(idList);
        return Result.success();
    }

    @PutMapping("/violation/{id}/{score}")
    public Result updateViolation(@PathVariable Integer id, @PathVariable Integer score) {
        System.out.println("更新违纪：id=" + id + ", score=" + score);
        studentService.updateViolation(id, score);
        return Result.success();
    }
}
