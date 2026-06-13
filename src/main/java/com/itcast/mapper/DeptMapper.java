package com.itcast.mapper;

import com.itcast.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

/*持久层接口*/
@Mapper
public interface DeptMapper {
    /*第一种方式手动结果映射*/
    /*@Results({
            @Result(column="create_time",property="createTime"),
            @Result(column = "update_time",property = "updateTime")
    })*/
    /*查询所有部门列表*/
    /*第二种起别名*/
    /*@Select("select id,name,create_time createTime,update_time updateTime from dept order by  update_time desc ;")
    List<Dept> findAll();*/
    @Select("select id,name,create_time createTime,update_time updateTime from dept order by  update_time desc ;")
    List<Dept> findAll();
    //删除部门
    @Delete("delete from dept where id=#{id};")
    void deleteDeptById(Integer id);
    //新增部门
    // 前面的名称要和数据表保持一致，后面的名称要和实体类属性保持一致
    @Insert("insert into dept(name,create_time,update_time)values "+
    "(#{name},#{createTime},#{updateTime})")
    void insertDept(Dept dept);

    @Select("select id,name,create_time ,update_time from dept where id=#{id}")
    Dept getDeptById(Integer id);

    @Update("update dept set name=#{name},update_time=#{updateTime}"+
    "where id=#{id}")
    void updateDept(Dept dept);
}
