package bdd.step;

import bdd.page.Clientepage;

public class datosbasicosstep {
    public Clientepage cliente(){return new Clientepage();}
    public void esperacliente(){cliente().esperaIdentificacion();}
    public void clickidentificacion(){cliente().clickIdentificacion();}
    public void inputidentificacion(String identificacion){cliente().inputClienteIdentificacion(identificacion);}
    public void iptunombre(String nombre){cliente().inputClienteNombre(nombre);}
    public void inputapellido(String apellido){cliente().inputClienteApellido(apellido);}
    public void inputdir(String dir){cliente().inputClientedir(dir);}
    public void inputciudad(String ciudad){cliente().inputClienteCiudad(ciudad);}
    public void esperaciudad(){cliente().esperaClienteciudad();}
    public void clikciudad(){cliente().clickClienteciudad();}
}
