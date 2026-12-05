package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaRegistro {

    // ==========================================
    // PREGUNTA 1 (Registro)
    // ==========================================
    public static final Target BTN_REGISTER = Target.the("botón Register").located(By.xpath("//input[@value='Register']"));
    public static final Target LINK_REGISTER = Target.the("enlace de registro").located(By.linkText("Register"));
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
    public static final Target TITULO_BIENVENIDA = Target.the("título de bienvenida").located(By.xpath("//h1[contains(text(),'Welcome')]"));
    public static final Target MENSAJE_EXITO = Target.the("mensaje de éxito").located(By.xpath("//p[contains(text(),'Your account was created successfully')]"));
    public static final Target MENSAJE_ERROR = Target.the("mensaje de error").located(By.cssSelector("span.error"));

    // ==========================================
    // PREGUNTA 2 (Cuentas)
    // ==========================================
    public static final Target LINK_OPEN_NEW_ACCOUNT = Target.the("enlace Open New Account").located(By.linkText("Open New Account"));
    public static final Target SELECT_ACCOUNT_TYPE = Target.the("tipo de cuenta").located(By.id("type"));
    public static final Target BTN_OPEN_ACCOUNT = Target.the("botón Open New Account").located(By.xpath("//input[@value='Open New Account']"));
    public static final Target LBL_ACCOUNT_OPENED = Target.the("mensaje de cuenta abierta").located(By.xpath("//*[contains(text(),'Account Opened!')]"));
    public static final Target LBL_NEW_ACCOUNT_NUMBER = Target.the("número de nueva cuenta").located(By.id("newAccountId"));
    public static final Target LINK_TRANSFER_FUNDS = Target.the("enlace Transfer Funds").located(By.linkText("Transfer Funds"));
    public static final Target INPUT_AMOUNT = Target.the("campo Amount").located(By.id("amount"));
    public static final Target BTN_TRANSFER = Target.the("botón Transfer").located(By.xpath("//input[@value='Transfer']"));
    public static final Target LBL_TRANSFER_COMPLETE = Target.the("mensaje de transferencia").located(By.xpath("//*[contains(text(),'Transfer Complete!')]"));
    public static final Target LBL_TRANSFER_DETAILS = Target.the("detalles de transferencia").located(By.id("showResult"));
    public static final Target SELECT_FROM_ACCOUNT = Target.the("cuenta origen").located(By.id("fromAccountId"));
    public static final Target SELECT_TO_ACCOUNT = Target.the("cuenta destino").located(By.id("toAccountId"));
    public static final Target LINK_ACCOUNTS_OVERVIEW = Target.the("enlace Accounts Overview").located(By.linkText("Accounts Overview"));
}