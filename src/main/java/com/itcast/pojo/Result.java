package com.itcast.pojo;

import lombok.Data;

/*后端给前端返回的统一结果*/
@Data
public class Result {
    private Integer code;//响应编码，0成功1失败
    private String msg;//错误信息
    private Object data;//后端给前端返回的数据

    public static Result success(){
        Result result=new Result();
        result.code=1;
        result.msg="success";
        return result;
    }
    //当请求成功后调用此方法
    public static Result success(Object object){
        Result result=new Result();
        result.data=object;
        result.code=1;
        result.msg="success";
        return result;
    }
    //当请求失败后调用此方法
    public static Result erro(String msg){
        Result result=new Result();
        result.msg=msg;
        result.code=0;
        result.msg="success";
        return result;
    }
}
