package ru.giv13.infocrm.security;

import jakarta.servlet.RequestDispatcher;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;
import java.util.UUID;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final UserDetailsService userDetailsService;
    private final DataSource dataSource;

    @Value("${server.servlet.session.cookie.name}")
    private String cookieName;

    @Value("${remember.name}")
    private String rememberName;

    @Value("${remember.validity}")
    private int rememberValidity;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        RememberMeServices rememberMeServices = new RememberMeServices(UUID.randomUUID().toString(), userDetailsService, new JdbcTokenRepository(dataSource));
        rememberMeServices.setCookieName(rememberName);
        rememberMeServices.setParameter(rememberName);
        rememberMeServices.setTokenValiditySeconds(rememberValidity);
        return http
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/auth/**", "/css/**", "/fonts/**", "/img/**", "/js/**").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .usernameParameter("email")
                        .loginPage("/auth/login")
                        .defaultSuccessUrl("/")
                )
                .logout(logout -> logout
                        .logoutUrl("/auth/logout")
                        .logoutSuccessUrl("/auth/login?logout")
                        .invalidateHttpSession(true)
                        .deleteCookies(cookieName, rememberName)
                )
                .rememberMe(remember -> remember
                        .rememberMeServices(rememberMeServices)
                )
                .exceptionHandling(ex -> ex.accessDeniedHandler((request, response, exception) -> {
                    response.setStatus(HttpStatus.FORBIDDEN.value());
                    request.setAttribute(RequestDispatcher.ERROR_STATUS_CODE, HttpStatus.FORBIDDEN.value());
                    request.getRequestDispatcher("/error").forward(request, response);
                }))
                .build();
    }

    @Bean
    public static PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
