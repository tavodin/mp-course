package io.github.tavodin.authorization_server.config;

import io.github.tavodin.authorization_server.entities.User;
import io.github.tavodin.authorization_server.repositories.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.core.oidc.OidcUserInfo;
import org.springframework.security.oauth2.server.authorization.OAuth2Authorization;
import org.springframework.security.oauth2.server.authorization.oidc.authentication.OidcUserInfoAuthenticationContext;
import org.springframework.stereotype.Component;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@Component
public class CustomInfoMapper implements Function<OidcUserInfoAuthenticationContext, OidcUserInfo> {

    private UserRepository userRepository;

    public CustomInfoMapper(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public OidcUserInfo apply(OidcUserInfoAuthenticationContext context) {
        OAuth2Authorization authorization = context.getAuthorization();
        Authentication principal = authorization.getAttribute(Principal.class.getName());

        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));

        Map<String, Object> claims = new HashMap<>();
        claims.put("sub", user.getId());
        claims.put("name", user.getName());
        claims.put("email", user.getEmail());

        List<String> roles = user.getRoles().stream().map(role -> role.getName()).toList();

        claims.put("roles", roles);

        return new OidcUserInfo(claims);
    }
}
