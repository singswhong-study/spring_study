package com.example.spring_study;

import com.example.spring_study.config.ApplicationConfig;
import com.example.spring_study.domain.Customer;
import com.example.spring_study.repository.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import java.sql.ResultSet;
import java.util.List;
import java.util.Optional;

public class DataSource {

    private static final Logger logger = LoggerFactory.getLogger(DataSource.class);

    public static void main(String[] args) {

        //new 해서 사용할 수 있는 ctx 구현체.
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        logger.info("================== JDBC TEMPLATE ");
        //JdbcTemplate
        JdbcTemplate jdbcTemplate = ctx.getBean(JdbcTemplate.class);
        jdbcTemplate.query("select * from customer", (rs, rowNum) ->
            "id=" + rs.getLong("id") + ", name=" + rs.getString("name")
        ).forEach(System.out::println);
//        id=1, name=test
//        id=2, name=test

        logger.info("================== JPA ");
        //Spring data jpa
        CustomerRepository customerRepository = ctx.getBean(CustomerRepository.class);
        List<Customer> list = customerRepository.findAll();
        System.out.println(list.toString());
        //        [Customer(id=1, name=test), Customer(id=2, name=test)]

    }
}
