/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inyecciondedependencias;

/**
 *
 * @author harttin.arce
 */
public class LoginController {
    
    private LoginModel loginModel;
    
    public LoginController() {
        loginModel = new LoginModel();
    }
    
    public boolean isValidUser(String user, String pass) throws UserInvalidException, PasswordInvalidException {
        if(user.length() < 4){
            throw new UserInvalidException("El usuario no puede tener menos de 4 caracteres");
        }
        if(pass.length() < 4){
            throw new PasswordInvalidException("La contraseña no puede tener menos de 4 caracteres");
        }
        return loginModel.isUserValid(user, pass);
    }
}
