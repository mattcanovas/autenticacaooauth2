package br.com.fiap.autenticacaooauth2.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfigurations {
    @Bean
    SecurityFilterChain secuirtyFilterchain(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(authorizeRequests -> {
            authorizeRequests.requestMatchers("/public").permitAll()
                .requestMatchers("/logout").permitAll()
                .anyRequest().authenticated();
        })
        .oauth2Login(Customizer.withDefaults())
        // .oauth2ResourceServer(OAuth2ResourceServerConfigurer::jwt)
        .build();
    }
}
