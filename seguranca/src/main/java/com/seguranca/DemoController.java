package com.seguranca;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/public")
    public String publico() {
        return "Acesso público";
    }

    @GetMapping("/user")
    public String usuario(@AuthenticationPrincipal Jwt jwt) {
        return "Acesso autenticado como USER. Sub: " + jwt.getSubject();
    }

    @GetMapping("/admin")
    public String admin(@AuthenticationPrincipal Jwt jwt) {
        return "Acesso somente para ADMIN. Sub: " + jwt.getSubject();
    }
}
