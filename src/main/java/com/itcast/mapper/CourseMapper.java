package com.itcast.mapper;

import com.itcast.pojo.Course;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface CourseMapper {

    @Select("select c.*, cl.name clazzName, e.name teacherName from course c " +
            "left join clazz cl on c.clazz_id = cl.id " +
            "left join emp e on c.teacher_id = e.id " +
            "where c.id = #{id}")
    Course getById(Integer id);

    @Insert("insert into course(name,clazz_id,teacher_id,subject,weekday,lesson_start,lesson_end," +
            "room,begin_date,end_date,status,create_time,update_time) " +
            "values(#{name},#{clazzId},#{teacherId},#{subject},#{weekday},#{lessonStart},#{lessonEnd}," +
            "#{room},#{beginDate},#{endDate},#{status},#{createTime},#{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Course course);

    @Update("update course set name=#{name},clazz_id=#{clazzId},teacher_id=#{teacherId},subject=#{subject}," +
            "weekday=#{weekday},lesson_start=#{lessonStart},lesson_end=#{lessonEnd},room=#{room}," +
            "begin_date=#{beginDate},end_date=#{endDate},status=#{status},update_time=#{updateTime} " +
            "where id=#{id}")
    void update(Course course);

    @Delete("delete from course where id = #{id}")
    void deleteById(Integer id);

    void deleteByIds(List<Integer> ids);

    Long count(String name, Integer clazzId, Integer subject, Integer status);

    List<Course> list(Integer start, Integer pageSize, String name, Integer clazzId, Integer subject, Integer status);
}
