package com.itcast.mapper;

import com.itcast.pojo.Student;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentMapper {
    @Select("select s.*, c.name clazzName from student s left join clazz c on s.clazz_id = c.id where s.id=#{id}")
    Student getById(Integer id);

    @Insert("insert into student(name,no,gender,phone,degree,id_card,is_college,address,graduation_date," +
            "violation_count,violation_score,clazz_id,create_time,update_time) " +
            "values(#{name},#{no},#{gender},#{phone},#{degree},#{idCard},#{isCollege},#{address},#{graduationDate}," +
            "#{violationCount},#{violationScore},#{clazzId},#{createTime},#{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Student student);

    @Update("update student set name=#{name},no=#{no},gender=#{gender},phone=#{phone},degree=#{degree}," +
            "id_card=#{idCard},is_college=#{isCollege},address=#{address},graduation_date=#{graduationDate}," +
            "violation_count=#{violationCount},violation_score=#{violationScore},clazz_id=#{clazzId}," +
            "update_time=#{updateTime} where id=#{id}")
    void update(Student student);

    void deleteByIds(List<Integer> ids);

    @Update("update student set violation_score=violation_score+#{score}, violation_count=violation_count+1, " +
            "update_time=now() where id=#{id}")
    void updateViolation(Integer id, Integer score);

    Long count(Integer clazzId, Integer degree, String name);

    List<Student> list(Integer start, Integer pageSize, Integer clazzId, Integer degree, String name);

    @Select("select s.*, c.name clazzName from student s left join clazz c on s.clazz_id = c.id " +
            "order by s.update_time desc")
    List<Student> findAll();
}
