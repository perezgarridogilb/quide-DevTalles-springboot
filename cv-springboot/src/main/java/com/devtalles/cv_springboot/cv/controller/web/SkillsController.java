package com.devtalles.cv_springboot.cv.controller.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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

    @ModelAttribute(name = "skills")
public List<Skill> getSkills() {
    return skills;
}

//     @GetMapping
// public String showSkills(@RequestParam(defaultValue = "", required = false) String filter, Model model) {
//     List<Skill> skillsFilter = skills.stream()
//             .filter(skill -> skill.getName().toLowerCase().contains(filter.toLowerCase()))
//             .toList();

//     model.addAttribute("skills", skillsFilter);
//     model.addAttribute("filter", filter);
//     return "skills";
// }

@GetMapping("/filter/{name}/{level}")
public String showFilteredSkill(@PathVariable String name, @PathVariable String level, Model model) {

    List<Skill> skillsFilter = skills.stream()
            .filter(skill -> skill.getName().equalsIgnoreCase(name) 
                            && String.valueOf(skill.getLevelPercentage()).equals(level))
            .toList();
            

if (skillsFilter.isEmpty()) {
    // forward es ideal cuando queremos reutilizar la lógica y la vista sin perder el model porque es la misma petición
    // la URL del navegador no cambia
    // bueno para búsquedas
    // redirect model no sobrevive
    model.addAttribute("filterMessage", "No se encontraron resultados para: " + name);
        model.addAttribute("skills", skillsFilter);

    return "forward:/skills";
}
    model.addAttribute("skills", skillsFilter);
    model.addAttribute("filterMessage", "Filtro: " + name + " - " + level);
    return "skills";
}
/* 
model.addAttribute(...): vive solo en el Model de la petición actual. Funciona si renderizas una vista directa o haces forward:, pero se pierde si haces redirect: (a menos que vaya en query/path params).

redirectAttributes.addFlashAttribute(...): se guarda temporalmente en sesión para sobrevivir a un redirect:, pasa al Model de la siguiente petició
*/
// @GetMapping("/name/{name}")
// public String showFilteredSkill(@PathVariable String name, Model model) {

//     List<Skill> skillsFilter = skills.stream()
//             .filter(skill -> skill.getName().equalsIgnoreCase(name) )
//             .toList();
            
//     if (skillsFilter.isEmpty()) {
//     model.addAttribute("filterMessage", "No se encontraron resultados para: " + name);
//     return "forward:/skills";
// }
            
//     model.addAttribute("skills", skillsFilter);
//     model.addAttribute("filterMessage", "Filtro: " + name);
//     return "skills";
// }
// @GetMapping("/name/{name}")
// public String showFilteredSkill(@PathVariable String name, RedirectAttributes redirectAttributes) {

//     List<Skill> skillsFilter = skills.stream()
//             .filter(skill -> skill.getName().equalsIgnoreCase(name) )
//             .toList();
            
//     if (skillsFilter.isEmpty()) {
//     redirectAttributes.addFlashAttribute("filterMessage", "No se encontraron resultados para: " + name);
//     return "redirect:/skills?filter="+name;
// }
            
//     // redirectAttributes.addFlashAttribute("skills", skillsFilter);
//     redirectAttributes.addFlashAttribute("filterMessage", "Filtro: " + name);
//     return "redirect:/skills?filter="+name;
// }
@GetMapping("/name/{name}")
public String showFilteredSkill(@PathVariable String name, RedirectAttributes redirectAttributes) {

    boolean hasResults = skills.stream()
            .anyMatch( skill -> skill.getName().equalsIgnoreCase(name));

    if (!hasResults) {
        redirectAttributes.addFlashAttribute("filterMessage", "No results found for: " + name);
    } else {
        redirectAttributes.addFlashAttribute("filterMessage", "Filter: " + name);
    }

    return "redirect:/skills?filter=" + name;
}

    @GetMapping
public String showSkills() {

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

@GetMapping("/id/{index}")
public String showSkillDetail(@PathVariable int index, Model model) {
    if (index >= 0 && index < skills.size()) {
        Skill skill = skills.get(index);
        model.addAttribute("skill", skill);
        return "skill-detail";
    }
    return "redirect:/skills";
}

}
