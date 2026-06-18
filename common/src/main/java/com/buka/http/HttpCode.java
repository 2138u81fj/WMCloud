package com.buka.http;

public enum HttpCode {
    SUCCESS(200, "成功"), SERVER_ERROR(500, "服务器错误"), ERROR(-1, "错误"), UN_LOGIN(401, "未登录"), USER_OR_PASS(403, "用户名或密码错误"), USER_EXIST(404, "用户已存在"), USER_NOT_EXIST(405, "用户不存在"), ACCESS_DENIED(406, "权限不足"), OLD_PASSWORD(407, "旧密码错误"), DISH_USING(408, "该菜品正在被套餐使用，请先删除该菜品的套餐"), SETMEAL_ADD_ERROR(409, "套餐添加失败"), SETMEAL_NOT_FOUND(410, "套餐未找到"), SETMEAL_UPDATE_ERROR(411, "套餐修改失败"), SETMEAL_DELETE_ERROR(412, "套餐删除失败"), DEFAULT_ADDRESS_ERROR(413, "默认地址设置失败"), ORDER_CREATE_ERROR(414, "订单创建失败"), CREDENTIALS_EXPIRED(415, "账户审核中"), ADDRESS_ERROR(416, "地址不准确"), REFUND_ERROR(417, "退款失败");
    private final int code;
    private final String message;

    HttpCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
