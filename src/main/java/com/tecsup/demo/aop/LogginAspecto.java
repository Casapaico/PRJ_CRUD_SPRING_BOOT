package com.tecsup.demo.aop;

import com.tecsup.demo.domain.persistence.AuditoriaDao;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
public class LogginAspecto {

    private Long tx;

    @Autowired
    private AuditoriaDao auditoriaDao;

    @Around("execution(* com.tecsup.demo.services.*ServiceImpl.*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        Object result = null;
        Long currTime = System.currentTimeMillis();
        tx = System.currentTimeMillis();

        Logger logger = LoggerFactory.getLogger(joinPoint.getTarget().getClass());
        String metodo = "tx[" + tx + "]" + " - " + joinPoint.getSignature().getName();

        if (joinPoint.getArgs().length > 0) {
            logger.info(metodo + "()" + " INPUT: " + Arrays.toString(joinPoint.getArgs()));
        }

        try {
            result = joinPoint.proceed();
            logger.info(metodo + " - Éxito");
        } catch (Throwable e) {
            logger.error(metodo + " - Error: " + e.getMessage());
            throw e;
        } finally {
            long tiempoTranscurrido = System.currentTimeMillis() - currTime;
            logger.info(metodo + " - Tiempo transcurrido: " + tiempoTranscurrido + " ms.");
        }

        return result;
    }
}