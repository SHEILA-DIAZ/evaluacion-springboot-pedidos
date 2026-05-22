package com.tecsup.pedidos.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect @Component
public class ErrorAspect {

    @AfterThrowing(pointcut = "execution(* com.tecsup.pedidos.service.*.*(..))", throwing = "ex")
    public void logError(JoinPoint jp, Exception ex) {
        System.err.println("ERROR en " + jp.getSignature().getName() + ": " + ex.getMessage());
    }
}