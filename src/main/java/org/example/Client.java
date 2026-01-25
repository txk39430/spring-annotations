package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;
import org.w3c.dom.ls.LSOutput;


@ComponentScan
public class Client {
    public static void main(String[] args) {

    ApplicationContext context = new AnnotationConfigApplicationContext(CollegeConfig.class);
    College collegeobj = context.getBean("college", College.class);
        System.out.println(collegeobj);
        collegeobj.test();
    }
}
