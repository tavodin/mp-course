package io.github.tavodin.authorization_server.config;

import io.github.tavodin.authorization_server.entities.User;
import io.github.tavodin.authorization_server.repositories.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.core.oidc.OidcScopes;
import org.springframework.security.oauth2.server.authorization.token.JwtEncodingContext;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenCustomizer;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Configuration
public class TokenCustomizerConfig {

    private UserRepository userRepository;

    public TokenCustomizerConfig(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Bean
    public OAuth2TokenCustomizer<JwtEncodingContext> jwtCustomizer() {
        return context -> {
            Authentication principal = context.getPrincipal();

            if(context.getTokenType().getValue().equals("access_token")) {
                Set<String> authorities = principal.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.toSet());

                context.getClaims().claim("role", authorities);
            }

            if(context.getTokenType().getValue().equals("id_token")) {
                String email = principal.getName();
                Set<String> scopes = context.getAuthorizedScopes();

                User user = userRepository.findByEmail(email)
                        .orElseThrow(() -> new UsernameNotFoundException("Username not found"));

                context.getClaims().claim("sub", user.getId());

                List<String> roles = user.getRoles().stream().map(role -> role.getName()).toList();

                context.getClaims().claim("roles", roles);

                if(scopes.contains(OidcScopes.PROFILE)) {
                    context.getClaims().claim("name", user.getName());
                }

                if(scopes.contains(OidcScopes.EMAIL)) {
                    context.getClaims().claim("email", user.getEmail());
                }
            }
        };
    }
}
