package com.buka.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.buka.dto.AddressDto;
import com.buka.http.HttpCode;
import com.buka.pojo.Address;
import com.buka.pojo.User;
import com.buka.result.Result;
import com.buka.service.AddressService;
import com.buka.mapper.AddressMapper;
import com.buka.service.UserService;
import com.buka.system.SystemException;
import com.buka.util.BaiduGeo;
import com.buka.util.BaiduUtils;
import com.buka.util.BeanUtils;
import com.buka.util.SecurityUtils;
import com.buka.vo.AddressVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
* @author Lenovo
* @description 针对表【t_address(地址表)】的数据库操作Service实现
* @createDate 2025-11-01 13:42:20
*/
@Service
public class AddressServiceImpl extends ServiceImpl<AddressMapper, Address>
    implements AddressService{

    @Autowired
    private UserService userService;
    @Autowired(required = false)
    private BaiduUtils baiduUtils;
    @Autowired(required = false)
    private SecurityUtils securityUtils;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result addAddress(AddressDto addressDto) {
        BaiduGeo lngLatByAddress = baiduUtils.getLngLatByAddress(addressDto.getAddress());
        if (lngLatByAddress == null) {
            return Result.error(HttpCode.ADDRESS_ERROR);
        }
        User user = securityUtils.getCurrentUser();
        Address address = BeanUtils.copy(addressDto, Address.class);
        address.setUserId(user.getId());
        address.setLng(lngLatByAddress.getLng());
        address.setLat(lngLatByAddress.getLat());
        if (save(address)) {
            if (addressDto.getIsDefault() == 1) {
                LambdaUpdateWrapper<User> userLambdaUpdateWrapper = new LambdaUpdateWrapper<>();
                userLambdaUpdateWrapper.eq(User::getId, user.getId());
                userLambdaUpdateWrapper.set(User::getAddressId, address.getId());
                if (userService.update(userLambdaUpdateWrapper)) {
                    return Result.success();
                }
                throw new SystemException(HttpCode.DEFAULT_ADDRESS_ERROR);
            }
            return Result.success();
        }
        return Result.error();
    }

    @Override
    public Result getAddressList() {
        User user = securityUtils.getCurrentUser();
        LambdaQueryWrapper<Address> addressLambdaQueryWrapper = new LambdaQueryWrapper<>();
        addressLambdaQueryWrapper.eq(Address::getUserId, user.getId());
        List<Address> addressList = list(addressLambdaQueryWrapper);
        List<AddressVo> addressVos = BeanUtils.copyList(addressList, AddressVo.class);
        User byId = userService.getById(user.getId());
        if (byId.getAddressId() != null) {
            for (AddressVo addressVo : addressVos) {
                if (addressVo.getId().equals(byId.getAddressId())) {
                    addressVo.setDefault(true);
                }
            }
        }
        return Result.success(addressVos);
    }
}




