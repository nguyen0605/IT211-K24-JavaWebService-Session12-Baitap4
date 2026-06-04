package com.example.bt4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.bt4.controller..*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        System.out.println("[@Before Controller] Method: " + joinPoint.getSignature().getName()
                + " | Args: " + Arrays.toString(joinPoint.getArgs()));
    }

    @AfterThrowing(pointcut = "execution(* com.example.bt4.service..*(..))", throwing = "ex")
    public void logAfterThrowingService(JoinPoint joinPoint, Throwable ex) {
        System.out.println("[@AfterThrowing Service] Method: " + joinPoint.getSignature().getName()
                + " | Exception: " + ex.getMessage());
    }

    @Around("execution(* com.example.bt4.controller..*(..))")
    public Object logAroundController(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long elapsed = System.currentTimeMillis() - start;
        System.out.println("[@Around Controller] Method: " + joinPoint.getSignature().getName()
                + " | Execution time: " + elapsed + " ms");
        return result;
    }
}
