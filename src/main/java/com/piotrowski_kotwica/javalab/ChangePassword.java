package com.piotrowski_kotwica.javalab;

public class ChangePassword {

    String login;
    String oldPassword;
    String newPassword;
    String repeatedNewPassword;

    boolean isOk = true;
    String errorText = "";

    public boolean isOk() {
        return isOk;
    }

    public void setOk(boolean ok) {
        isOk = ok;
    }

    public String getErrorText() {
        return errorText;
    }

    public void setErrorText(String errorText) {
        this.errorText = errorText;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getOldPassword() {
        return oldPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getRepeatedNewPassword() {
        return repeatedNewPassword;
    }

    public void setRepeatedNewPassword(String repeatedNewPassword) {
        this.repeatedNewPassword = repeatedNewPassword;
    }

    public boolean validateRequest(String clientLogin, String clientPassword) {
        if(!clientLogin.equals(login) || !clientPassword.equals(oldPassword)) {
            isOk = false;
            errorText = "Podano niepoprawne dane logowania";
            return false;
        }

        if(!newPassword.equals(repeatedNewPassword)) {
            isOk = false;
            errorText = "Podane hasła są różne";
            return false;
        }

        if(newPassword.length() < 8) {
            isOk = false;
            errorText = "Podane hasło jest za krótkie";
            return false;
        }

        return true;
    }
}
