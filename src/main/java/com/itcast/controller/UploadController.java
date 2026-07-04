package com.itcast.controller;

import com.itcast.pojo.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
public class UploadController {
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws IOException {
        System.out.println("文件上传：" + file.getOriginalFilename());
        //获取原始文件名
        String originalFilename = file.getOriginalFilename();
        //获取文件后缀
        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        //生成唯一文件名
        String filename = UUID.randomUUID() + ext;
        //保存文件到nginx静态目录
        String uploadPath = "C:/schoolware/nginx-1.22.0-web/html/images/";
        File dir = new File(uploadPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        file.transferTo(new File(uploadPath + filename));
        return Result.success("/images/" + filename);
    }
}
