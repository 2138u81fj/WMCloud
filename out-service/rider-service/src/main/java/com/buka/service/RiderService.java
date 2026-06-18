package com.buka.service;

import com.buka.dto.RiderLoginDto;
import com.buka.dto.RiderRegisterDto;
import com.buka.pojo.Rider;
import com.baomidou.mybatisplus.extension.service.IService;
import com.buka.result.Result;

/**
* @author Lenovo
* @description 针对表【t_rider(骑手表)】的数据库操作Service
* @createDate 2025-10-22 18:08:48
*/
public interface RiderService extends IService<Rider> {

    Result login(RiderLoginDto riderLoginDto);

    Result register(RiderRegisterDto riderRegisterDto);
}
