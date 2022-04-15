package com.piotrowski_kotwica.javalab;

import org.springframework.boot.Banner;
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

    ZdolnoscCalculator zdolnoscCalculator = new ZdolnoscCalculator();

    @GetMapping("/calculateZdolnosc")
    public String calculationZdolnoscForm(Model model) {
        model.addAttribute("zdolnoscCalculator", zdolnoscCalculator);
        return "calculateZdolnosc";
    }

    @PostMapping("/sendCalculateRequest")
    public String calculationZdolnoscResult(@ModelAttribute ZdolnoscCalculator zdolnoscCalculator) {
        zdolnoscCalculator.calculate();
        return "calculateZdolnosc";
    }

    @GetMapping("/staffOnly")
    public String goStaffPanel(Model model) {
        return "staff/staffOnly";
    }

    @GetMapping("/clientLoginScreen")
    public String goClientLoginPanel(Model model) {
        LoginData loginData = new LoginData();
        model.addAttribute("loginData", loginData);
        return "client/clientLoginScreen";
    }
}
