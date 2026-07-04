package com.itcast.pojo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Clazz {
    private Integer id; //ID
    private String name; //班级名称
    private String room; //教室
    private LocalDate beginDate; //开课日期
    private LocalDate endDate; //结课日期
    private Integer masterId; //班主任ID
    private Integer subject; //学科 (1:Java,2:前端,3:大数据,4:Python,5:Go,6:嵌入式)
    private Integer status; //状态
    private LocalDateTime createTime; //创建时间
    private LocalDateTime updateTime; //修改时间

    //封装班主任名称
    private String masterName;
}
