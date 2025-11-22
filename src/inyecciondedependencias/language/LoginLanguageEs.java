/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inyecciondedependencias.language;

/**
 *
 * @author harttin.arce
 */
public class LoginLanguageEs implements LoginLanguage {

    @Override
    public String getTitle() {
        return "Login en Español";
    }

    @Override
    public String getUserTitle() {
        return "Usuario";
    }

    @Override
    public String getUserHint() {
        return "Ingrese Usuario";
    }

    @Override
    public String getPasswordTitle() {
         return "Contraseña";
    }

    @Override
    public String getPasswordHint() {
        return "Ingrese Contraseña";
    }

    @Override
    public String getButtonText() {
        return "Entrar";
    }
    
    
}
