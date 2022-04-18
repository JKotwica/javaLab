package com.piotrowski_kotwica.javalab;

import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.io.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Objects;

import static com.piotrowski_kotwica.javalab.JavaLabApplication.*;

@Controller
public class StaffController implements Serializable {

    Person temp = null;
    ArrayList<OperationsHistory> personHistory = new ArrayList<>();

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
                    client.setPersonOperationIterator(client.getPersonOperationIterator() + 1);
                    operationsHistory.add(new OperationsHistory(client.getLogin(), 0, client.getPersonOperationIterator(), client.getStanKonta() - kwota, kwota, client.getStanKonta()));
                    serializeClientsFile();
                    serializeOperationsHistoryFile();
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

            newClient.setPersonOperationIterator(newClient.getPersonOperationIterator() + 1);
            operationsHistory.add(new OperationsHistory(newClient.getLogin(), 5, newClient.getPersonOperationIterator()));
            serializeClientsFile();
            serializeOperationsHistoryFile();
        }

        return "staff/addNewAccount";
    }

    @RequestMapping("/userHistory")
    public String showUserHistory(@RequestParam("id") String id, Model model) {

        personHistory.clear();

        for (OperationsHistory operation : operationsHistory) {
            if (Objects.equals(id, operation.getAccountLogin())) {
                personHistory.add(operation);
            }
        }

        model.addAttribute("personHistory", personHistory);

        return "staff/clientHistory";
    }

    @RequestMapping("/grantCredit")
    public String grantCredit(@RequestParam("id") String id, Model model) {

        for (Person client : clients) {
            if (Objects.equals(id, client.getLogin())) {
                temp = client;
                //model.addAttribute("client", temp);
                break;
            }
        }

        GrantCredit grantCredit = new GrantCredit();

        model.addAttribute("grantCreditObject", grantCredit);

        return "staff/grantCredit";
    }

    @RequestMapping(value = "/sendGrantCreditRequest", params = "grantCredit")
    public ModelAndView sendGrantCreditRequest(@ModelAttribute GrantCredit grantCreditObject) {

        long dateDifference = System.currentTimeMillis() - temp.getDataUrodzenia().getTime();
        Calendar tempCal = Calendar.getInstance();
        tempCal.setTimeInMillis(dateDifference);
        int years = tempCal.get(Calendar.YEAR) - 1970;
        grantCreditObject.setWiek(years);

        grantCreditObject.calculate();

        if(grantCreditObject.getPercentageRisk() > 75) {
            return new ModelAndView("staff/grantCredit", "grantCreditObject", grantCreditObject);
        }

        return new ModelAndView("staff/confirmateCredit");
    }

    @RequestMapping(value = "/sendGrantCreditRequest", params = "calculateRisk")
    public ModelAndView analizeRiskcResult(@ModelAttribute GrantCredit grantCreditObject) {

        // to inaczej rozwiązać, bo zduplikowany kod
        long dateDifference = System.currentTimeMillis() - temp.getDataUrodzenia().getTime();
        Calendar tempCal = Calendar.getInstance();
        tempCal.setTimeInMillis(dateDifference);
        int years = tempCal.get(Calendar.YEAR) - 1970;
        grantCreditObject.setWiek(years);

        grantCreditObject.calculate();

        return new ModelAndView("staff/grantCredit", "grantCreditObject", grantCreditObject);
    }

    @RequestMapping(value = "/confirmateCredit")
    public String confirmationCreditScreen(@ModelAttribute GrantCredit grantCreditObject) {

        return "staff/confirmateCredit";
        //return new ModelAndView("staff/confirmateCredit", "grantCreditObject", grantCreditObject);
    }

    @RequestMapping(value = "/authorizeCredit")
    public String authorizeCredit(@ModelAttribute GrantCredit grantCreditObject) {

        // zapisz kredyt, wydaj pieniądze

        return "staff/confirmateCredit";
        //return new ModelAndView("staff/confirmateCredit", "grantCreditObject", grantCreditObject);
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

        temp.setPersonOperationIterator(temp.getPersonOperationIterator() + 1);
        operationsHistory.add(new OperationsHistory(temp.getLogin(), 4, temp.getPersonOperationIterator()));
        serializeClientsFile();
        serializeOperationsHistoryFile();

        return new ModelAndView("staff/resetUserPassword", "client", temp);
    }
}
