package com.piotrowski_kotwica.javalab;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Objects;

import static com.piotrowski_kotwica.javalab.JavaLabApplication.clients;
import static com.piotrowski_kotwica.javalab.JavaLabApplication.serializeClientsFile;

@Controller
public class ClientController {

    Person loggedClient;

    private boolean authenticateClient(LoginData loginData) {
        for(Person client : clients) {
            if(Objects.equals(loginData.getLogin(), client.getLogin())) {
                loggedClient = client;
            }
        }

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
            model.addAttribute("loggedClient", loggedClient);
            return "client/clientZone";
        }

        return "client/clientLoginScreen";
    }

    @RequestMapping("/sendMoney")
    public String chargeAccount(Model model) {
        Transaction transaction = new Transaction();

        model.addAttribute("transactionObject", transaction);

        return "client/sendMoney";
    }

    @RequestMapping("/sendMoneyRequest")
    public String requestChargeAccount(@ModelAttribute("transactionObject") Transaction transaction) {

        if(transaction.validadateKwota()) {
            for(Person client : clients) {
                if(Objects.equals(transaction.getNrKonta(), client.getNrKonta())) {
                    if(Objects.equals(transaction.getNrKonta(), loggedClient.getNrKonta())) {
                        transaction.errorText = "Nie możesz wykonać przelewu na konto z którego go wykonujesz";
                        transaction.isSucceed = false;
                        break;
                    }
                    if(!transaction.checkAccountState(loggedClient.getStanKonta())) {
                        transaction.errorText = "Posiadasz za mało pieniędzy do wykonania tej transakcji";
                        transaction.isSucceed = false;
                        break;
                    } else {
                        loggedClient.setStanKonta(loggedClient.getStanKonta() - transaction.getKwota());
                        client.setStanKonta(client.getStanKonta() + transaction.getKwota());
                        transaction.errorText = null;
                        transaction.isSucceed = true;
                        serializeClientsFile();
                        break;
                    }
                } else {
                    transaction.errorText = "Nie znaleziono konta o podanym numerze";
                }
            }
        } else {
            transaction.errorText = "Podaj poprawną kwotę";
        }


        return "client/sendMoney";
    }

    @RequestMapping("/logout")
    public String logoutClient() {

        loggedClient = null;

        return "main";
    }
}
