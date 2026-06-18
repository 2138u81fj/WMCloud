package com.buka.security;


public interface MyUserDetailsInterface<T> {
    T getUser();

    Long getId();
}
