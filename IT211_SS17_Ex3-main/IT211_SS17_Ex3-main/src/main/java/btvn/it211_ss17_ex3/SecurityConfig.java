package btvn.it211_ss17_ex3;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().authenticated()
                )
                .httpBasic(basic -> {});

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return new InMemoryUserDetailsManager(
                User.withUsername("po")
                        .password("{noop}123456")
                        .roles("PO")
                        .build(),

                User.withUsername("sm")
                        .password("{noop}123456")
                        .roles("SM")
                        .build(),

                User.withUsername("dev")
                        .password("{noop}123456")
                        .roles("DEV")
                        .build(),

                User.withUsername("qa")
                        .password("{noop}123456")
                        .roles("QA")
                        .build()
        );
    }
}