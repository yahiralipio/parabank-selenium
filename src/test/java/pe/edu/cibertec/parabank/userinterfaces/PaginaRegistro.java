package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaRegistro {

    // ==========================================
    // BOTONES Y ENLACES DE NAVEGACIÓN
    // ==========================================
    public static final Target BTN_REGISTER = Target.the("botón Register").located(By.xpath("//input[@value='Register']"));
    // Enlace para ir al registro desde la página principal (por si acaso)
    public static final Target LINK_REGISTER = Target.the("enlace de registro").located(By.linkText("Register"));

    // ==========================================
    // CAMPOS DEL FORMULARIO DE REGISTRO
    // ==========================================
    public static final Target FIRST_NAME = Target.the("campo First Name").located(By.id("customer.firstName"));
    public static final Target LAST_NAME = Target.the("campo Last Name").located(By.id("customer.lastName"));
    public static final Target ADDRESS = Target.the("campo Address").located(By.id("customer.address.street"));
    public static final Target CITY = Target.the("campo City").located(By.id("customer.address.city"));
    public static final Target STATE = Target.the("campo State").located(By.id("customer.address.state"));
    public static final Target ZIP_CODE = Target.the("campo Zip Code").located(By.id("customer.address.zipCode"));
    public static final Target PHONE = Target.the("campo Phone").located(By.id("customer.phoneNumber"));
    public static final Target SSN = Target.the("campo SSN").located(By.id("customer.ssn"));
    public static final Target USERNAME = Target.the("campo Username").located(By.id("customer.username"));
    public static final Target PASSWORD = Target.the("campo Password").located(By.id("customer.password"));
    public static final Target CONFIRM_PASSWORD = Target.the("campo Confirm Password").located(By.id("repeatedPassword"));

    // ==========================================
    // MENSAJES DE VALIDACIÓN
    // ==========================================
    // Título de bienvenida (ej. "Welcome user_12345")
    public static final Target TITULO_BIENVENIDA = Target.the("título de bienvenida").located(By.xpath("//h1[contains(text(),'Welcome')]"));
    // Mensaje de éxito (ej. "Your account was created successfully...")
    public static final Target MENSAJE_EXITO = Target.the("mensaje de éxito").located(By.xpath("//p[contains(text(),'Your account was created successfully')]"));
    // Mensajes de error del formulario (ej. "First name is required.")
    public static final Target MENSAJE_ERROR = Target.the("mensaje de error").located(By.cssSelector("span.error"));
}