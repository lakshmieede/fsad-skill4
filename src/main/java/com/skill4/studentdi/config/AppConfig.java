package com.skill4.studentdi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.skill4.studentdi.model.Student;

@Configuration
public class AppConfig {

    @Bean
    public Student student() {

        Student s = new Student(102,"Ravi","ECE",3);

        s.setCourse("IT");
        s.setYear(4);

        return s;
    }
}