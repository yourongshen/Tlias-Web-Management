package com.itcast.mapper;

import com.itcast.pojo.Clazz;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface ClazzMapper {
    @Select("select c.*, e.name masterName from clazz c left join emp e on c.master_id = e.id where c.id=#{id}")
    Clazz getById(Integer id);

    @Insert("insert into clazz(name,room,begin_date,end_date,master_id,subject,status,create_time,update_time) " +
            "values(#{name},#{room},#{beginDate},#{endDate},#{masterId},#{subject},#{status},#{createTime},#{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Clazz clazz);

    @Update("update clazz set name=#{name},room=#{room},begin_date=#{beginDate},end_date=#{endDate}," +
            "master_id=#{masterId},subject=#{subject},status=#{status},update_time=#{updateTime} where id=#{id}")
    void update(Clazz clazz);

    @Delete("delete from clazz where id=#{id}")
    void deleteById(Integer id);

    @Select("select c.*, e.name masterName from clazz c left join emp e on c.master_id = e.id " +
            "order by c.update_time desc")
    List<Clazz> findAll();

    Long count(String name, LocalDate begin, LocalDate end);

    List<Clazz> list(Integer start, Integer pageSize, String name, LocalDate begin, LocalDate end);
}
