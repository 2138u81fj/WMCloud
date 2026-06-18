package com.buka.util;

import com.buka.security.MyUserDetailsInterface;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@ConditionalOnClass(name = "org.springframework.security.authentication.AuthenticationManager")
@Component
public class SecurityUtils {

    public <T> T getCurrentUser() {
        MyUserDetailsInterface<T> principal = (MyUserDetailsInterface<T>) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return principal.getUser();
    }

    public MyUserDetailsInterface<?> getCurrentUserDetails() {
        return (MyUserDetailsInterface<?>) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
