package com.itcast.mapper;

import com.itcast.pojo.Emp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;

//员工信息持久层
@Mapper
public interface EmpMapper {
    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id;")
    //查询总记录数
    public Long count();

    //@parm start 是起始索引
    //@parm pagesize是记录数

    public List<Emp> list(Integer start, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);
}
