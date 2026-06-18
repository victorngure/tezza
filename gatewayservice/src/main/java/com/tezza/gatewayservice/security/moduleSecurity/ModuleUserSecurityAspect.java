package com.tezza.gatewayservice.security.moduleSecurity;

import com.tezza.gatewayservice.shared.exceptions.ForbiddenRequestException;
import com.tezza.gatewayservice.shared.utils.SecurityUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.StringFilter;

import java.lang.reflect.Method;

@Aspect
@Service
@Order(1)
public class ModuleUserSecurityAspect {
    private final Logger log = LoggerFactory.getLogger(getClass());
    private final UserModuleAccessService userModuleAccessService;

    public ModuleUserSecurityAspect(UserModuleAccessService userModuleAccessService) {
        this.userModuleAccessService = userModuleAccessService;
    }

    @Around("execution(public * *(..)) && @annotation(modulePermission)")
    public Object checkAccess(ProceedingJoinPoint joinPoint, ModulePermission modulePermission) throws Throwable {
        log.debug("Request to check whether user can execute method.");

        String token = SecurityUtils.getCurrentUserJWT()
                .orElseThrow(() -> new ForbiddenRequestException("Unauthorized"));

        boolean hasPermission = userModuleAccessService.hasPermission(
                modulePermission.module(),
                modulePermission.action(),
                token
        );

        if (!hasPermission) {
            throw new ForbiddenRequestException("Unauthorized");
        }

        String userScope = userModuleAccessService.getModuleScope(modulePermission.module(), token);
        String effectiveScope = userModuleAccessService.resolveEffectiveScope(userScope, modulePermission.scopes());

        if (ApplicationScopes.OWN_SCOPE.equals(effectiveScope)) {
            enforceOwnScope(joinPoint.getArgs());
        }

        return joinPoint.proceed();
    }

    private void enforceOwnScope(Object[] args) {
        String username = SecurityUtils.getCurrentUserLogin()
                .orElseThrow(() -> new ForbiddenRequestException("Unauthorized"));

        for (Object arg : args) {
            if (arg == null) continue;

            // Only touch Criteria-like objects (optional but safer)
            if (!arg.getClass().getSimpleName().endsWith("Criteria")) continue;

            boolean applied = applyCreatedByFilter(arg, username);
            if (applied) {
                log.debug("Applied OWN scope on {}: createdBy == {}", arg.getClass().getSimpleName(), username);
                return;
            }
        }
    }

    private boolean applyCreatedByFilter(Object criteriaObj, String username) {
        try {
            Method getter = criteriaObj.getClass().getMethod("getCreatedBy");
            Object current = getter.invoke(criteriaObj);

            StringFilter filter;
            if (current == null) {
                filter = new StringFilter();
                Method setter = criteriaObj.getClass().getMethod("setCreatedBy", StringFilter.class);
                setter.invoke(criteriaObj, filter);
            } else if (current instanceof StringFilter sf) {
                filter = sf;
            } else {
                return false;
            }

            filter.setEquals(username);
            return true;

        } catch (NoSuchMethodException e) {
            return false;
        } catch (Exception e) {
            throw new RuntimeException("Failed to apply OWN scope on " + criteriaObj.getClass().getName(), e);
        }
    }}
