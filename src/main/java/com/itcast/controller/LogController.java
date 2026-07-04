package com.itcast.controller;

import com.itcast.pojo.OperateLog;
import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;
import com.itcast.service.OperateLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/log")
@Slf4j
public class LogController {
    @Autowired
    private OperateLogService operateLogService;

    @GetMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize) {
        log.info("日志分页查询：{},{}", page, pageSize);
        PageResult<OperateLog> pageResult = operateLogService.list(page, pageSize);
        return Result.success(pageResult);
    }
}
