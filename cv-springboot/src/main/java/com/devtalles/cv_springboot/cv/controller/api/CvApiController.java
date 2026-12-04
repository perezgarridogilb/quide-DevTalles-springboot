package com.devtalles.cv_springboot.cv.controller.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devtalles.cv_springboot.cv.model.Person;

@RestController 
@RequestMapping ("/api")
public class CvApiController {

    @GetMapping ("/cv")
    public Person getPerson() {
        return new Person("Gabriel", "Chaldú", "Desarrollador Java");
    }
}
