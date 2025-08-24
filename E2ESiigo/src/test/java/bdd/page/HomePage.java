package bdd.page;

import bdd.webdriver.DOM;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends DOM {
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/div/div/div/div/div[2]/div[1]/panel-atom/div/div/div[8]/div/img")
    protected WebElement  btncliente;
    public void esperCliente(){espera(btncliente);}
    public void btnCliente(){onclick(btncliente);}
}
