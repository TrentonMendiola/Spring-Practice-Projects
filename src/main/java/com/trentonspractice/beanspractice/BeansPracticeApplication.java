package com.trentonspractice.beanspractice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BeansPracticeApplication {

    public static void main(String[] args) {
        ApplicationContext apc =  SpringApplication.run(BeansPracticeApplication.class);

        int i = 1;
        for(String s : apc.getBeanDefinitionNames()) {

            System.out.println("Bean # " + i);
            System.out.println(s);
            i = i+1;
        }
    }
}
