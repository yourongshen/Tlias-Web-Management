package com.itcast.service;

import java.util.List;
import java.util.Map;

public interface ReportService {
    Map<String, Object> getEmpJobData();

    List<Map<String, Object>> getEmpGenderData();

    Map<String, Object> getStudentCountData();

    List<Map<String, Object>> getStudentDegreeData();
}
