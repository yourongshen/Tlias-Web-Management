package com.itcast.mapper;

import com.itcast.pojo.EmpExpr;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    @Insert("insert into emp_expr(emp_id,begin,end,company,job) values(#{empId},#{begin},#{end},#{company},#{job})")
    void insert(EmpExpr empExpr);

    @Select("select * from emp_expr where emp_id=#{empId}")
    List<EmpExpr> getByEmpId(Integer empId);

    @Delete("delete from emp_expr where emp_id=#{empId}")
    void deleteByEmpId(Integer empId);
}
