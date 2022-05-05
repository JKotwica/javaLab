package com.piotrowski_kotwica.javalab;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.Objects;

import static com.piotrowski_kotwica.javalab.JavaLabApplication.*;

@Controller
public class ClientController {

    static Person loggedClient;
    static ArrayList<OperationsHistory> loggedClientHistory = new ArrayList<>();
    static ArrayList<CreditsHistory> loggedClientRaty = new ArrayList<>();

    private boolean authenticateClient(LoginData loginData) {
        for(Person client : clients) {
            if(Objects.equals(loginData.getLogin(), client.getLogin())) {
                loggedClient = client;
            }
        }

        if(loggedClient == null) {
            loginData.errorInfo = "Błędne dane logowania.";
            return false;
        }
        if(!Objects.equals(loginData.getPassword(), loggedClient.getPassword())) {
            loginData.errorInfo = "Błędne dane logowania.";
            loggedClient = null;
            return false;
        } else {
            return true;
        }
    }

    @GetMapping("/clientLoginScreen")
    public String goClientLoginPanel(Model model) {

        if(loggedClient != null) {
            model.addAttribute("loggedClient", loggedClient);
            return "client/clientZone";
        }

        LoginData loginData = new LoginData();
        model.addAttribute("loginData", loginData);
        return "client/clientLoginScreen";
    }

    @RequestMapping("/clientZone")
    public ModelAndView clientZone(@ModelAttribute("loginData") LoginData loginData, Model model) {

        if(loggedClient == null) {
            if(authenticateClient(loginData)) {
                loginData.setOk(true);
                model.addAttribute("loggedClient", loggedClient);
                return new ModelAndView("client/clientZone", "loggedClient", loggedClient);
            }

            loginData.setOk(false);
            loginData.errorInfo = "Błędne dane logowania";

            return new ModelAndView("client/clientLoginScreen");
        }

        return new ModelAndView("client/clientZone", "loggedClient", loggedClient);
    }

    @RequestMapping("/sendMoney")
    public ModelAndView chargeAccount(Model model) {

        if(loggedClient == null) {
            goClientLoginPanel(model);
            return new ModelAndView("client/clientLoginScreen");
        }

        Transaction transaction = new Transaction();
        transaction.setWaluta(loggedClient.getWaluta());

        model.addAttribute("transactionObject", transaction);

        return new ModelAndView("client/sendMoney", "transactionObject", transaction);
    }

