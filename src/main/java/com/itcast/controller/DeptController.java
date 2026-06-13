package com.itcast.controller;

import com.itcast.pojo.Dept;
import com.itcast.pojo.Result;
import com.itcast.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//控制器层
@RestController

//@RequestMapping 可以在类上跟方法上，在类上是可选，在方法上是必选
//完整=类上+方法上
//类上路径是总路径
@RequestMapping("/depts")
public class DeptController {
    @Autowired
    private DeptService deptService;

    /* @RequestMapping(value = "/depts",method= RequestMethod.GET)*/
    @GetMapping
    public Result list() {
        System.out.println("查询所有部门列表");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    /**
     * 删除部门接口 DELETE /depts?id=1
     */
    //方式一：通过httpservletrequest获取请求参数
/*    @DeleteMapping("/depts")
    public Result delete(HttpServletRequest request){
        String idStr=request.getParameter("id");
        int id=Integer.parseInt(idStr);
        System.out.println("根据ID删除部门："+id);
        return Result.success();
    }*/
    //方式二
/*    @DeleteMapping("/depts")
    public Result delete(@RequestParam(value = "id",required = false) Integer deptId) {

        System.out.println("根据ID删除部门：" + deptId);
        return Result.success();
    }*/
    //方式·三 如果请求参数与形参变量名相同
    @DeleteMapping
    public Result delete(Integer id) {
        System.out.println("根据ID删除部门：" + id);
        deptService.deleteDeptById(id);
        return Result.success();
    }
    @PostMapping
    public Result savaDept(@RequestBody Dept dept){
        System.out.println("新增部门："+dept);
        deptService.saveDept(dept);//最后写这个在alt+回车就能生成接口deptservice
        return Result.success();
    }
    //根据部门ID查询部门
    //@pathvariable注解表示参数作为路径传参
    @GetMapping("/{id}")
    public Result getDeptInfo(@PathVariable Integer id){
        System.out.println("根据部门ID查询部门："+id);
        Dept dept=deptService.getDeptById(id);
        return  Result.success(dept);
    }
    //修改部门
    @PutMapping
    public Result updateDept(@RequestBody Dept dept){
        System.out.println("修改部门："+dept);
        deptService.updateDept(dept);
        return Result.success();
    }
}