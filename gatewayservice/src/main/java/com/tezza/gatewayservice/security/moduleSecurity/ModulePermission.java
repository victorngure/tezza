package com.tezza.gatewayservice.security.moduleSecurity;

import java.lang.annotation.*;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@Documented
public @interface ModulePermission {
    String module();

    String action();

    String[] scopes() default { ApplicationScopes.OWN_SCOPE };
}
