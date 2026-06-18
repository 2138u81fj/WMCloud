package com.buka.service;

import com.buka.dto.UserLoginDto;
import com.buka.dto.UserRegisterDto;
import com.buka.pojo.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.buka.result.Result;

/**
* @author Lenovo
* @description 针对表【t_user(用户)】的数据库操作Service
* @createDate 2025-10-20 21:14:09
*/
public interface UserService extends IService<User> {

    Result register(UserRegisterDto userRegisterDto);
    Result login(UserLoginDto userLoginDto);

}
