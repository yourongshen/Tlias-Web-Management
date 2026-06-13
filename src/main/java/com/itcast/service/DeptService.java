package com.itcast.service;

import com.itcast.pojo.Dept;
import lombok.extern.slf4j.Slf4j;

import java.util.List;


/*业务逻辑层*/
public interface DeptService {
    /*查询全部的部门列表*/
    List<Dept> findAll();
    /*根据部门id删除部门信息*/
    void deleteDeptById(Integer id);
    /*新增部门*/
    void saveDept(Dept dept);//然后再点击接口alt+回车会生成重写方法在实现类

    Dept getDeptById(Integer id);

    void updateDept(Dept dept);
}
