package com.piotrowski_kotwica.javalab;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.*;
import java.util.Objects;

import static com.piotrowski_kotwica.javalab.JavaLabApplication.*;

@Controller
public class StaffController implements Serializable {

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

    @RequestMapping("/chargeAccount")
    public String chargeAccount(Model model) {
        Transaction transaction = new Transaction();

        model.addAttribute("transactionObject", transaction);

        return "chargeAccount";
    }

    @RequestMapping("/sendChargeRequest")
    public String requestChargeAccount(@ModelAttribute("transactionObject") Transaction transaction) {

        if(transaction.validadateKwota()) {
            for(Person client : clients) {
                if(Objects.equals(transaction.getNrKonta(), client.getNrKonta())) {
                    client.setStanKonta(client.getStanKonta() + transaction.getKwota());
                    transaction.isSucceed = true;
                    serializeClientsFile();
                    break;
                } else {
                    transaction.errorText = "Nie znaleziono konta o podanym numerze";
                }
            }
        } else {
            transaction.errorText = "Podaj poprawną kwotę";
        }


        return "chargeAccount";
    }

    @RequestMapping("/sendAddRequest")
    public String newClientValidate(@ModelAttribute("newClient") Person newClient) {
        if(newClient.validatePerson()) {
            clients.add(newClient);
            newClient.generatePass();
            newClient.setOk(true);

            serializeClientsFile();
        }

        return "addNewAccount";
    }
}
