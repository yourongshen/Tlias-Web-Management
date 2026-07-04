package com.itcast.mapper;

import com.itcast.pojo.OperateLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface OperateLogMapper {
    @Insert("insert into operate_log(operate_emp_id,operate_time,class_name,method_name," +
            "method_params,return_value,cost_time,operate_emp_name) " +
            "values(#{operateEmpId},#{operateTime},#{className},#{methodName}," +
            "#{methodParams},#{returnValue},#{costTime},#{operateEmpName})")
    void insert(OperateLog log);

    @Select("select count(*) from operate_log")
    Long count();

    @Select("select * from operate_log order by operate_time desc limit #{start}, #{pageSize}")
    List<OperateLog> list(Integer start, Integer pageSize);
}
