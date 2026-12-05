package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RegistrarCliente implements Task {
    private final Cliente cliente;

    public RegistrarCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public static RegistrarCliente conLosDatos(Cliente cliente) {
        return instrumented(RegistrarCliente.class, cliente);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(cliente.getFirstName()).into(PaginaRegistro.FIRST_NAME),
                Enter.theValue(cliente.getLastName()).into(PaginaRegistro.LAST_NAME),
                Enter.theValue(cliente.getAddress()).into(PaginaRegistro.ADDRESS),
                Enter.theValue(cliente.getCity()).into(PaginaRegistro.CITY),
                Enter.theValue(cliente.getState()).into(PaginaRegistro.STATE),
                Enter.theValue(cliente.getZipCode()).into(PaginaRegistro.ZIP_CODE),
                Enter.theValue(cliente.getPhone()).into(PaginaRegistro.PHONE),
                Enter.theValue(cliente.getSsn()).into(PaginaRegistro.SSN),
                Enter.theValue(cliente.getUsername()).into(PaginaRegistro.USERNAME),
                Enter.theValue(cliente.getPassword()).into(PaginaRegistro.PASSWORD),
                Enter.theValue(cliente.getConfirmPassword()).into(PaginaRegistro.CONFIRM_PASSWORD),
                Click.on(PaginaRegistro.BTN_REGISTER)
        );
    }
}