package com.microservices.demo.elastic.query.service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Created by ManitKumarPanda on 10/12/25.
 */

@Configuration
public class WebSecurityConfig {

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .authorizeHttpRequests(authorize -> authorize
            .requestMatchers("/**").permitAll()
            .anyRequest().authenticated()
        )
        .httpBasic(httpBasic -> {
          // default config, no extra customization
        })
        .csrf(AbstractHttpConfigurer::disable);

    return http.build();
  }

}
