package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.userinterfaces.PaginaPago;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.util.List;
import java.util.Map;

public class PagosStepDefinitions {

    @Given("que Ana es un cliente registrado en el banco")
    public void queAnaEsUnClienteRegistradoEnElBanco() {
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
    }

    @When("paga el siguiente servicio:")
    public void pagaElSiguienteServicio(DataTable dataTable) {
        List<Map<String, String>> datos = dataTable.asMaps(String.class, String.class);
        Map<String, String> fila = datos.get(0);
        Beneficiario beneficiario = new Beneficiario(fila.get("beneficiario"), fila.get("monto"));

        OnStage.theActorInTheSpotlight().attemptsTo(
                PagarServicio.a(beneficiario.getNombre(), beneficiario.getMonto())
        );
    }

    @Then("debería ver el título {string}")
    public void deberiaVerElTitulo(String tituloEsperado) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(PaginaPago.TITULO_BILL_PAYMENT)).isEqualTo(tituloEsperado)
        );
    }

    @And("debería ver el mensaje de confirmación de pago {string}")
    public void deberiaVerElMensajeDeConfirmacionDePago(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(PaginaPago.MENSAJE_BILL_PAYMENT)).contains(mensajeEsperado)
        );
    }

    @When("ingresa un número de cuenta de verificación distinto al Account #")
    public void ingresaUnNumeroDeCuentaDeVerificacionDistinto() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                PagarServicio.conCuentasQueNoCoinciden()
        );
    }

    @Then("debería ver el mensaje de error de pago {string}")
    public void deberiaVerElMensajeDeErrorDePago(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(PaginaPago.MENSAJE_ERROR_CUENTAS)).isEqualTo(mensajeEsperado)
        );
    }
}