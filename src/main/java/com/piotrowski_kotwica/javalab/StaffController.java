package com.piotrowski_kotwica.javalab;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.io.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;

import static com.piotrowski_kotwica.javalab.JavaLabApplication.*;

@Controller
public class StaffController implements Serializable {

    boolean staffLogged = false;
    Person temp = null;
    ArrayList<OperationsHistory> personHistory = new ArrayList<>();

    @GetMapping("/staffLoginScreen")
    public String goStaffLoginPanel(Model model) {

        if(staffLogged) {
            return "staff/staffOnly";
        }

        LoginData loginData = new LoginData();
        model.addAttribute("loginData", loginData);
        return "staff/staffLoginScreen";
    }

    @RequestMapping("/staffOnly")
    public ModelAndView staffZone(@ModelAttribute("loginData") LoginData loginData) {

        if(!staffLogged) {
            if(Objects.equals(loginData.getLogin(), "admin") && Objects.equals(loginData.getPassword(), "password")) {
                loginData.setOk(true);
                staffLogged = true;
                return new ModelAndView("staff/staffOnly");
            }

            loginData.setOk(false);
            loginData.errorInfo = "Błędne dane logowania";

            return new ModelAndView("staff/staffLoginScreen");
        }

        return new ModelAndView("staff/staffOnly");
    }

    @RequestMapping("/addNewAccount")
    public String addNewClient(Model model) {

        if(!staffLogged) {
            return goStaffLoginPanel(model);
        }

        Person newClient = new Person();
        model.addAttribute("newClient", newClient);
        return "staff/addNewAccount";
    }

    @RequestMapping("/clientsList")
    public String clientsList(Model model) {

        if(!staffLogged) {
            return goStaffLoginPanel(model);
        }

        model.addAttribute("clients", clients);
        return "staff/clientsList";
    }

    @RequestMapping("/chargeAccount")
    public String chargeAccount(Model model) {

        if(!staffLogged) {
            return goStaffLoginPanel(model);
        }

        Transaction transaction = new Transaction();
        model.addAttribute("transactionObject", transaction);

        return "staff/chargeAccount";
    }

    @RequestMapping("/sendChargeRequest")
    public ModelAndView requestChargeAccount(@ModelAttribute("transactionObject") Transaction transaction, Model model) {

        if(!staffLogged) {
            goStaffLoginPanel(model);
            return new ModelAndView ("staff/staffLoginScreen");
        }

        if(transaction.validateKwota()) {
            for(Person client : clients) {
                if(Objects.equals(transaction.getNrKonta(), client.getNrKonta())) {
                    double kwota = walutaConverter.convertWalutaToAnother(transaction.getWaluta(), transaction.getKwota(), client.getWaluta());
                    client.setStanKonta(client.getStanKonta() + kwota);
                    transaction.isSucceed = true;
                    client.setPersonOperationIterator(client.getPersonOperationIterator() + 1);
                    operationsHistory.add(new OperationsHistory(client.getLogin(), 0, client.getPersonOperationIterator(), client.getStanKonta() - kwota, kwota, client.getStanKonta(), client.getWalutaName()));
                    serializeClientsFile();
                    serializeOperationsHistoryFile();
                    break;
                } else {
                    transaction.errorText = "Nie znaleziono konta o podanym numerze";
                }
            }
        }

        return new ModelAndView("staff/chargeAccount", "transactionObject", transaction);
    }

    @RequestMapping("/sendAddRequest")
    public String newClientValidate(@ModelAttribute("newClient") Person newClient, Model model) {

        if(!staffLogged) {
            return goStaffLoginPanel(model);
        }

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

        if(!staffLogged) {
            return goStaffLoginPanel(model);
        }

        personHistory.clear();

        for (OperationsHistory operation : operationsHistory) {
            if (Objects.equals(id, operation.getAccountLogin())) {
                personHistory.add(operation);
            }
        }

        model.addAttribute("personHistory", personHistory);

        return "staff/clientHistory";
    }

    public void addPersonData(GrantCredit grantCreditObject) {
        long dateDifference = System.currentTimeMillis() - temp.getDataUrodzenia().getTime();
        Calendar tempCal = Calendar.getInstance();
        tempCal.setTimeInMillis(dateDifference);
        int years = tempCal.get(Calendar.YEAR) - 1970;

        grantCreditObject.setWiek(years);
        grantCreditObject.setRatyInne(temp.getPozostaloDoSplaty());
        grantCreditObject.setWalutaKlienta(temp.getWaluta());

        grantCreditObject.calculate();
    }

    public void authorizeCredit(GrantCredit grantCreditObject) {
        // zapisz kredyt, wydaj pieniądze
        Double kwota = walutaConverter.convertWalutaToAnother(0, grantCreditObject.getWnioskowanaKwota(), temp.getWaluta());

        temp.setPozostaloDoSplaty(temp.getPozostaloDoSplaty() + grantCreditObject.getWnioskowanaKwota());
        temp.setStanKonta(temp.getStanKonta() + kwota);
        temp.setPersonCreditsIterator(temp.getPersonCreditsIterator() + 1);
        temp.setPersonOperationIterator(temp.getPersonOperationIterator() + 1);
        operationsHistory.add(new OperationsHistory(temp.getLogin(), 6, temp.getPersonOperationIterator(), temp.getStanKonta() - kwota, kwota, temp.getStanKonta(), temp.getPersonCreditsIterator(), temp.getWalutaName()));

        // zapisywanie rat
        Date dataSplaty = new Date();
        Calendar tempCalendar = Calendar.getInstance();
        tempCalendar.setTime(dataSplaty);

        for(int i = 0; i < grantCreditObject.getIloscRat(); i++) {
            creditsHistory.add(new CreditsHistory(temp.getLogin(), temp.getPersonCreditsIterator(), i + 1, grantCreditObject.getWysokoscRaty(), dataSplaty));

            tempCalendar.add(Calendar.MONTH, 1);
            dataSplaty = tempCalendar.getTime();
        }

        serializeCreditsFile();
        serializeClientsFile();
        serializeOperationsHistoryFile();
    }

