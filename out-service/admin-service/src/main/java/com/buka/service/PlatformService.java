package com.buka.service;

import com.buka.dto.PlatformLoginDto;
import com.buka.pojo.Platform;
import com.baomidou.mybatisplus.extension.service.IService;
import com.buka.result.Result;

/**
* @author Lenovo
* @description 针对表【t_platform(平台表)】的数据库操作Service
* @createDate 2025-10-22 18:06:19
*/
public interface PlatformService extends IService<Platform> {

    Result login(PlatformLoginDto platformLoginDto);

}
