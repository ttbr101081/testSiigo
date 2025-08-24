package bdd.step;

import bdd.page.Loginpage;

public class loginstep {
    public Loginpage login(){return new Loginpage();}
    public void stepIniciarNavegador(String url) {
        login().iniciarNavegador(url);
    }
    public void  inuser(String user){login().inuser(user);}
    public void inpass(String password){login().inpass(password);}
    public void btnlogin(){login().btlogin();}
    public void esperalogin(){login().esperainput();}
}