    @RequestMapping("/grantCredit")
    public ModelAndView grantCredit(@RequestParam("id") String id, Model model) {

        if(!staffLogged) {
            goStaffLoginPanel(model);
            return new ModelAndView ("staff/staffLoginScreen");
        }

        for (Person client : clients) {
            if (Objects.equals(id, client.getLogin())) {
                temp = client;
                break;
            }
        }

        GrantCredit grantCreditObject = new GrantCredit();
        addPersonData(grantCreditObject);

        return new ModelAndView ("staff/grantCredit", "grantCreditObject", grantCreditObject);
    }

    @RequestMapping("/kursyWalut")
    public ModelAndView kursyWalut(Model model) {

        if(!staffLogged) {
            goStaffLoginPanel(model);
            return new ModelAndView ("staff/staffLoginScreen");
        }

        return new ModelAndView ("staff/kursyWalut", "walutaConverter", walutaConverter);
    }

    @RequestMapping("/sendZmienKursyRequest")
    public ModelAndView sendZmienKursyRequest(@ModelAttribute WalutaConverter walutaConverterObject, Model model) {

        if(!staffLogged) {
            goStaffLoginPanel(model);
            return new ModelAndView ("staff/staffLoginScreen");
        }

        walutaConverter = walutaConverterObject;
        serializeCoursesFile();

        return new ModelAndView ("staff/kursyWalut", "walutaConverter", walutaConverter);
    }

    @RequestMapping(value = "/sendGrantCreditRequest", params = "grantCredit")
    public ModelAndView sendGrantCreditRequest(@ModelAttribute GrantCredit grantCreditObject, Model model) {

        if(!staffLogged) {
            goStaffLoginPanel(model);
            return new ModelAndView ("staff/staffLoginScreen");
        }

        addPersonData(grantCreditObject);
        grantCreditObject.calculate();

        if(grantCreditObject.isErr()) {
            return new ModelAndView("staff/grantCredit", "grantCreditObject", grantCreditObject);
        }

        authorizeCredit(grantCreditObject);
        return new ModelAndView("staff/confirmateCredit");
    }

    @RequestMapping(value = "/sendGrantCreditRequest", params = "calculateRisk")
    public ModelAndView analizeRisksResult(@ModelAttribute GrantCredit grantCreditObject, Model model) {

        if(!staffLogged) {
            goStaffLoginPanel(model);
            return new ModelAndView ("staff/staffLoginScreen");
        }

        addPersonData(grantCreditObject);
        grantCreditObject.calculate();

        return new ModelAndView("staff/grantCredit", "grantCreditObject", grantCreditObject);
    }

    @RequestMapping(value = "/confirmateCredit")
    public String showConfirmationScreen() {

        return "staff/confirmateCredit";
    }

    @RequestMapping("/resetUserPassword")
    public String resetUserPassword(@RequestParam("id") String id, Model model) {

        if(!staffLogged) {
            return goStaffLoginPanel(model);
        }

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
    public ModelAndView sendResetUserPasswordRequest(Model model) {

        if(!staffLogged) {
            goStaffLoginPanel(model);
            return new ModelAndView ("staff/staffLoginScreen");
        }

        temp.generatePass();

        temp.setPersonOperationIterator(temp.getPersonOperationIterator() + 1);
        operationsHistory.add(new OperationsHistory(temp.getLogin(), 4, temp.getPersonOperationIterator()));
        serializeClientsFile();
        serializeOperationsHistoryFile();

        return new ModelAndView("staff/resetUserPassword", "client", temp);
    }

    @RequestMapping("/deleteUserAccount")
    public String deleteUserAccount(@RequestParam("id") String id, Model model) {

        if(!staffLogged) {
            return goStaffLoginPanel(model);
        }

        for (Person client : clients) {
            if (Objects.equals(id, client.getLogin())) {
                temp = client;
                model.addAttribute("client", temp);
                break;
            }
        }

        return "staff/deleteUserAccount";
    }

    @RequestMapping("/sendDeleteUserAccountRequest")
    public ModelAndView sendDeleteUserAccountRequest(Model model) {

        if(!staffLogged) {
            goStaffLoginPanel(model);
            return new ModelAndView ("staff/staffLoginScreen");
        }

        if(temp.getStanKonta() > 0 || temp.getPozostaloDoSplaty() > 0) {
            return new ModelAndView("staff/deleteUserAccount", "client", temp);
        }

        operationsHistory.removeIf(operation -> Objects.equals(temp.getLogin(), operation.getAccountLogin()));
        creditsHistory.removeIf(credit -> Objects.equals(temp.getLogin(), credit.getAccountLogin()));
        clients.remove(temp);

        serializeClientsFile();
        serializeOperationsHistoryFile();
        serializeCreditsFile();

        return new ModelAndView("staff/deleteUserAccountSucced");
    }

    @RequestMapping("/logoutStaff")
    public String logoutStaff() {
        staffLogged = false;
        temp = null;

        return "main";
    }
}
