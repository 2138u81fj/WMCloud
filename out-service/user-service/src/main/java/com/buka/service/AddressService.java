package com.buka.service;

import com.buka.dto.AddressDto;
import com.buka.pojo.Address;
import com.baomidou.mybatisplus.extension.service.IService;
import com.buka.result.Result;

/**
* @author Lenovo
* @description 针对表【t_address(地址表)】的数据库操作Service
* @createDate 2025-11-01 13:42:20
*/
public interface AddressService extends IService<Address> {

    Result getAddressList();

    Result addAddress(AddressDto addressDto);

}
