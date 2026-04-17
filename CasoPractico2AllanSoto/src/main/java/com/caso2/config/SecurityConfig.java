package com.caso2.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import java.io.IOException;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(requests -> {
            requests.requestMatchers("/js/**", "/css/**", "/webjars/**").permitAll();
            requests.requestMatchers("/", "/login", "/errores/**").permitAll();

            requests.requestMatchers("/evento/listado").hasAnyRole("ADMIN", "ORGANIZADOR", "CLIENTE");
            requests.requestMatchers("/evento/consultas", "/evento/buscar").hasAnyRole("ADMIN", "ORGANIZADOR",
                    "CLIENTE");

            requests.requestMatchers("/evento/nuevo", "/evento/guardar", "/evento/modificar/**", "/evento/eliminar/**")
                    .hasAnyRole("ADMIN", "ORGANIZADOR");

            requests.requestMatchers("/usuario/**", "/rol/**").hasRole("ADMIN");

            requests.anyRequest().authenticated();
        });

        http.formLogin(form -> form.loginPage("/login")
                .loginProcessingUrl("/login")
                .successHandler(customSuccessHandler())
                .failureUrl("/login?error=true")
                .permitAll()).logout(logout -> logout.logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll())
                .exceptionHandling(exceptions -> exceptions.accessDeniedPage("/errores/403"));

        return http.build();
    }

    @Bean
    public AuthenticationSuccessHandler customSuccessHandler() {
        return new AuthenticationSuccessHandler() {
            @Override
            public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                    Authentication authentication) throws IOException, ServletException {

                boolean isAdmin = false;
                boolean isOrganizador = false;
                for (GrantedAuthority auth : authentication.getAuthorities()) {
                    if ("ROLE_ADMIN".equals(auth.getAuthority())) {
                        isAdmin = true;
                    }
                    if ("ROLE_ORGANIZADOR".equals(auth.getAuthority())) {
                        isOrganizador = true;
                    }
                }

                if (isAdmin) {
                    response.sendRedirect("/usuario/listado");
                } else if (isOrganizador) {
                    response.sendRedirect("/evento/listado");
                } else {
                    response.sendRedirect("/");
                }
            }
        };
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return org.springframework.security.crypto.password.NoOpPasswordEncoder.getInstance();
    }

    @Autowired
    public void configurerGlobal(AuthenticationManagerBuilder build,
            @Lazy PasswordEncoder passwordEncoder,
            @Lazy UserDetailsService userDetailsService) throws Exception {
        build.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder);
    }
}
