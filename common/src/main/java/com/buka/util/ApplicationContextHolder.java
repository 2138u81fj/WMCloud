package com.buka.util;

import org.springframework.context.ApplicationContext;

public abstract class ApplicationContextHolder {
    private static ApplicationContext applicationContext;

    public static void init(ApplicationContext applicationContext) {
        ApplicationContextHolder.applicationContext = applicationContext;
    }

    public static <T> T getBean(Class<T> clazz) {
        return applicationContext.getBean(clazz);
    }

    public static <T> T getBean(String name, Class<T> clazz) {
        return applicationContext.getBean(name, clazz);
    }
}
