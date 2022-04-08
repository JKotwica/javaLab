package com.piotrowski_kotwica.javalab;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import static com.piotrowski_kotwica.javalab.JavaLabApplication.clients;

@Controller
public class StaffController {

    @RequestMapping("/addNewAccount")
    public String addNewClient(Model model) {
        Person newClient = new Person();
        model.addAttribute("newClient", newClient);
        return "addNewAccount";
    }

    @RequestMapping("/clientsList")
    public String clientsList(Model model) {
        model.addAttribute("clients", clients);
        return "clientsList";
    }

    @RequestMapping("/sendAddRequest")
    public String newClientValidate(@ModelAttribute("newClient") Person newClient) {
        if(newClient.validatePerson()) {
            clients.add(newClient);
            newClient.generatePass();
            newClient.setOk(true);
        }

        return "addNewAccount";
    }
}
