package com.itcast.controller;

import com.itcast.pojo.Result;
import com.itcast.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/report")
public class ReportController {
    @Autowired
    private ReportService reportService;

    @GetMapping("/empJobData")
    public Result empJobData() {
        return Result.success(reportService.getEmpJobData());
    }

    @GetMapping("/empGenderData")
    public Result empGenderData() {
        return Result.success(reportService.getEmpGenderData());
    }

    @GetMapping("/studentCountData")
    public Result studentCountData() {
        return Result.success(reportService.getStudentCountData());
    }

    @GetMapping("/studentDegreeData")
    public Result studentDegreeData() {
        return Result.success(reportService.getStudentDegreeData());
    }
}
