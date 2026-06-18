package com.buka.controller;

import com.buka.result.Result;
import com.buka.util.QiNiuYunUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@ConditionalOnClass(name = "com.qiniu.storage.Configuration")
@RestController
public class CommonUploadController {

    @Autowired
    private QiNiuYunUtils qiNiuYunUtils;

    @PostMapping("/updateImage")
    public Result updateImage(MultipartFile image) throws IOException {
        String uri = qiNiuYunUtils.uploadInputStream(image.getInputStream(), UUID.randomUUID() + ".png");
        return Result.success(uri);
    }
}
