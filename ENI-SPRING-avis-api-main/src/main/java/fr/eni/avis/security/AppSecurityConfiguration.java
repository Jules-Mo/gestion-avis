package fr.eni.avis.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@Configuration
@EnableWebSecurity
public class AppSecurityConfiguration {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {

        http
                .csrf(csrf -> csrf.disable())

                // login web + API
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                )

                .authorizeHttpRequests(auth -> auth

                        // 🌍 PUBLIC
                        .requestMatchers("/", "/login/**", "/oauth2/**").permitAll()

                        // 🔐 API
                        .requestMatchers(HttpMethod.GET, "/api/avis/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/api/avis/**").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/api/avis/**").authenticated()

                        // 🛑 ADMIN
                        .requestMatchers(HttpMethod.DELETE, "/api/avis/**").hasRole("ADMIN")

                        .anyRequest().authenticated()
                )

                // LOGIN WEB (Keycloak)
                .oauth2Login(oauth2 -> oauth2
                        .defaultSuccessUrl("/", true)
                )

                // POSTMAN / API JWT
                .oauth2ResourceServer(oauth2 ->
                        oauth2.jwt(jwt ->
                                jwt.jwtAuthenticationConverter(jwtAuthConverter())
                        )
                )

                // LOGOUT PROPRE KEYCLOAK
                .logout(logout -> logout
                        .logoutSuccessUrl(
                                "http://localhost:8081/realms/ENI/protocol/openid-connect/logout" +
                                        "?redirect_uri=http://localhost:8080/"
                        )
                );

        return http.build();
    }

    @Bean
    public Converter<Jwt, ? extends AbstractAuthenticationToken> jwtAuthConverter() {

        return jwt -> {

            Map<String, Object> realmAccess = jwt.getClaim("realm_access");

            List<String> roles = realmAccess == null
                    ? List.of()
                    : (List<String>) realmAccess.getOrDefault("roles", List.of());

            Collection<SimpleGrantedAuthority> authorities =
                    roles.stream()
                            .map(r -> new SimpleGrantedAuthority("ROLE_" + r))
                            .toList();

            return new JwtAuthenticationToken(jwt, authorities);
        };
    }
}
