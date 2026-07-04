package com.itcast.pojo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Course {
    private Integer id;
    private String name;
    private Integer clazzId;
    private Integer teacherId;
    private Integer subject;
    private Integer weekday;
    private Integer lessonStart;
    private Integer lessonEnd;
    private String room;
    private LocalDate beginDate;
    private LocalDate endDate;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // joined fields
    private String clazzName;
    private String teacherName;
}
