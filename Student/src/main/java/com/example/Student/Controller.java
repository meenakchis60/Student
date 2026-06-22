package com.example.Student;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
@RestController
public class Controller {
    @GetMapping("/student-course")
    public String getStudent(){
        RestTemplate restTemplate = new RestTemplate();
        String st = restTemplate.getForObject("http://localhost:8081/student", String.class);
        String course = restTemplate.getForObject("http://localhost:8082/course", String.class);
        return st+" enrolled "+course;
    }
}
