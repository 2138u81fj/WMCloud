package com.buka.util;

import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class BeanUtils {
    public static <T> T copy(Object source, Class<T> clazz) {
        if (source == null) {
            return null;
        }
        T target = null;
        try {
            target = clazz.newInstance();
        } catch (Exception e) {
            e.printStackTrace();
        }
        org.springframework.beans.BeanUtils.copyProperties(source, target);
        return target;
    }

    public static <T> List<T> copyList(List<?> source, Class<T> clazz) {
        if (source == null) {
            return Collections.emptyList();
        }
        return source.stream().map((Function<Object, T>) o -> copy(o, clazz)).collect(Collectors.toList());
    }
}
