package com.tezza.gatewayservice.security.makerchecker;

import com.tezza.gatewayservice.shared.utils.SecurityUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;

@Aspect
@Service
@Order(2)
public class MakerCheckerAspect {
    private final Logger log = LoggerFactory.getLogger(getClass());
    private final MakerCheckerInterceptionService makerCheckerInterceptionService;

    public MakerCheckerAspect(MakerCheckerInterceptionService makerCheckerInterceptionService) {
        this.makerCheckerInterceptionService = makerCheckerInterceptionService;
    }

    @Around("execution(public * *(..)) && @annotation(makerChecker)")
    public Object intercept(ProceedingJoinPoint joinPoint, MakerChecker makerChecker) throws Throwable {
        log.debug("Request to apply maker checker interception for operation {}", makerChecker.operationKey());

        if (SecurityUtils.getCurrentUserLogin().isEmpty()) {
            log.debug("No authenticated user found, bypassing maker checker for {}", makerChecker.operationKey());
            return joinPoint.proceed();
        }

        return makerCheckerInterceptionService.interceptOrProceed(joinPoint, makerChecker);
    }
}
