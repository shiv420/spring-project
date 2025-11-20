package com.shgeek.springsec.config;

import com.shgeek.springsec.exception.CustomExceptionEntryPoint;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import java.util.Collections;
import java.util.List;

@Configuration
public class ProjectSecurityConfig {

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests((requests) ->
                requests.requestMatchers("/api/v1/cards/*").authenticated()
                        .requestMatchers("/api/v1/*").permitAll());

        http.formLogin(AbstractHttpConfigurer::disable);
        http.csrf(AbstractHttpConfigurer::disable);
        http.httpBasic(hbc ->
                hbc.authenticationEntryPoint(new CustomExceptionEntryPoint()));

        http.cors(cors ->
                cors.configurationSource(corsConfigurationSource()));

        return (SecurityFilterChain)http.build();
    }


    private CorsConfigurationSource corsConfigurationSource(){
        return new CorsConfigurationSource() {
            @Override
            public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
                CorsConfiguration config = new CorsConfiguration();
                config.setAllowedOrigins(Collections.singletonList("*"));
                config.setAllowedMethods(List.of ("POST"));
                config.setAllowedHeaders(Collections.singletonList("*"));
                config.setMaxAge(3600L);
                return config;
            }
        };
    }


    // Commenting as customer service created.
    /*@Bean
    public UserDetailsService userDetailsService(DataSource ds){
        return new JdbcUserDetailsManager(ds);
    }*/

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


   /* @Bean
    public DataSource dataSource() {
        HikariConfig config = new HikariConfig();
        config.setUsername("admin");
        config.setJdbcUrl("jdbc:mysql://localhost:3306/springsec?useSSL=false&serverTimezone=UTC");
        config.setPassword(new String(Base64.getDecoder().decode ("YWRtaW4=")));

        return new HikariDataSource(config);
    }*/
}
