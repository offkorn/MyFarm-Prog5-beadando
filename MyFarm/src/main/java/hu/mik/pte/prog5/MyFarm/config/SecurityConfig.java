package hu.mik.pte.prog5.MyFarm.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig
{

    @Bean
    public InMemoryUserDetailsManager users()
    {

        UserDetails admin = User.withUsername("admin")
                .password("{noop}admin")
                .roles("ADMIN")
                .build();

        UserDetails user = User.withUsername("user")
                .password("{noop}user")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, user);
    }


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception
    {

        return http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> {})
                .authorizeHttpRequests(auth -> auth

                        // ---- PUBLIC / USER / ADMIN: GET listák ----
                        .requestMatchers(HttpMethod.GET, "/api/vehicles/**").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/parcels/**").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/works/active").hasAnyRole("USER","ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/works/**").hasRole("ADMIN")

                        // ---- USER jogosultságok ----
                        .requestMatchers(HttpMethod.PUT, "/api/vehicles/*/report").hasAnyRole("USER","ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/works/*/done").hasAnyRole("USER","ADMIN")

                        // ---- ADMIN ONLY: módosítások ----
                        .requestMatchers(HttpMethod.PUT, "/api/vehicles/*/fix").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/vehicles/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/vehicles/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/vehicles/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/api/parcels/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/parcels/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/parcels/**").hasRole("ADMIN")

                        // minden más bejelentkezést igényel
                        .anyRequest().authenticated()
                )
                .httpBasic(httpBasic -> {})
                .build();
    }



}
