package com.sky.controller.admin;

import com.sky.result.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CommomCtroller {

    @PostMapping("/admin/common/upload")
    public Result ok(){
        return Result.success();
    }

}
