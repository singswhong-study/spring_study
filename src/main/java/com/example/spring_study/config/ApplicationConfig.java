package com.example.spring_study.config;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

// @Configuration: 이 클래스가 스프링 설정 클래스임
@Configuration
// @ComponentScan: 지정된 패키지(및 하위 패키지)에서 @Component, @Service, @Repository, @Controller 등의
// 스프링 컴포넌트들을 스캔하여 빈으로 등록
@ComponentScan(basePackages = {"com.example.spring_study"})
@EnableAspectJAutoProxy // 스프링 AOP 프록시를 활성화
public class ApplicationConfig {
    // 여기에 추가적인 빈 설정
}