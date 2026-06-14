package com.itcast.service.impl;

import com.itcast.mapper.EmpExprMapper;
import com.itcast.mapper.EmpMapper;
import com.itcast.pojo.Emp;
import com.itcast.pojo.EmpExpr;
import com.itcast.pojo.PageResult;
import com.itcast.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

//员工信息业务逻辑层实现类
@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;

    @Override
    public PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end) {
        Long total = empMapper.count();
        Integer start = (page - 1) * pageSize;
        List<Emp> rows = empMapper.list(start, pageSize, name, gender, begin, end);
        return new PageResult<Emp>(total, rows);
    }

    @Override
    @Transactional
    public void save(Emp emp) {
        //补全基础属性
        emp.setPassword("123456");
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);
        //保存工作经历
        List<EmpExpr> exprList = emp.getEmpExprList();
        if (exprList != null && !exprList.isEmpty()) {
            for (EmpExpr expr : exprList) {
                expr.setEmpId(emp.getId());
                empExprMapper.insert(expr);
            }
        }
    }

    @Override
    public Emp getById(Integer id) {
        Emp emp = empMapper.getById(id);
        if (emp != null) {
            emp.setEmpExprList(empExprMapper.getByEmpId(id));
        }
        return emp;
    }

    @Override
    @Transactional
    public void update(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
        //先删除原工作经历，再插入新的
        List<EmpExpr> exprList = emp.getEmpExprList();
        if (exprList != null) {
            empExprMapper.deleteByEmpId(emp.getId());
            for (EmpExpr expr : exprList) {
                expr.setEmpId(emp.getId());
                empExprMapper.insert(expr);
            }
        }
    }

    @Override
    public void deleteById(Integer id) {
        empMapper.deleteById(id);
    }

    @Override
    @Transactional
    public void deleteByIds(List<Integer> ids) {
        for (Integer id : ids) {
            empMapper.deleteById(id);
        }
    }

    @Override
    public List<Emp> listAll() {
        return empMapper.listAll();
    }
}
