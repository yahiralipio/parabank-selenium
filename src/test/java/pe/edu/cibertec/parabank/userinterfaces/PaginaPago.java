package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaPago {
    public static final Target LINK_BILL_PAY = Target.the("enlace Bill Pay").located(By.linkText("Bill Pay"));
    public static final Target INPUT_PAYEE_NAME = Target.the("campo Payee Name").located(By.name("payee.name"));
    public static final Target INPUT_ADDRESS = Target.the("campo Address").located(By.name("payee.address.street"));
    public static final Target INPUT_CITY = Target.the("campo City").located(By.name("payee.address.city"));
    public static final Target INPUT_STATE = Target.the("campo State").located(By.name("payee.address.state"));
    public static final Target INPUT_ZIP_CODE = Target.the("campo Zip Code").located(By.name("payee.address.zipCode"));
    public static final Target INPUT_PHONE = Target.the("campo Phone").located(By.name("payee.phoneNumber"));
    public static final Target INPUT_ACCOUNT_NUMBER = Target.the("campo Account #").located(By.name("payee.accountNumber"));
    public static final Target INPUT_VERIFY_ACCOUNT = Target.the("campo Verify Account").located(By.name("verifyAccount"));
    public static final Target INPUT_AMOUNT = Target.the("campo Amount").located(By.name("amount"));
    public static final Target SELECT_FROM_ACCOUNT = Target.the("cuenta origen").located(By.name("fromAccountId"));
    public static final Target BTN_SEND_PAYMENT = Target.the("botón Send Payment").located(By.xpath("//input[@value='Send Payment']"));
    public static final Target MENSAJE_BILL_PAYMENT = Target.the("mensaje de pago exitoso").located(By.id("billpayResult"));
    public static final Target MENSAJE_ERROR_CUENTAS = Target.the("mensaje de error de cuentas").located(By.xpath("//*[contains(text(),'The account numbers do not match.')]"));
    public static final Target TITULO_BILL_PAYMENT = Target.the("título Bill Payment Complete").located(By.xpath("//h1[contains(text(),'Bill Payment Complete')]"));
}