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
public class LoginModel {
    // Acá el CRUD
    private BaseDeDatos baseDeDatos;
    
    public LoginModel() {
        // TODO: Agregar implementacion con Oracle, Frank
    }
    
    public LoginModel(BaseDeDatos baseDeDatos){
        this.baseDeDatos = baseDeDatos;
    }
    
    public boolean isUserValid(String user, String pass) {
        return user.equals("admin") && pass.equals("1234");
    }
}
