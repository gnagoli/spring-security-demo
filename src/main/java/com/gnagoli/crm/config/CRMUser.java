package com.gnagoli.crm.config;

import org.springframework.security.core.annotation.AuthenticationPincipal;
import java.lang.annotation.*;

@Target({ ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
@AuthenticationPrincipal(expression = "#this instanceof T(org.springfamework.security.auth2.core.user.OidcUser) ? attributes['email'] : username")
public @interface CRMUser {
}
