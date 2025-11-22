/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inyecciondedependencias.language;

public class LoginLanguageEn implements LoginLanguage {

    @Override
    public String getTitle() {
        return "Login in English";
    }

    @Override
    public String getUserTitle() {
        return "Username";
    }

    @Override
    public String getUserHint() {
        return "Enter Username";
    }

    @Override
    public String getPasswordTitle() {
         return "Password";
    }

    @Override
    public String getPasswordHint() {
        return "Enter Password";
    }

    @Override
    public String getButtonText() {
        return "Enter";
    }
}