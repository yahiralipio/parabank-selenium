package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.userinterfaces.PaginaPago;

public class ElMensajeDePago implements Question<String> {
    public static ElMensajeDePago exitoso() {
        return new ElMensajeDePago();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(PaginaPago.MENSAJE_BILL_PAYMENT).answeredBy(actor);
    }
}