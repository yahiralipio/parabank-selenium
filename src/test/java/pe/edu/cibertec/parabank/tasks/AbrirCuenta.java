package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AbrirCuenta implements Task {
    private final String tipoCuenta;

    public AbrirCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public static AbrirCuenta deTipo(String tipoCuenta) {
        return instrumented(AbrirCuenta.class, tipoCuenta);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaRegistro.LINK_OPEN_NEW_ACCOUNT),
                SelectFromOptions.byVisibleText(tipoCuenta).from(PaginaRegistro.SELECT_ACCOUNT_TYPE),
                Click.on(PaginaRegistro.BTN_OPEN_ACCOUNT),
                WaitUntil.the(PaginaRegistro.LBL_ACCOUNT_OPENED, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds()
        );
    }
}