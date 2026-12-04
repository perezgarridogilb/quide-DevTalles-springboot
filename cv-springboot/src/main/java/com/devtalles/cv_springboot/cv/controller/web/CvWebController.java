package com.devtalles.cv_springboot.cv.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.devtalles.cv_springboot.cv.model.Person;

@Controller
@RequestMapping("/cv")
public class CvWebController {

    @GetMapping("/index")
    public String index(Model model) {
                Person person = new Person("Gabriel", "Chaldú", "Desarrollador Java");

        model.addAttribute("name", "Gabriel");
        model.addAttribute("persona", person);
        return "index";
    }

    @GetMapping("/pep")
    public String pep() {
        return "pep";
    }
}