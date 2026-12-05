package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import pe.edu.cibertec.parabank.userinterfaces.PaginaPago;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class PagarServicio implements Task {
    private final String beneficiario;
    private final String monto;
    private final boolean cuentasNoCoinciden;

    public PagarServicio(String beneficiario, String monto, boolean cuentasNoCoinciden) {
        this.beneficiario = beneficiario;
        this.monto = monto;
        this.cuentasNoCoinciden = cuentasNoCoinciden;
    }

    // Método para el escenario de pago exitoso
    public static PagarServicio a(String beneficiario, String monto) {
        return instrumented(PagarServicio.class, beneficiario, monto, false);
    }

    // Método para el escenario de cuentas que no coinciden
    public static PagarServicio conCuentasQueNoCoinciden() {
        return instrumented(PagarServicio.class, "", "", true);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaPago.LINK_BILL_PAY),
                Enter.theValue(beneficiario).into(PaginaPago.INPUT_PAYEE_NAME),
                Enter.theValue("Calle 123").into(PaginaPago.INPUT_ADDRESS),
                Enter.theValue("Lima").into(PaginaPago.INPUT_CITY),
                Enter.theValue("Lima").into(PaginaPago.INPUT_STATE),
                Enter.theValue("15001").into(PaginaPago.INPUT_ZIP_CODE),
                Enter.theValue("999999999").into(PaginaPago.INPUT_PHONE),
                Enter.theValue("12345").into(PaginaPago.INPUT_ACCOUNT_NUMBER)
        );

        if (cuentasNoCoinciden) {
            actor.attemptsTo(
                    Enter.theValue("54321").into(PaginaPago.INPUT_VERIFY_ACCOUNT),
                    Enter.theValue("100").into(PaginaPago.INPUT_AMOUNT),
                    SelectFromOptions.byIndex(0).from(PaginaPago.SELECT_FROM_ACCOUNT),
                    Click.on(PaginaPago.BTN_SEND_PAYMENT)
            );
        } else {
            actor.attemptsTo(
                    Enter.theValue("12345").into(PaginaPago.INPUT_VERIFY_ACCOUNT),
                    Enter.theValue(monto).into(PaginaPago.INPUT_AMOUNT),
                    SelectFromOptions.byIndex(0).from(PaginaPago.SELECT_FROM_ACCOUNT),
                    Click.on(PaginaPago.BTN_SEND_PAYMENT)
            );
        }
    }
}