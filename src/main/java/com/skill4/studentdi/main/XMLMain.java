package com.skill4.studentdi.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.skill4.studentdi.model.Student;

public class XMLMain {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("spring.xml");

        Student s = (Student) context.getBean("student");

        System.out.println(s);
    }
}