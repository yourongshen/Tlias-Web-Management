package com.itcast.controller;

import com.itcast.pojo.Clazz;
import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;
import com.itcast.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/clazzs")
@Slf4j
public class ClazzController {
    @Autowired
    private ClazzService clazzService;

    @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
        log.info("班级分页查询：{},{},{},{},{}", page, pageSize, name, begin, end);
        PageResult<Clazz> pageResult = clazzService.list(page, pageSize, name, begin, end);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result save(@RequestBody Clazz clazz) {
        System.out.println("新增班级：" + clazz);
        clazzService.save(clazz);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        System.out.println("根据ID查询班级：" + id);
        Clazz clazz = clazzService.getById(id);
        return Result.success(clazz);
    }

    @PutMapping
    public Result update(@RequestBody Clazz clazz) {
        System.out.println("修改班级：" + clazz);
        clazzService.update(clazz);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        System.out.println("删除班级：" + id);
        clazzService.deleteById(id);
        return Result.success();
    }

    @GetMapping("/list")
    public Result listAll() {
        System.out.println("查询全部班级列表");
        List<Clazz> clazzList = clazzService.findAll();
        return Result.success(clazzList);
    }
}
