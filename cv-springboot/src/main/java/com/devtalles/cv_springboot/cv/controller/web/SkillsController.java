package com.devtalles.cv_springboot.cv.controller.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.devtalles.cv_springboot.cv.model.Skill;

import org.springframework.ui.Model;

@Controller
@RequestMapping ("/skills")
public class SkillsController {
    private final List<Skill> skills = new ArrayList<>();

    // @GetMapping("/skills")
    // public String skills(Model model) {
    //     List<String> skills = List.of("Java", "Spring Boot", "Thymeleaf", "HTML", "CSS");

    //     List<String> list = new ArrayList<>();

    //     model.addAttribute("skills", skills);

    //     return "skills";
    // }

    @ModelAttribute(name = "skills2")
public List<Skill> getSkills() {
    return skills;
}

    @GetMapping
public String showSkills(@RequestParam(defaultValue = "", required = false) String filter, Model model) {
    List<Skill> skillsFilter = skills.stream()
            .filter(skill -> skill.getName().toLowerCase().contains(filter.toLowerCase()))
            .toList();

    model.addAttribute("skills", skillsFilter);
    model.addAttribute("filter", filter);
    return "skills";
}

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("skill", new Skill());
        return "add-skill";
    }

    @PostMapping("/add")
public String addSkill(@ModelAttribute Skill skill) {
    skills.add(skill);
    return "redirect:/skills";
}

}
