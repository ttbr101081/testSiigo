package bdd.step;

import bdd.page.Clientepage;
import bdd.page.Perfilpage;

public class validarstep {
    public Clientepage cleintes(){return new Clientepage();}
    public void scrollg(){cleintes().scrollGuardar();}
    public void clickguardar(){cleintes().clickGuaradr();}
    public Perfilpage perfil(){return new Perfilpage();}
    public void esperaperfil(){perfil().esperaTexto();}
    public String verificatexto() {
        String t;
        return t = perfil().verificarTexto();
    }
}
