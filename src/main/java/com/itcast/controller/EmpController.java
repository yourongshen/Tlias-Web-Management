package com.itcast.controller;

import com.itcast.pojo.Emp;
import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;
import com.itcast.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

//员工信息
@RestController
@RequestMapping("/emps")
@Slf4j
public class EmpController {
    @Autowired
    private EmpService empService;

    //分页查询
    @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name, Integer gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
        log.info("分页查询：{}，{},{},{},{},{}", page, pageSize, name, gender, begin, end);
        PageResult<Emp> pageResult = empService.page(page, pageSize, name, gender, begin, end);
        return Result.success(pageResult);
    }

    //新增员工
    @PostMapping
    public Result save(@RequestBody Emp emp) {
        System.out.println("新增员工：" + emp);
        empService.save(emp);
        return Result.success();
    }

    //根据ID查询员工
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        System.out.println("根据ID查询员工：" + id);
        Emp emp = empService.getById(id);
        return Result.success(emp);
    }

    //修改员工
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        System.out.println("修改员工：" + emp);
        empService.update(emp);
        return Result.success();
    }

    //删除员工(支持批量删除)
    @DeleteMapping
    public Result delete(@RequestParam("ids") String idsStr) {
        String[] idArr = idsStr.split(",");
        List<Integer> ids = Arrays.stream(idArr).map(Integer::parseInt).toList();
        System.out.println("删除员工：" + ids);
        empService.deleteByIds(ids);
        return Result.success();
    }

    //查询全部员工列表(用于下拉框)
    @GetMapping("/list")
    public Result listAll() {
        System.out.println("查询全部员工列表");
        List<Emp> empList = empService.listAll();
        return Result.success(empList);
    }
}
