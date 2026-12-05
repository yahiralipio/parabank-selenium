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
        // Leemos la tabla vertical como una lista de listas
        List<List<String>> filas = dataTable.asLists(String.class);

        Cliente cliente = new Cliente();

        // Recorremos cada fila de la tabla
        for (List<String> fila : filas) {
            String campo = fila.get(0);
            String valor = fila.get(1);

            // Validación para el usuario aleatorio
            if (campo.equals("username") && valor.contains("DatosDePrueba")) {
                valor = DatosDePrueba.usuarioAleatorio();
                System.out.println(">>> USUARIO GENERADO: " + valor);
            }

            // Asignamos el valor al atributo correspondiente del Cliente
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

    @Then("debería ver el título {string} y el mensaje {string}")
    public void deberiaVerElTituloYElMensaje(String tituloEsperado, String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeDeTexto.deExito()).contains(mensajeEsperado)
        );
    }

    @Then("debería ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeDeTexto.deError()).isEqualTo(mensajeEsperado)
        );
    }
}