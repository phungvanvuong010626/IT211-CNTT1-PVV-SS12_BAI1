package org.example.ss12_bai1.aspect;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* org.example.ss12_bai1.controller.BookController.*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        System.out.println("====== @Before Controller ======");
        System.out.println("Method được gọi: " + joinPoint.getSignature().getName());
        System.out.println("Tham số đầu vào: " + Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(
            pointcut = "execution(* org.example.ss12_bai1.service.BookService.*(..))",
            returning = "result"
    )
    public void logAfterReturningServiceMethod(JoinPoint joinPoint, Object result) {
        System.out.println("====== @AfterReturning Service ======");
        System.out.println("Method service: " + joinPoint.getSignature().getName());
        System.out.println("Kết quả trả về: " + result);
    }

    @Around("execution(* org.example.ss12_bai1.controller.BookController.*(..))")
    public Object logAroundControllerMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        System.out.println("====== @Around Controller ======");
        System.out.println("Method: " + joinPoint.getSignature().getName());
        System.out.println("Thời gian thực thi: " + duration + " ms");

        return result;
    }
}
