package com.piotrowski_kotwica.javalab;

import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.io.*;
import java.util.Objects;

import static com.piotrowski_kotwica.javalab.JavaLabApplication.*;

@Controller
public class StaffController implements Serializable {

    Person temp = null;

    @RequestMapping("/addNewAccount")
    public String addNewClient(Model model) {
        Person newClient = new Person();
        model.addAttribute("newClient", newClient);
        return "staff/addNewAccount";
    }

    @RequestMapping("/clientsList")
    public String clientsList(Model model) {
        model.addAttribute("clients", clients);
        return "staff/clientsList";
    }

    @RequestMapping("/chargeAccount")
    public String chargeAccount(Model model) {
        Transaction transaction = new Transaction();

        model.addAttribute("transactionObject", transaction);

        return "staff/chargeAccount";
    }

    @RequestMapping("/sendChargeRequest")
    public ModelAndView requestChargeAccount(@ModelAttribute("transactionObject") Transaction transaction) {

        if(transaction.validadateKwota()) {
            for(Person client : clients) {
                if(Objects.equals(transaction.getNrKonta(), client.getNrKonta())) {
                    double kwota = transaction.getKwota() * walutaConverter.convertWalutaToAnother(transaction.getWaluta(), transaction.getKwota(), client.getWaluta());
                    client.setStanKonta(client.getStanKonta() + kwota);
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

        return new ModelAndView("staff/chargeAccount", "transactionObject", transaction);
    }

    @RequestMapping("/sendAddRequest")
    public String newClientValidate(@ModelAttribute("newClient") Person newClient) {
        if(newClient.validatePerson()) {
            clients.add(newClient);
            newClient.generateLogin();
            newClient.generateAccountNumber();
            newClient.generatePass();
            newClient.setOk(true);

            serializeClientsFile();
        }

        return "staff/addNewAccount";
    }

    @RequestMapping("/resetUserPassword")
    public String resetUserPassword(@RequestParam("id") String id, Model model) {

        for (Person client : clients) {
            if (Objects.equals(id, client.getLogin())) {
                temp = client;
                model.addAttribute("client", temp);
                break;
            }
        }

        return "staff/resetUserPassword";
    }

    @RequestMapping("/sendResetUserPasswordRequest")
    public ModelAndView sendResetUserPasswordRequest() {

        temp.generatePass();
        serializeClientsFile();

        return new ModelAndView("staff/resetUserPassword", "client", temp);
    }
}
