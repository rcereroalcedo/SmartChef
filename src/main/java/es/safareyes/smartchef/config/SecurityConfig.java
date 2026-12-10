package es.safareyes.smartchef.config;

import es.safareyes.smartchef.security.*;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final EntradaNoAutenticada entradaNoAutenticada;
    private final AccesoDenegado accesoDenegado;

    @Bean
    @Order(1)
    SecurityFilterChain cadenaPublica(HttpSecurity http) throws Exception {
        return http
                .securityMatcher("/swagger-ui/**", "/v3/api-docs/**", "/error")
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                .build();
    }

    @Bean
    @Order(2)
    SecurityFilterChain cadenaApi(HttpSecurity http,
                                  JwtService jwtService,
                                  UsuarioDetailsService usuarioDetailsService) throws Exception {
        return http
                .securityMatcher("/api/**")
                .csrf(csrf -> csrf.disable())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/recetas/**",
                                "/api/v1/ingredientes/**", "/api/v1/fotos/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/recetas/buscar-por-ingredientes")
                        .hasRole("USUARIO")
                        .requestMatchers(HttpMethod.POST, "/api/v1/recetas",
                                "/api/v1/recetas/{id}/fotos").hasRole("CHEF")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/recetas/{id}")
                        .hasAnyRole("CHEF", "ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/recetas/{id}")
                        .hasAnyRole("CHEF", "ADMIN")
                        .requestMatchers("/api/v1/despensa/**", "/api/v1/listas-compra/**",
                                "/api/v1/colecciones/**", "/api/v1/registros/**").hasRole("USUARIO")
                        .requestMatchers("/api/v1/informes/**").hasAnyRole("ADMIN", "CHEF")
                        .anyRequest().authenticated())
                .addFilterBefore(
                        new JwtAuthenticationFilter(jwtService, usuarioDetailsService),
                        UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(
                        new JwtAuthenticationFilter(jwtService, usuarioDetailsService),
                        UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(entradaNoAutenticada)
                        .accessDeniedHandler(accesoDenegado))
                .build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    AuthenticationManager authenticationManager(UsuarioDetailsService detallesService,
                                                PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider proveedor = new DaoAuthenticationProvider(detallesService);
        proveedor.setPasswordEncoder(passwordEncoder);
        return new ProviderManager(proveedor);
    }
}