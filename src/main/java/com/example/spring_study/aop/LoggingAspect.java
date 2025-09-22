package com.example.spring_study.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect // 이 클래스가 AOP 애스펙트임
@Component // 스프링 빈으로 등록하여 스프링이 관리하도록 합니다.
public class LoggingAspect {

    // @Around 어드바이스: 특정 포인트컷에 해당하는 메서드 실행 전후를 모두 감싸서 처리합니다.
    // execution: 포인트컷 표현식의 핵심. 메서드 실행 조인 포인트를 매칭합니다.
    // public *: 모든 접근 제어자를 가진 반환 타입.
    // com.example..service.*Service.*(..):
    //   com.example 패키지 및 그 하위 패키지(..)에 있는
    //   이름이 'Service'로 끝나는 모든 클래스(*Service)의
    //   모든 메서드(*)(모든 매개변수(..))에 적용됩니다.
    @Around("execution(public * com.example..service.*Service.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis(); // 메서드 실행 시작 시간 기록

        String methodName = joinPoint.getSignature().toShortString(); // 실행될 메서드의 이름
        System.out.println("[AOP] " + methodName + " 메서드 실행 시작...");

        Object result = null;
        try {
            // 실제 타겟 메서드를 실행합니다.
            result = joinPoint.proceed();
        } finally {
            long endTime = System.currentTimeMillis(); // 메서드 실행 종료 시간 기록
            long executionTime = endTime - startTime;

            System.out.println("[AOP] " + methodName + " 메서드 실행 완료! (" + executionTime + "ms)");
        }
        return result; // 타겟 메서드의 반환 값을 그대로 리턴.
    }


    //어노테이션이 붙은 메서드만 적용함.
    @Around("@annotation(com.example.spring_study.aop.LogExecutionTime2)")
    public Object logExecutionTime2(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis(); // 메서드 실행 시작 시간 기록

        String methodName = joinPoint.getSignature().toShortString(); // 실행될 메서드의 이름
        System.out.println("[AOP] " + methodName + " 메서드2 실행 시작...");

        Object result = null;
        try {
            // 실제 타겟 메서드를 실행합니다.
            result = joinPoint.proceed();
        } finally {
            long endTime = System.currentTimeMillis(); // 메서드 실행 종료 시간 기록
            long executionTime = endTime - startTime;

            System.out.println("[AOP] " + methodName + " 메서드2 실행 완료! (" + executionTime + "ms)");
        }
        return result; // 타겟 메서드의 반환 값을 그대로 리턴.
    }
}
