package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;

public class ElMensajeDeCuenta implements Question<String> {
    public static ElMensajeDeCuenta apertura() {
        return new ElMensajeDeCuenta();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(PaginaRegistro.LBL_ACCOUNT_OPENED).answeredBy(actor);
    }
}