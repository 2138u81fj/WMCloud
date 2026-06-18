package com.buka.info;

public class AppInfo {

    public static final String REDIS_USER_KEY = "wm:user:";
    public static final String REDIS_MERCHANT_KEY = "wm:merchant:";
    public static final String REDIS_PLATFORM_KEY = "wm:platform:";
    public static final String REDIS_RIDER_KEY = "wm:rider:";

    public static final int MESSAGE_USER_TO_MERCHANT = 1;
    public static final int MESSAGE_MERCHANT_TO_USER = 2;

    public static final String HOST_USER = "http://localhost:9001";
    public static final String HOST_MERCHANT = "http://localhost:9002";

    public static String getRedisUserKey(Long id) {
        return REDIS_USER_KEY + id;
    }

    public static String getRedisPlatformKey(Long id) {
        return REDIS_PLATFORM_KEY + id;
    }

    public static String getRedisMerchantKey(Long id) {
        return REDIS_MERCHANT_KEY + id;
    }

    public static String getRedisRiderKey(Long id) {
        return REDIS_RIDER_KEY + id;
    }
}
