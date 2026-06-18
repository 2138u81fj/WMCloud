package com.buka.service;

import com.buka.dto.MerchantLoginDto;
import com.buka.dto.MerchantRegisterDto;
import com.buka.pojo.Merchant;
import com.baomidou.mybatisplus.extension.service.IService;
import com.buka.result.Result;

/**
* @author Lenovo
* @description 针对表【t_merchant(商家)】的数据库操作Service
* @createDate 2025-10-22 18:08:26
*/
public interface MerchantService extends IService<Merchant> {

    Result login(MerchantLoginDto merchantLoginDto);

    Result register(MerchantRegisterDto merchantRegisterDto);
}
