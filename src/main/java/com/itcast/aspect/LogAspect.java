package com.itcast.aspect;

import com.itcast.mapper.OperateLogMapper;
import com.itcast.pojo.OperateLog;
import com.itcast.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Component
public class LogAspect {
    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("execution(* com.itcast.controller.*.*(..)) && !execution(* com.itcast.controller.LogController.*(..))")
    public Object recordLog(ProceedingJoinPoint joinPoint) throws Throwable {
        long begin = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();

        try {
            //获取操作人ID
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            Integer operateEmpId = null;
            String operateEmpName = null;
            if (attributes != null) {
                HttpServletRequest request = attributes.getRequest();
                String token = request.getHeader("token");
                if (token != null) {
                    try {
                        Claims claims = JwtUtils.parseToken(token);
                        operateEmpId = claims.get("id", Integer.class);
                        operateEmpName = claims.get("username", String.class);
                    } catch (Exception e) {
                        //token解析失败
                    }
                }
            }

            OperateLog log = new OperateLog();
            log.setOperateEmpId(operateEmpId);
            log.setOperateTime(LocalDateTime.now());
            log.setClassName(joinPoint.getTarget().getClass().getName());
            log.setMethodName(joinPoint.getSignature().getName());
            log.setMethodParams(Arrays.toString(joinPoint.getArgs()));
            log.setReturnValue(result != null ? result.toString() : null);
            log.setCostTime(end - begin);
            log.setOperateEmpName(operateEmpName);
            operateLogMapper.insert(log);
        } catch (Exception e) {
            //日志记录不影响正常业务
        }

        return result;
    }
}
