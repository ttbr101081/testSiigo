package bdd.page;

import bdd.webdriver.DOM;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Loginpage extends DOM {
    @FindBy(xpath="//*[@id=\"siigoSignInName\"]")
    protected WebElement inputuser;
    @FindBy(xpath="//*[@id=\"siigoPassword\"]")
    protected WebElement inputpassword;
    @FindBy(id="siigoNext")
    protected WebElement btnLogin;
    public void iniciarNavegador(String url) {
        inciarNavegador(url);
    }
    public void esperainput(){espera(inputuser);}
    public void inuser(String user){type(inputuser,user);}
    public void inpass(String password){type(inputpassword,password);}
    public void btlogin(){onclick(btnLogin);}

}
