package com.example.spring_study.aop;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)     // 런타임 시점까지 어노테이션 유지
@Target(ElementType.METHOD)             //메서드에만 사용가능
public @interface LogExecutionTime2 {
}
