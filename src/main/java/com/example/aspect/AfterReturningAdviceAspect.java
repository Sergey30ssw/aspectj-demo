package com.example.aspect;

import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class AfterReturningAdviceAspect {
    @AfterReturning(
            pointcut = "execution(String com.example.model.Employee.getName())",
            returning = "result"
    )
    public void afterReturningGetName(Object result) {
        System.out.println("[AfterReturning] getName() returned: " + result);
    }
}