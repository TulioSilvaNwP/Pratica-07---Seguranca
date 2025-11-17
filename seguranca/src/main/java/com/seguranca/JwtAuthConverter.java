package com.seguranca;

import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;

public class JwtAuthConverter extends JwtAuthenticationConverter {
    public JwtAuthConverter() {
        setJwtGrantedAuthoritiesConverter(new JwtRoleConverter());
    }
}
