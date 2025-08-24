package bdd.step;

import bdd.page.Clientepage;

public class contactosstep {
    public Clientepage contactos(){return new Clientepage();}
    public void scrollc(){contactos().scrollConContacto();}
    public void clickclientes(){contactos().clickConContacto();}
    public void esperacontacto(){contactos().esperaConNombre();}
    public void inputnombre(String nombre){contactos().inputConNombre(nombre);}
    public void inputapellido(String apellido){contactos().inputConApellido(apellido);}
    public void inputmail(String mail){contactos().intutConCorreo(mail);}
    public void clickcrear(){contactos().clickAggContacto();}
}
