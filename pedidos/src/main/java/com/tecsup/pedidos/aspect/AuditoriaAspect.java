package com.tecsup.pedidos.aspect;

import com.tecsup.pedidos.model.AuditoriaLog;
import com.tecsup.pedidos.repository.AuditoriaLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import java.sql.Timestamp;
import java.time.Instant;

@Aspect @Component @RequiredArgsConstructor
public class AuditoriaAspect {
    private final AuditoriaLogRepository repo;

    @AfterReturning("execution(* com.tecsup.pedidos.service.*.*(..))")
    public void registrar(JoinPoint jp) {
        String usuario = "anonymous";
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) usuario = auth.getName();

        AuditoriaLog log = new AuditoriaLog();
        log.setAccion("EJECUCION");
        log.setMetodo(jp.getSignature().getName());
        log.setFecha(Timestamp.from(Instant.now()));
        log.setUsuario(usuario);
        repo.save(log);
    }
}