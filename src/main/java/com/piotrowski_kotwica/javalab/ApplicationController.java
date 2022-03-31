package com.piotrowski_kotwica.javalab;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ApplicationController {

    @GetMapping("/")
    public String get() {
        return "main";
    }

    Person person = new Person();

    @GetMapping("/zdolnoscForm")
    public String getPerson(Model model) {
        model.addAttribute("wiek", person.wiek);
        model.addAttribute("miesiecznyDochod", person.miesiecznyDochod);
        model.addAttribute("person", person);
        return "zdolnoscForm";
    }

    @PostMapping("/sendCalculateRequest")
    public String addPerson(@ModelAttribute Person person) {
        System.out.println("Podany wiek: " + person.wiek);
        System.out.println("Podany dochód: " + person.miesiecznyDochod);
        return "zdolnoscForm";
    }
}
