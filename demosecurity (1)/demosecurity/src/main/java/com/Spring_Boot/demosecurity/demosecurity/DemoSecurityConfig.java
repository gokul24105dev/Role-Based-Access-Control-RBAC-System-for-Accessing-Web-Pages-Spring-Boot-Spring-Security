package com.Spring_Boot.demosecurity.demosecurity;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class DemoSecurityConfig {

    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource)
    {
        return new JdbcUserDetailsManager(dataSource);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception
    {
        http.authorizeHttpRequests(configurer ->
                configurer
                        .requestMatchers("/").hasRole("EMPLOYEE")
                        .requestMatchers("/leaders/**").hasRole("MANAGER")
                        .requestMatchers("/systems/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
        )
                .formLogin(form ->
                        form
                                .loginPage("/showLoginPage")
                                .loginProcessingUrl("/authenticateTheUser")
                                .permitAll()
                        )

                .logout(logout -> logout.permitAll()

        ).exceptionHandling(configurer -> configurer.accessDeniedPage("/access-denied"));
        return http.build();
    }

       /*@Bean
    public InMemoryUserDetailsManager userDetailsManager()
    {
        UserDetails aiden = User.builder()
                .username("aiden@sample")
                .password("{noop}sample123")
                .roles("EMPLOYEE")
                .build();
        UserDetails bob = User.builder()
                .username("bob@sample")
                .password("{noop}sample123")
                .roles("EMPLOYEE" , "MANAGER")
                .build();
        UserDetails chris = User.builder()
                .username("chris@sample")
                .password("{noop}sample123")
                .roles( "EMPLOYEE" , "MANAGER" , "ADMIN")
                .build();

        return new InMemoryUserDetailsManager(aiden , bob , chris);
    }*/
}