    // tu ewidentnie potrzebny refactor
    @RequestMapping("/sendMoneyRequest")
    public ModelAndView requestChargeAccount(@ModelAttribute("transactionObject") Transaction transaction, Model model) {

        if(loggedClient == null) {
            goClientLoginPanel(model);
            return new ModelAndView("client/clientLoginScreen");
        }

        transaction.setWaluta(loggedClient.getWaluta());

        if(transaction.validateKwota()) {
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
                    } else {
                        loggedClient.setStanKonta(loggedClient.getStanKonta() - transaction.getKwota());
                        Double kwotaDodana = walutaConverter.convertWalutaToAnother(loggedClient.getWaluta(), transaction.getKwota(), client.getWaluta());
                        client.setStanKonta(client.getStanKonta() + kwotaDodana);
                        transaction.errorText = null;
                        transaction.isSucceed = true;
                        loggedClient.setPersonOperationIterator(loggedClient.getPersonOperationIterator() + 1);
                        client.setPersonOperationIterator(client.getPersonOperationIterator() + 1);
                        operationsHistory.add(new OperationsHistory(loggedClient.getLogin(), 1, loggedClient.getPersonOperationIterator(), loggedClient.getStanKonta() + transaction.getKwota(), transaction.getKwota(), loggedClient.getStanKonta(), client.getNrKonta(), loggedClient.getWalutaName(), transaction.getTytulPrzelewu()));
                        operationsHistory.add(new OperationsHistory(client.getLogin(), 2, client.getPersonOperationIterator(), client.getStanKonta() - kwotaDodana, kwotaDodana, client.getStanKonta(), loggedClient.getNrKonta(), client.getWalutaName(), transaction.getTytulPrzelewu()));
                        serializeClientsFile();
                        serializeOperationsHistoryFile();
                    }
                    break;
                } else {
                    transaction.errorText = "Nie znaleziono konta o podanym numerze";
                }
            }
        }

        return new ModelAndView("client/sendMoney", "transactionObject", transaction);
    }

    @RequestMapping("/changePassword")
    public String resetUserPassword(Model model) {

        if(loggedClient == null) {
            return goClientLoginPanel(model);
        }

        ChangePassword changePasswordObject = new ChangePassword();

        model.addAttribute("changePasswordObject", changePasswordObject);

        return "client/changePassword";
    }

    @RequestMapping("/sendChangePasswordRequest")
    public ModelAndView sendResetUserPasswordRequest(@ModelAttribute("changePasswordObject") ChangePassword changePasswordObject, Model model) {

        if(loggedClient == null) {
            goClientLoginPanel(model);
            return new ModelAndView("client/clientLoginScreen");
        }

        if(changePasswordObject.validateRequest(loggedClient.getLogin(), loggedClient.getPassword())) {
            loggedClient.setPassword(changePasswordObject.newPassword);
            loggedClient.setPersonOperationIterator(loggedClient.getPersonOperationIterator() + 1);
            operationsHistory.add(new OperationsHistory(loggedClient.getLogin(), 3, loggedClient.getPersonOperationIterator()));
            serializeClientsFile();
            serializeOperationsHistoryFile();
        }

        return new ModelAndView("client/changePassword", "loggedClient", loggedClient);
    }

    @RequestMapping("/accountHistory")
    public String showUserHistory(Model model) {

        if(loggedClient == null) {
            return goClientLoginPanel(model);
        }

        loggedClientHistory.clear();

        for (OperationsHistory operation : operationsHistory) {
            if (Objects.equals(loggedClient.getLogin(), operation.getAccountLogin())) {
                loggedClientHistory.add(operation);
            }
        }

        model.addAttribute("accountHistory", loggedClientHistory);

        return "client/accountHistory";
    }

    @RequestMapping("/showData")
    public String showClientData(Model model) {

        if(loggedClient == null) {
            return goClientLoginPanel(model);
        }

        model.addAttribute("loggedClient", loggedClient);

        return "client/showData";
    }

    @RequestMapping("/ratyDoSplaty")
    public String showRatyDoSplaty(Model model) {

        if(loggedClient == null) {
            return goClientLoginPanel(model);
        }

        loggedClientRaty.clear();

        for (CreditsHistory rataKredytu : creditsHistory) {
            if (Objects.equals(loggedClient.getLogin(), rataKredytu.getAccountLogin())) {
                loggedClientRaty.add(rataKredytu);
            }
        }

        model.addAttribute("clientRaty", loggedClientRaty);

        return "client/ratyDoSplaty";
    }

    @RequestMapping("/splataRaty")
    public String splacRate(@RequestParam("creditId") int creditId, @RequestParam("rataId") int rataId, Model model) {

        if(loggedClient == null) {
            return goClientLoginPanel(model);
        }

        if(!loggedClientRaty.isEmpty()) {
            for (CreditsHistory rataKredytu : loggedClientRaty) {
                if (rataKredytu.getCreditNumber() == creditId && rataKredytu.getRataNumber() == rataId) {
                    Double kwota = walutaConverter.convertWalutaToAnother(0, rataKredytu.getWartoscRaty(), loggedClient.getWaluta());

                    if(kwota <= loggedClient.getStanKonta()) {
                        loggedClient.setPersonOperationIterator(loggedClient.getPersonOperationIterator() + 1);
                        loggedClient.setPozostaloDoSplaty(loggedClient.getPozostaloDoSplaty() - rataKredytu.getWartoscRaty());
                        loggedClient.setStanKonta(loggedClient.getStanKonta() - kwota);
                        operationsHistory.add(new OperationsHistory(loggedClient.getLogin(), 7, loggedClient.getPersonOperationIterator(), loggedClient.getStanKonta() + kwota, kwota, loggedClient.getStanKonta(), rataKredytu.getCreditNumber(), rataKredytu.getRataNumber(), loggedClient.getWalutaName()));

                        creditsHistory.remove(rataKredytu);
                        loggedClientRaty.remove(rataKredytu);

                        serializeCreditsFile();
                        serializeClientsFile();
                        serializeOperationsHistoryFile();

                        break;
                    }
                }
            }

            model.addAttribute("clientRaty", loggedClientRaty);
        }

        return "client/ratyDoSplaty";
    }

    @RequestMapping("/logout")
    public String logoutClient() {

        loggedClient = null;

        return "main";
    }
}
