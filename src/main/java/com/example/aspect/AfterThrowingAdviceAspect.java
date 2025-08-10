package com.example.aspect;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class AfterThrowingAdviceAspect {
    @AfterThrowing(
            pointcut = "execution(* com.example.service.CalculatorService.divide(..))",
            throwing = "ex"
    )
    public void afterThrowingDivide(ArithmeticException ex) {
        System.out.println("[AfterThrowing] Exception caught: " + ex.getMessage());
    }
}