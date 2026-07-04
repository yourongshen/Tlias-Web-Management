package com.itcast.service.impl;

import com.itcast.mapper.OperateLogMapper;
import com.itcast.pojo.OperateLog;
import com.itcast.pojo.PageResult;
import com.itcast.service.OperateLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OperateLogServiceImpl implements OperateLogService {
    @Autowired
    private OperateLogMapper operateLogMapper;

    @Override
    public PageResult<OperateLog> list(Integer page, Integer pageSize) {
        Long total = operateLogMapper.count();
        Integer start = (page - 1) * pageSize;
        List<OperateLog> rows = operateLogMapper.list(start, pageSize);
        return new PageResult<>(total, rows);
    }
}
