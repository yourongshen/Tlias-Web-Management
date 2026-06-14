package com.itcast.mapper;

import com.itcast.pojo.Emp;
import org.apache.ibatis.annotations.*;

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

    @Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id where e.id=#{id}")
    Emp getById(Integer id);

    @Insert("insert into emp(username,password,name,gender,phone,job,salary,image,entry_date,dept_id,create_time,update_time) " +
            "values(#{username},#{password},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Emp emp);

    @Update("update emp set username=#{username},name=#{name},gender=#{gender},phone=#{phone},job=#{job}," +
            "salary=#{salary},image=#{image},entry_date=#{entryDate},dept_id=#{deptId},update_time=#{updateTime} where id=#{id}")
    void update(Emp emp);

    @Delete("delete from emp where id=#{id}")
    void deleteById(Integer id);

    @Select("select * from emp")
    List<Emp> listAll();

    @Select("select * from emp where username=#{username} and password=#{password}")
    Emp findByUsernameAndPassword(String username, String password);
}
