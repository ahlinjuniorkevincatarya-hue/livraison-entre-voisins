package com.tp.livraisonentrevoisin.security;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;

import java.io.IOException;

@Configuration
@EnableMethodSecurity                       // active @PreAuthorize
public class SecurityConfig {

    private static final AuthenticationEntryPoint NON_AUTHENTIFIE = (request, response, ex) ->
            ecrireJson(response, 401, "Authentification requise (identifiants invalides ou compte bloqué)");

    private static final AccessDeniedHandler ACCES_REFUSE = (request, response, ex) ->
            ecrireJson(response, 403, "Accès refusé : droits insuffisants");

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // public
                        .requestMatchers("/api/auth/**", "/api/quartiers", "/login", "/error", "/h2-console/**").permitAll()
                        // administrateur
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        // agence (le contrôle « c'est bien MON agence » est fait par @PreAuthorize)
                        .requestMatchers("/api/agences/*/produits/**",
                                "/api/agences/*/commandes/**",
                                "/api/agences/*/quartiers/**").hasRole("AGENCE")
                        // voisin
                        .requestMatchers("/api/groupes/**", "/api/participations/**",
                                "/api/articles/**", "/api/voisins/**").hasRole("VOISIN")
                        // le reste (catalogue, profil...) : tout utilisateur connecté
                        .anyRequest().authenticated())
                .formLogin(Customizer.withDefaults())                               // pages Thymeleaf (navigateur)
                .httpBasic(basic -> basic.authenticationEntryPoint(NON_AUTHENTIFIE)) // Postman : onglet Authorization > Basic Auth
                .exceptionHandling(ex -> ex
                        .defaultAuthenticationEntryPointFor(NON_AUTHENTIFIE,
                                requete -> requete.getRequestURI().startsWith("/api/"))
                        .accessDeniedHandler(ACCES_REFUSE))
                .csrf(csrf -> csrf.ignoringRequestMatchers("/api/**", "/h2-console/**"))
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

    private static void ecrireJson(HttpServletResponse response, int statut, String message) throws IOException {
        response.setStatus(statut);
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"erreur\":\"" + message + "\"}");
    }
}