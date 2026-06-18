package com.buka.security;

import com.buka.pojo.Rider;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@AllArgsConstructor
public class RiderUserDetails implements UserDetails, MyUserDetailsInterface<Rider> {

    private Rider user;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return user.getApplyStatus() == 1;
    }

    @Override
    public boolean isEnabled() {
        return user.getStatus() == 1;
    }

    @Override
    public Rider getUser() {
        return user;
    }

    @Override
    public Long getId() {
        return user.getId();
    }
}
