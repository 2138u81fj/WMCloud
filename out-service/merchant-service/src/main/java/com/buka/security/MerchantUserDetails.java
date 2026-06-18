package com.buka.security;

import com.buka.pojo.Merchant;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@AllArgsConstructor
public class MerchantUserDetails implements UserDetails, MyUserDetailsInterface<Merchant> {

    private Merchant merchant;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }

    @Override
    public String getPassword() {
        return merchant.getPassword();
    }

    @Override
    public String getUsername() {
        return merchant.getUsername();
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
        return merchant.getApplyStatus() == 1;
    }

    @Override
    public boolean isEnabled() {
        return merchant.getStatus() == 1;
    }

    public Merchant getUser() {
        return merchant;
    }

    @Override
    public Long getId() {
        return merchant.getId();
    }
}
