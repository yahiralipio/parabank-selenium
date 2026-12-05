package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class TransferirFondos implements Task {
    private final String monto;

    public TransferirFondos(String monto) {
        this.monto = monto;
    }

    public static TransferirFondos porMonto(String monto) {
        return instrumented(TransferirFondos.class, monto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaRegistro.LINK_TRANSFER_FUNDS),
                Enter.theValue(monto).into(PaginaRegistro.INPUT_AMOUNT),
                SelectFromOptions.byIndex(0).from(PaginaRegistro.SELECT_FROM_ACCOUNT),
                SelectFromOptions.byIndex(1).from(PaginaRegistro.SELECT_TO_ACCOUNT),
                Click.on(PaginaRegistro.BTN_TRANSFER),
                WaitUntil.the(PaginaRegistro.LBL_TRANSFER_DETAILS, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds()
        );
    }
}