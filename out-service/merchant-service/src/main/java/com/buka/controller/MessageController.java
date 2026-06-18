//package com.buka.controller;
//
//import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
//import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
//import com.buka.info.AppInfo;
//import com.buka.pojo.Merchant;
//import com.buka.pojo.Message;
//import com.buka.pojo.UserMerchant;
//import com.buka.result.Result;
//import com.buka.service.MessageService;
//import com.buka.service.UserMerchantService;
//import com.buka.util.SecurityUtils;
//import com.buka.vo.UserMerchantVo;
//import com.buka.vo.UserVo;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Date;
//import java.util.List;
//
//@RestController
//@RequestMapping("/message")
//public class MessageController {
//    @Autowired
//    private UserMerchantService userMerchantService;
//    @Autowired
//    private SecurityUtils securityUtils;
//    @Autowired
//    private MessageService messageService;
//
//    @GetMapping("/userList")
//    public Result userList() {
//        Merchant merchant = securityUtils.getCurrentUser();
//        return userMerchantService.userListByMerchantId(merchant.getId());
//    }
//
//    @GetMapping("/getMessagesByUserId/{userId}")
//    public Result getMessagesByUserId(@PathVariable Integer userId) {
//        Merchant merchant = securityUtils.getCurrentUser();
//        LambdaQueryWrapper<Message> messageLambdaQueryWrapper = new LambdaQueryWrapper<>();
//        messageLambdaQueryWrapper.eq(Message::getUserId, userId).eq(Message::getMerchantId, merchant.getId());
//        List<Message> list = messageService.list(messageLambdaQueryWrapper);
//
//        LambdaUpdateWrapper<UserMerchant> updateWrapper = new LambdaUpdateWrapper<>();
//        updateWrapper.eq(UserMerchant::getUserId, userId);
//        updateWrapper.eq(UserMerchant::getMerchantId, merchant.getId());
//        updateWrapper.set(UserMerchant::getMerchantLastTime, new Date());
//        userMerchantService.update(updateWrapper);
//        return Result.success(list);
//    }
//
//    @PutMapping("/updateLastTime/{userId}")
//    public Result updateLastTime(@PathVariable Integer userId) {
//        Merchant merchant = securityUtils.getCurrentUser();
//        LambdaUpdateWrapper<UserMerchant> updateWrapper = new LambdaUpdateWrapper<>();
//        updateWrapper.eq(UserMerchant::getUserId, userId);
//        updateWrapper.eq(UserMerchant::getMerchantId, merchant.getId());
//        updateWrapper.set(UserMerchant::getMerchantLastTime, new Date());
//        return userMerchantService.update(updateWrapper) ? Result.success() : Result.error();
//    }
//
//    @PostMapping("/sendMessageToUser/{userId}")
//    public Result sendMessageToUser(@PathVariable Integer userId, String msg) {
//        Merchant merchant = securityUtils.getCurrentUser();
//        if (messageService.addUserMerchant(userId, merchant.getId())) {
//            Message message = new Message();
//            message.setUserId(userId);
//            message.setMerchantId(merchant.getId());
//            message.setMessage(msg);
//            message.setStatus(AppInfo.MESSAGE_MERCHANT_TO_USER);
//            if (messageService.save(message)) {
//                userMerchantService.updateUserMerchant(merchant.getId(), userId, null, new Date());
//                messageService.sendMessageToUser(merchant, userId, msg);
//                return Result.success();
//            }
//        }
//        return Result.error();
//    }
//}
