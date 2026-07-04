package com.itcast.controller;

import com.itcast.pojo.Course;
import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;
import com.itcast.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name, Integer clazzId, Integer subject, Integer status) {
        PageResult<Course> result = courseService.list(page, pageSize, name, clazzId, subject, status);
        return Result.success(result);
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        Course course = courseService.getById(id);
        return Result.success(course);
    }

    @PostMapping
    public Result save(@RequestBody Course course) {
        courseService.save(course);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody Course course) {
        courseService.update(course);
        return Result.success();
    }

    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        courseService.deleteByIds(idList);
        return Result.success();
    }
}
