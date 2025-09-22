package com.example.spring_study.service2;


import com.example.spring_study.aop.LogExecutionTime2;
import org.springframework.stereotype.Service;

@Service
public class AnnotationAopService {

    @LogExecutionTime2
    public void aopTest(){
        System.out.println("여긴 있으니까 떠야한다. AOP 적용됐나요");
    }
    
    public void nonAopTest(){
        System.out.println("여긴 없으니까 안떠야 한다");
    }

}
