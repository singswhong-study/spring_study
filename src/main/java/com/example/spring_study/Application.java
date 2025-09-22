package com.example.spring_study;

import com.example.spring_study.config.ApplicationConfig;
import com.example.spring_study.service2.AnnotationAopService;
import com.example.spring_study.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {

    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        System.out.println("스프링 컨테이너 초기화");
        System.out.println("------------------------------------");

        // 개발자가 직접 new UserService()를 하지 않고, 스프링이 관리하는 객체를 가져옴
        UserService userService = context.getBean(UserService.class);

        //service 패키지에만 AOP가 걸려있으므로 이걸 실행하게 되면 AOP 로그가 생성됨.
        userService.findUserById(1L);

        AnnotationAopService aopService = context.getBean(AnnotationAopService.class);
        aopService.aopTest();       // 여긴AOP로그가 뜬다. 어노테이션으로 직접적용
        aopService.nonAopTest();    // 여긴 어노테이션이 없고, AOP 패키지 설정도 안되어있으므로.

        // 동일한 UserService 빈을 여러 번 요청해도 같은 인스턴스가 반환되는지 확인
        UserService anotherUserService = context.getBean(UserService.class);
        System.out.println("\nUserService 인스턴스 비교 (기본 스코프 Singleton):");
        System.out.println("userService == anotherUserService: " + (userService == anotherUserService));

        System.out.println("------------------------------------");
        System.out.println("애플리케이션 종료.");

        // 컨테이너 닫기 (실제 웹 애플리케이션에서는 WAS가 관리)
        ((AnnotationConfigApplicationContext) context).close();
    }
}
