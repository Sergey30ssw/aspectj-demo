package com.example.aspect;

public aspect MyAspect {
    pointcut calculateMethod(): execution(* com.example.service.CalculatorService.calculate(..));

    before(): calculateMethod() {
        System.out.println("[AspectJ] Before calculate method (without annotations)");
    }

    after(): calculateMethod() {
        System.out.println("[AspectJ] After calculate method (without annotations)");
    }
}