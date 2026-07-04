package com.itcast.service.impl;

import com.itcast.mapper.EmpMapper;
import com.itcast.mapper.StudentMapper;
import com.itcast.pojo.Emp;
import com.itcast.pojo.Student;
import com.itcast.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;

    //学历映射
    private static final Map<Integer, String> DEGREE_MAP = new HashMap<>();
    static {
        DEGREE_MAP.put(1, "初中");
        DEGREE_MAP.put(2, "高中");
        DEGREE_MAP.put(3, "大专");
        DEGREE_MAP.put(4, "本科");
        DEGREE_MAP.put(5, "硕士");
        DEGREE_MAP.put(6, "博士");
    }

    @Override
    public Map<String, Object> getEmpJobData() {
        //职位名称映射
        Map<Integer, String> jobMap = new HashMap<>();
        jobMap.put(1, "班主任");
        jobMap.put(2, "讲师");
        jobMap.put(3, "学工主管");
        jobMap.put(4, "教研主管");
        jobMap.put(5, "咨询师");

        //统计每个职位的员工数
        Map<Integer, Integer> countMap = new HashMap<>();
        List<Emp> empList = empMapper.listAll();
        for (Emp emp : empList) {
            Integer job = emp.getJob();
            if (job != null) {
                countMap.merge(job, 1, Integer::sum);
            }
        }

        List<String> jobList = new ArrayList<>();
        List<Integer> dataList = new ArrayList<>();
        jobMap.keySet().stream().sorted().forEach(key -> {
            jobList.add(jobMap.get(key));
            dataList.add(countMap.getOrDefault(key, 0));
        });

        Map<String, Object> result = new HashMap<>();
        result.put("jobList", jobList);
        result.put("dataList", dataList);
        return result;
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        long maleCount = 0, femaleCount = 0;
        List<Emp> empList = empMapper.listAll();
        for (Emp emp : empList) {
            if (emp.getGender() != null && emp.getGender() == 1) {
                maleCount++;
            } else if (emp.getGender() != null && emp.getGender() == 2) {
                femaleCount++;
            }
        }

        List<Map<String, Object>> dataList = new ArrayList<>();
        dataList.add(Map.of("name", "男", "value", maleCount));
        dataList.add(Map.of("name", "女", "value", femaleCount));
        return dataList;
    }

    @Override
    public Map<String, Object> getStudentCountData() {
        Map<String, Integer> countMap = new LinkedHashMap<>();
        List<Student> studentList = studentMapper.findAll();
        for (Student student : studentList) {
            String clazzName = student.getClazzName() != null ? student.getClazzName() : "未分配";
            countMap.merge(clazzName, 1, Integer::sum);
        }

        List<String> clazzList = new ArrayList<>();
        List<Integer> dataList = new ArrayList<>();
        countMap.forEach((name, count) -> {
            clazzList.add(name);
            dataList.add(count);
        });

        Map<String, Object> result = new HashMap<>();
        result.put("clazzList", clazzList);
        result.put("dataList", dataList);
        return result;
    }

    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        Map<Integer, Integer> countMap = new HashMap<>();
        List<Student> studentList = studentMapper.findAll();
        for (Student student : studentList) {
            Integer degree = student.getDegree();
            if (degree != null) {
                countMap.merge(degree, 1, Integer::sum);
            }
        }

        List<Map<String, Object>> dataList = new ArrayList<>();
        countMap.forEach((code, count) -> {
            dataList.add(Map.of("name", DEGREE_MAP.getOrDefault(code, "未知"), "value", count));
        });
        return dataList;
    }
}
