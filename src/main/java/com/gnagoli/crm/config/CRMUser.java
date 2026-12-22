package com.gnagoli.crm.config;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import java.lang.annotation.*;

@Target({ ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
@AuthenticationPrincipal(expression = "#this instanceof T(org.springframework.security.oauth2.core.oidc.user.OidcUser) ? attributes['email'] : username")
public @interface CRMUser {
}
