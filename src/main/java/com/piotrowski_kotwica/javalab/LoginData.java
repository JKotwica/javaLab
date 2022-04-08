package com.piotrowski_kotwica.javalab;

public class LoginData {
    private String login;
    private String password;
    public String errorInfo;
    public boolean isOk = false;

    public boolean isOk() {
        return isOk;
    }

    public void setOk(boolean ok) {
        isOk = ok;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
