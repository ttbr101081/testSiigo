package bdd.page;

import bdd.webdriver.DOM;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Perfilpage extends DOM {
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-view/div/div[1]/div[1]/h2")
    protected WebElement textocon;
    public void esperaTexto(){espera(textocon);}
    public String verificarTexto(){
        String t;
        return t = getText(textocon);
    }

}
