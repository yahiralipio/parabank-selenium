package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.MensajeDeTexto;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.util.List;

public class RegistroStepDefinitions {

    @Given("que {word} está en la página de registro")
    public void queElUsuarioEstaEnLaPaginaDeRegistro(String nombreActor) {
        OnStage.theActorCalled(nombreActor).attemptsTo(
                Open.url("https://parabank.parasoft.com/parabank/register.htm")
        );
    }

    @When("completa el formulario de registro con los siguientes datos:")
    public void completaElFormularioDeRegistro(DataTable dataTable) {
        List<List<String>> filas = dataTable.asLists(String.class);
        Cliente cliente = new Cliente();

        for (List<String> fila : filas) {
            String campo = fila.get(0);
            String valor = fila.get(1);

            if (campo.equals("username") && valor.contains("DatosDePrueba")) {
                valor = DatosDePrueba.usuarioAleatorio();
                System.out.println(">>> USUARIO GENERADO: " + valor);
                // Guardamos el usuario en la memoria del actor
                OnStage.theActorInTheSpotlight().remember("usuarioGenerado", valor);
            }

            switch (campo) {
                case "firstName": cliente.setFirstName(valor); break;
                case "lastName": cliente.setLastName(valor); break;
                case "address": cliente.setAddress(valor); break;
                case "city": cliente.setCity(valor); break;
                case "state": cliente.setState(valor); break;
                case "zipCode": cliente.setZipCode(valor); break;
                case "phone": cliente.setPhone(valor); break;
                case "ssn": cliente.setSsn(valor); break;
                case "username": cliente.setUsername(valor); break;
                case "password": cliente.setPassword(valor); break;
                case "confirmPassword": cliente.setConfirmPassword(valor); break;
            }
        }

        OnStage.theActorInTheSpotlight().attemptsTo(
                RegistrarCliente.conLosDatos(cliente)
        );
    }

    @Then("debería ver el mensaje de bienvenida y el mensaje {string}")
    public void deberiaVerElMensajeDeBienvenidaYElMensaje(String mensajeEsperado) {
        // Recuperamos el usuario generado de la memoria
        String usuario = OnStage.theActorInTheSpotlight().recall("usuarioGenerado");
        String tituloEsperado = "Welcome " + usuario;

        OnStage.theActorInTheSpotlight().attemptsTo(
                // Validamos que el título sea "Welcome <usuario>"
                Ensure.that(MensajeDeTexto.delTitulo()).isEqualTo(tituloEsperado),
                // Validamos el mensaje de éxito
                Ensure.that(MensajeDeTexto.delMensajeExito()).isEqualTo(mensajeEsperado)
        );
    }

    @Then("debería ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeDeTexto.delMensajeError()).isEqualTo(mensajeEsperado)
        );
    }
}