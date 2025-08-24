package bdd.step;

import bdd.page.HomePage;

public class Homestep {
    public HomePage home(){return new HomePage();}
    public void esperacliente(){home().esperCliente();}
    public void clickcliente(){home().btnCliente();}

}
