package com.buka.security;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class MerchantSecurityConfig extends WebSecurityConfigurerAdapter {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Autowired
    private MerchantUsernamePasswordFilter usernamePasswordFilter;
    @Autowired
    private MerchantAuthenticationEntryPoint myAuthenticationEntryPoint;
    @Autowired
    private MerchantAccessDeniedHandler myAccessDeniedHandler;

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.csrf().disable();
        http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
        http.formLogin().disable();
        http.logout().disable();
//        http.authorizeRequests().antMatchers("/login", "/register", "/w/*", "/ol/*", "/forwardMessage/*", CommonMessageController.LISTENER_MESSAGE_URL + "/*").permitAll();
        http.authorizeRequests().antMatchers("/login", "/register", "/w/*", "/ol/*", "/forwardMessage/*").permitAll();
        http.authorizeRequests().anyRequest().authenticated();
        http.addFilterBefore(usernamePasswordFilter, UsernamePasswordAuthenticationFilter.class);
        http.exceptionHandling().authenticationEntryPoint(myAuthenticationEntryPoint);
        http.exceptionHandling().accessDeniedHandler(myAccessDeniedHandler);
        http.cors();
    }

    @Bean
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

}
