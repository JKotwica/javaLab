package com.piotrowski_kotwica.javalab;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Objects;

import static com.piotrowski_kotwica.javalab.JavaLabApplication.clients;

@Controller
public class ClientController {

    Person loggedClient;

    private boolean authenticateClient(LoginData loginData) {
        for(Person client : clients) {
            if(Objects.equals(loginData.getLogin(), client.getLogin())) {
                loggedClient = client;
            }
        }

        System.out.println(loggedClient.getImie());

        // to tak tymczasowo - potem zmienić, bo ułatwiłoby zgadywanie hasła
        if(loggedClient == null) {
            loginData.errorInfo = "Błędny login.";
            return false;
        }

        if(!Objects.equals(loginData.getPassword(), loggedClient.getPassword())) {
            loginData.errorInfo = "Błędne hasło.";
            return false;
        } else {
            return true;
        }
    }

    @RequestMapping("/clientZone")
    public String clientZone(@ModelAttribute("loginData") LoginData loginData, Model model) {

        if(authenticateClient(loginData)) {
            loginData.setOk(true);
            System.out.println(loggedClient.getImie());
            model.addAttribute("loggedClient", loggedClient);
            return "clientZone";
        }

        return "clientLoginScreen";
    }
}
