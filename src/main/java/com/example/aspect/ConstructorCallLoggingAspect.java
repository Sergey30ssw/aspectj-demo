package com.example.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class ConstructorCallLoggingAspect {
    @Before("execution(com.example.model.Employee.new(..))")
    public void logConstructorCall(JoinPoint joinPoint) {
        System.out.println("Constructor called: " + joinPoint.getSignature() +
                " with args: " + java.util.Arrays.toString(joinPoint.getArgs()));
    }
}