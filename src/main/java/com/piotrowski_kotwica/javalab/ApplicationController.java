package com.piotrowski_kotwica.javalab;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ApplicationController {

    @GetMapping("/")
    public String get() {
        return "main";
    }

    @GetMapping("/calculateZdolnosc")
    public ModelAndView calculationZdolnoscForm() {
        GrantCredit grantCreditObject = new GrantCredit();
        return new ModelAndView("calculateZdolnosc", "zdolnoscCalculator", grantCreditObject);
    }

    @PostMapping("/sendCalculateRequest")
    public ModelAndView calculationZdolnoscResult(@ModelAttribute GrantCredit zdolnoscCalculator) {
        zdolnoscCalculator.setPublicCalculation(true);
        zdolnoscCalculator.calculate();
        return new ModelAndView("calculateZdolnosc", "zdolnoscCalculator", zdolnoscCalculator);
    }
}
