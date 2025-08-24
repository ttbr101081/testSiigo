package bdd.step;

import bdd.page.Clientepage;

public class datosfacstep {
    public Clientepage factura(){return new Clientepage();}
    public void inputmail(String mail){factura().inputFacemail(mail);}
    public void inputindicativo(String in){factura().inputFacindicativo(in);}
    public void inputtel(String tel){factura().inputFactelefono(tel);}
    public void inputpostal(String postal){factura().inputFacCPostal(postal);}
    public void comboiva(){factura().clickFacComboIva();}
    public void esperaiva(){factura().esperaFacIva();}
    public void clickiva(){factura().clickFacIva();}
}
