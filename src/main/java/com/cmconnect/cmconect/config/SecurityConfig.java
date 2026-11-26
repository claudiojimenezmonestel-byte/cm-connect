package com.cmconnect.cmconect.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

// Spring Security con login por formulario y control de acceso basado en roles (ADMIN / USER).
//
// - Rutas públicas: accesibles a cualquier visitante sin autenticarse.
// - Rutas operativas: accesibles a ADMIN y USER.
// - Rutas sensibles: accesibles únicamente a ADMIN.
@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                // Acceso público
                .requestMatchers(
                        "/login",
                        "/css/**",
                        "/js/**",
                        "/img/**"
                ).permitAll()

                // Vistas públicas para visitantes
                .requestMatchers(
                        "/",
                        "/servicios",
                        "/proyectos",
                        "/plantas",
                        "/empresa",
                        "/clientes",
                        "/categorias",
                        "/nosotros",
                        "/contacto",
                        "/contacto/enviar",
                        "/contacto/gracias"
                ).permitAll()

                // ADMIN y USER
                .requestMatchers(
                        "/servicios/admin",
                        "/servicios/nuevo",
                        "/servicios/guardar",
                        "/servicios/editar/**",
                        "/servicios/eliminar/**",

                        "/categorias/admin",
                        "/categorias/nuevo",
                        "/categorias/guardar",
                        "/categorias/editar/**",
                        "/categorias/eliminar/**",

                        "/proyectos/admin",
                        "/proyectos/nuevo",
                        "/proyectos/guardar",
                        "/proyectos/editar/**",
                        "/proyectos/eliminar/**",

                        "/clientes/admin",
                        "/clientes/nuevo",
                        "/clientes/guardar",
                        "/clientes/editar/**",
                        "/clientes/eliminar/**",

                        "/areas/admin",
                        "/areas/nuevo",
                        "/areas/guardar",
                        "/areas/editar/**",
                        "/areas/eliminar/**",

                        "/empresa/editar",
                        "/empresa/guardar",

                        "/solicitudes/**"
                ).hasAnyRole("ADMIN", "USER")

                // Solo ADMIN
                .requestMatchers(
                        "/usuarios/**",
                        "/roles/**"
                ).hasRole("ADMIN")

                // Cualquier otra ruta requiere estar autenticado
                .anyRequest().authenticated()
                )

                .formLogin(login -> login
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .usernameParameter("username")
                .passwordParameter("password")
                .defaultSuccessUrl("/", true)
                .permitAll()
                )

                .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/")
                .permitAll()
                );
        

        return http.build();
    }
}