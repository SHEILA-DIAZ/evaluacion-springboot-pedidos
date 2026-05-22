package com.tecsup.pedidos.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect @Component
public class LoggingAspect {

    @Before("execution(* com.tecsup.pedidos.service.*.*(..))")
    public void logInicio(JoinPoint jp) {
        System.out.println(">>> Iniciando: " + jp.getSignature().getName());
    }

    @AfterReturning("execution(* com.tecsup.pedidos.service.*.*(..))")
    public void logFin(JoinPoint jp) {
        System.out.println("<<< Finalizado: " + jp.getSignature().getName());
    }
}