package com.buka.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.buka.dto.MerchantLoginDto;
import com.buka.dto.MerchantRegisterDto;
import com.buka.http.HttpCode;
import com.buka.info.AppInfo;
import com.buka.pojo.Merchant;
import com.buka.result.Result;
import com.buka.security.MyUserDetailsInterface;
import com.buka.service.MerchantService;
import com.buka.mapper.MerchantMapper;
import com.buka.util.BaiduGeo;
import com.buka.util.BaiduUtils;
import com.buka.util.JwtUtil;
import com.buka.util.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
* @author Lenovo
* @description 针对表【t_merchant(商家)】的数据库操作Service实现
* @createDate 2025-10-22 18:08:26
*/
@Service
public class MerchantServiceImpl extends ServiceImpl<MerchantMapper, Merchant>
    implements MerchantService{
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired(required = false)
    private BaiduUtils baiduUtils;
    @Autowired
    private SecurityUtils securityUtils;

    @Override
    public Result register(MerchantRegisterDto merchantRegisterDto) {
        BaiduGeo lngLatByAddress = baiduUtils.getLngLatByAddress(merchantRegisterDto.getMerchantAddress());
        if (lngLatByAddress == null) {
            return Result.error(HttpCode.ADDRESS_ERROR);
        }
        long count = count(new LambdaQueryWrapper<Merchant>().eq(Merchant::getUsername, merchantRegisterDto.getUsername()));
        if (count > 0) {
            return Result.error(HttpCode.USER_EXIST);
        }
        Merchant merchant = new Merchant();
        merchant.setUsername(merchantRegisterDto.getUsername());
        merchant.setPassword(passwordEncoder.encode(merchantRegisterDto.getPassword()));
        merchant.setMerchantName(merchantRegisterDto.getMerchantName());
        merchant.setMerchantAddress(merchantRegisterDto.getMerchantAddress());
        merchant.setContact(merchantRegisterDto.getContact());
        merchant.setProvince(merchantRegisterDto.getProvince());
        merchant.setCity(merchantRegisterDto.getCity());
        merchant.setLng(lngLatByAddress.getLng());
        merchant.setLat(lngLatByAddress.getLat());

        merchant.setStatus(1);
        merchant.setApplyStatus(0);
        System.out.println(merchant);
        return save(merchant) ? Result.success() : Result.error();
    }

    @Override
    public Result login(MerchantLoginDto merchantLoginDto) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(merchantLoginDto.getUsername(), merchantLoginDto.getPassword());
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        if (authenticate != null) {
            MyUserDetailsInterface<Merchant> userDetails = (MyUserDetailsInterface<Merchant>) authenticate.getPrincipal();
            String redisKey = AppInfo.getRedisMerchantKey(userDetails.getUser().getId());
            String token = jwtUtil.getToken(redisKey);
            redisTemplate.opsForValue().set(redisKey, userDetails.getUser(), 30, TimeUnit.MINUTES);
            return Result.success(token);
        }
        return Result.error(HttpCode.USER_OR_PASS);
    }
//
//    @Override
//    public Result getDishAndSetmealList(int merchantId) {
//        LambdaQueryWrapper<Dish> dishLambdaQueryWrapper = new LambdaQueryWrapper<>();
//        dishLambdaQueryWrapper.select(Dish::getId, Dish::getDishName, Dish::getDishImg, Dish::getPrice);
//        dishLambdaQueryWrapper.eq(Dish::getMerchantId, merchantId);
//        dishLambdaQueryWrapper.eq(Dish::getStatus, 1);
//        // 查询菜品
//        List<Dish> dishList = dishService.list(dishLambdaQueryWrapper);
//        List<DishAndSetmealVo> dishAndSetmealVoList = dishList.stream().map(dish -> {
//            DishAndSetmealVo dishAndSetmealVo = new DishAndSetmealVo();
//            dishAndSetmealVo.setDishId(dish.getId());
//            dishAndSetmealVo.setName(dish.getDishName());
//            dishAndSetmealVo.setImg(dish.getDishImg());
//            dishAndSetmealVo.setPrice(dish.getPrice());
//            return dishAndSetmealVo;
//        }).collect(Collectors.toList());
//        LambdaQueryWrapper<Setmeal> setmealLambdaQueryWrapper = new LambdaQueryWrapper<>();
//        setmealLambdaQueryWrapper.select(Setmeal::getId, Setmeal::getSetmealName, Setmeal::getSetmealImg, Setmeal::getSetmealPrice);
//        setmealLambdaQueryWrapper.eq(Setmeal::getMerchantId, merchantId);
//        setmealLambdaQueryWrapper.eq(Setmeal::getStatus, 1);
//        // 获取套餐
//        List<Setmeal> setmealList = setmealService.list(setmealLambdaQueryWrapper);
//        // 获取套餐中的菜品
//        List<Integer> setmealIdList = setmealList.stream().map(Setmeal::getId).collect(Collectors.toList());
//        LambdaQueryWrapper<SetmealDish> setmealDishLambdaQueryWrapper = new LambdaQueryWrapper<>();
//        setmealDishLambdaQueryWrapper.select(SetmealDish::getSetmealId, SetmealDish::getName, SetmealDish::getNum);
//        setmealDishLambdaQueryWrapper.in(SetmealDish::getSetmealId, setmealIdList);
//        List<SetmealDish> setmealDishList = setmealDishService.list(setmealDishLambdaQueryWrapper);
//        // 获取套餐中菜品的提示信息
//        Map<Integer, String> tipMap = new HashMap<>();
//        for (SetmealDish setmealDish : setmealDishList) {
//            if (tipMap.containsKey(setmealDish.getSetmealId())) {
//                tipMap.put(setmealDish.getSetmealId(), tipMap.get(setmealDish.getSetmealId()) + setmealDish.getName() + "*" + setmealDish.getNum() + " ");
//            } else {
//                tipMap.put(setmealDish.getSetmealId(), setmealDish.getName() + "*" + setmealDish.getNum() + " ");
//            }
//        }
//        for (Setmeal setmeal : setmealList) {
//            DishAndSetmealVo dishAndSetmealVo = new DishAndSetmealVo();
//            dishAndSetmealVo.setSetmealId(setmeal.getId());
//            dishAndSetmealVo.setName(setmeal.getSetmealName());
//            dishAndSetmealVo.setImg(setmeal.getSetmealImg());
//            dishAndSetmealVo.setPrice(setmeal.getSetmealPrice());
//            dishAndSetmealVo.setTip(tipMap.get(setmeal.getId()));
//            dishAndSetmealVoList.add(dishAndSetmealVo);
//        }
//        return Result.success(dishAndSetmealVoList);
//    }
//
//    @Override
//    public int newCount(LambdaQueryWrapper<Merchant> merchantLambdaQueryWrapper) {
//        return getBaseMapper().newCount(merchantLambdaQueryWrapper);
//    }
}




