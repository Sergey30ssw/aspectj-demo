package com.example.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class AroundAdviceAspect {
    @Around("execution(* com.example.service.CalculatorService.calculate(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();

        System.out.println("[Around] Method " + joinPoint.getSignature().getName() +
                " executed in " + (end - start) + "ms");
        return result;
    }
}