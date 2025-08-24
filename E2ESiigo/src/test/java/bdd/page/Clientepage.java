package bdd.page;
import bdd.webdriver.DOM;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Clientepage extends DOM{

    @FindBy(id="identification")
    protected WebElement inputidentificacion;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[5]/div[1]/app-third-party-basic-data/siigo-card-web/div/div/div/div/div[1]/div[3]/div[1]/siigo-textfield-web//div/div/input")
    protected WebElement inputnombre;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[5]/div[1]/app-third-party-basic-data/siigo-card-web/div/div/div/div/div[1]/div[3]/div[2]/siigo-textfield-web//div/div/input")
    protected WebElement inputapellido;
    @FindBy(xpath="//*[@id=\"inputAutocompletecity\"]")
    protected WebElement combociudad;//ingresar dato para que desplege un combo
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[5]/div[1]/app-third-party-basic-data/siigo-card-web/div/div/div/div/div[1]/div[3]/div[5]/siigo-autocomplete-web//div/div/div/div/div/div/div[2]/table/tbody/tr[1]")
    protected WebElement clickciudad;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[5]/div[1]/app-third-party-basic-data/siigo-card-web/div/div/div/div/div[1]/div[3]/div[6]/siigo-textfield-web//div/div/input")
    protected WebElement inputdireccion;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[5]/div[2]/app-third-party-billing/siigo-card-web/div/div/div/div/div/div[1]/div[3]/siigo-textfield-web//div/div/input")
    protected WebElement inputmail;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[5]/div[2]/app-third-party-billing/siigo-card-web/div/div/div/div/div/div[1]/div[4]/siigo-dropdownlist-web//div/div/div[1]/span[1]")
    protected WebElement comboiva;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[5]/div[2]/app-third-party-billing/siigo-card-web/div/div/div/div/div/div[1]/div[4]/siigo-dropdownlist-web//div/div/div[2]/ul/li[3]/span")
    protected WebElement selectiva;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[5]/div[2]/app-third-party-billing/siigo-card-web/div/div/div/div/div/div[1]/div[5]/div[1]/div/siigo-textfield-web//div/div/input")
    protected WebElement inputindicativo;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[5]/div[2]/app-third-party-billing/siigo-card-web/div/div/div/div/div/div[1]/div[5]/div[2]/div/siigo-textfield-web//div/div/input")
    protected WebElement inputtelefono;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[5]/div[2]/app-third-party-billing/siigo-card-web/div/div/div/div/div/div[1]/div[6]/siigo-textfield-web//div/div/input")
    protected WebElement inputcpostal;
    @FindBy(xpath="//*[@id=\"sf4e876e-ff14-4cb9-a118-698ec58e4303\"]/div/div[1]/h3")
    protected WebElement selectcontactos;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[6]/div/app-third-party-contact/siigo-card-web/div/div/div/div[2]/form/div[1]/div[2]/div/siigo-textfield-web//div/div/input")
    protected WebElement inputnombrecon;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[6]/div/app-third-party-contact/siigo-card-web/div/div/div/div[2]/form/div[1]/div[3]/div/siigo-textfield-web//div/div/input")
    protected WebElement inputapellidocon;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[6]/div/app-third-party-contact/siigo-card-web/div/div/div/div[2]/form/div[1]/div[4]/div/siigo-emailinput-web//div/div/label/input")
    protected WebElement inputmailcon;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[6]/div/app-third-party-contact/siigo-card-web/div/div/div/div[2]/form/div[2]/siigo-link-icon-button-web//a/span")
    protected WebElement selectaggcontacto;
    @FindBy(xpath="/html/body/div[1]/div/div/div[2]/div[2]/div[5]/div/thirdparty-root/div/div/app-third-party-detail/div/div[1]/div[2]/button[2]")
    protected WebElement selectguardar;




    public void esperaIdentificacion(){espera(inputidentificacion);}
    public void clickIdentificacion(){onclick(inputidentificacion);}
    public void inputClienteIdentificacion(String identificacion){type(inputidentificacion,identificacion);}
    public void inputClienteNombre(String nombre){type(inputnombre,nombre);}
    public void inputClienteApellido(String apellido){type(inputapellido,apellido);}
    public void inputClienteCiudad(String ciudad){type(combociudad,ciudad);}
    public void esperaClienteciudad(){espera(clickciudad);}
    public void clickClienteciudad(){onclick(clickciudad);}
    public void inputClientedir(String dir){type(inputdireccion,dir);}

    public void inputFacemail(String mail){type(inputmail,mail);}
    public void inputFacindicativo(String indicativo){type(inputindicativo,indicativo);}
    public void inputFactelefono(String tel){type(inputtelefono,tel);}
    public void inputFacCPostal(String cpos){type(inputcpostal,cpos);}
    public void clickFacComboIva(){onclick(comboiva);}
    public void esperaFacIva(){espera(selectiva);}
    public void clickFacIva(){onclick(selectiva);}

    public void scrollConContacto(){scroll(selectcontactos);}
    public void clickConContacto(){onclick(selectcontactos);}
    public void esperaConNombre(){espera(inputnombrecon);}
    public void inputConNombre(String nombre){type(inputnombrecon,nombre);}
    public void inputConApellido(String apellido){type(inputapellidocon,apellido);}
    public void intutConCorreo(String mail){type(inputmailcon,mail);}
    public  void clickAggContacto(){onclick(selectaggcontacto);}

    public void scrollGuardar(){scroll(selectguardar);}
    public void clickGuaradr(){onclick(selectguardar);}


}
