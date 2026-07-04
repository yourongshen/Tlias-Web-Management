package com.itcast.service;

import com.itcast.pojo.OperateLog;
import com.itcast.pojo.PageResult;

public interface OperateLogService {
    PageResult<OperateLog> list(Integer page, Integer pageSize);
}
