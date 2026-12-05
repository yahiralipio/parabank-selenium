package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElMensajeDeCuenta;
import pe.edu.cibertec.parabank.tasks.AbrirCuenta;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

public class CuentasStepDefinitions {

    @Given("que Ana es un cliente registrado en ParaBank")
    public void queAnaEsUnClienteRegistrado() {
        Cliente cliente = new Cliente();
        cliente.setFirstName("Ana");
        cliente.setLastName("Test");
        cliente.setAddress("Calle 1");
        cliente.setCity("Lima");
        cliente.setState("Lima");
        cliente.setZipCode("15001");
        cliente.setPhone("999999999");
        cliente.setSsn("123-45-6789");
        cliente.setUsername(DatosDePrueba.usuarioAleatorio());
        cliente.setPassword("Pass1234!");
        cliente.setConfirmPassword("Pass1234!");

        OnStage.theActorCalled("Ana").attemptsTo(
                Open.url("https://parabank.parasoft.com/parabank/register.htm"),
                RegistrarCliente.conLosDatos(cliente)
        );

        String cuentaPrincipal = Text.of(PaginaRegistro.LBL_NEW_ACCOUNT_NUMBER).answeredBy(OnStage.theActorInTheSpotlight());
        OnStage.theActorInTheSpotlight().remember("cuentaPrincipal", cuentaPrincipal);
    }

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuentaDeTipo(String tipoCuenta) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirCuenta.deTipo(tipoCuenta)
        );

        String nuevaCuenta = Text.of(PaginaRegistro.LBL_NEW_ACCOUNT_NUMBER).answeredBy(OnStage.theActorInTheSpotlight());
        OnStage.theActorInTheSpotlight().remember("nuevaCuenta", nuevaCuenta);
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensajeEsperado) {
        if (mensajeEsperado.contains("Account Opened!")) {
            OnStage.theActorInTheSpotlight().attemptsTo(
                    Ensure.that(ElMensajeDeCuenta.apertura()).isEqualTo(mensajeEsperado)
            );
        } else {
            OnStage.theActorInTheSpotlight().attemptsTo(
                    Ensure.that(Text.of(PaginaRegistro.LBL_TRANSFER_COMPLETE)).isEqualTo(mensajeEsperado)
            );
        }
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiereDolaresDeSuCuentaPrincipal(String monto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                TransferirFondos.porMonto(monto)
        );
    }

    @And("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerQueSeTransfirieron(String montoEsperado) {

        String cuentaOrigen = OnStage.theActorInTheSpotlight().recall("cuentaPrincipal");
        String cuentaDestino = OnStage.theActorInTheSpotlight().recall("nuevaCuenta");

        // Validación 1: que el mensaje contenga el monto
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(PaginaRegistro.LBL_TRANSFER_DETAILS)).contains(montoEsperado)
        );

        // Validación 2: que el mensaje contenga el número de cuenta origen
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(PaginaRegistro.LBL_TRANSFER_DETAILS)).contains(cuentaOrigen)
        );

        // Validación 3: que el mensaje contenga el número de cuenta destino
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(PaginaRegistro.LBL_TRANSFER_DETAILS)).contains(cuentaDestino)
        );
    }

    @And("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeLaNuevaCuentaDeberiaAumentarEn(String montoEsperado) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(PaginaRegistro.LINK_ACCOUNTS_OVERVIEW)
        );
    }
}