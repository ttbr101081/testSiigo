package bdd.stepdefinition;

import bdd.step.*;
import bdd.webdriver.DOM;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.checkerframework.checker.units.qual.N;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;

public class MyStepdefs {
    private final DOM dom = new DOM();
    private final loginstep log = new loginstep();
    private final Homestep home = new Homestep();
    private final datosbasicosstep dab=new datosbasicosstep();
    private final datosfacstep df = new datosfacstep();
    private final contactosstep con = new contactosstep();
    private final validarstep va = new validarstep();

    @AfterEach
    public void end(){
        dom.quitDriver();
    }
    @Given("Login {string} {string} {string}")
    public void login(String url,String user, String pass) {
        log.stepIniciarNavegador(url);
        log.esperalogin();
        log.inuser(user);
        log.inpass(pass);
        log.btnlogin();
    }

    @When("hacer clic en el botón crear")
    public void hacerClicEnElBotónCrear() {
        home.esperacliente();
        home.clickcliente();
    }

    @And("Completar los datos basicos {string} {string}  {string} {string}")
    public void completarLosDatosBasicos(String nombre,String apellido, String ciudad, String direccion) {
        try {
            Thread.sleep(40000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        dab.esperacliente();
        dab.clickidentificacion();
        String i= dom.numeridentificacion();
        dab.inputidentificacion(i);
        dab.iptunombre(nombre);
        dab.inputapellido(apellido);
        dab.inputdir(direccion);
        dab.inputciudad(ciudad);
        dab.esperaciudad();
        dab.clikciudad();
    }

    @And("Completar los datos de facturacion {string} {string} {string} {string}")
    public void completarLosDatosDeFacturacion(String user, String telefono,String codigopostal, String indicativo) {
        df.inputmail(user);
        df.inputtel(telefono);
        df.inputindicativo(indicativo);
        df.inputpostal(codigopostal);
    }

    @And("completar los datos de contacto {string} {string} {string}")
    public void completarLosDatosDeContacto(String nombre, String apellido, String user) {
        con.scrollc();
        con.clickclientes();
        con.esperacontacto();
        con.inputnombre(nombre);
        con.inputapellido(apellido);
        con.inputmail(user);
        con.clickcrear();
    }

    @Then("Finalizar la creacion de cliente tercero hasta la visualizacion {string}")
    public void finalizarLaCreacionDeClienteTerceroHastaLaVisualizacion(String texto) {
        va.scrollg();
        va.clickguardar();
        va.esperaperfil();
        String tx = va.verificatexto();
        Assertions.assertEquals(tx,texto);
        dom.quitDriver();
    }
}
