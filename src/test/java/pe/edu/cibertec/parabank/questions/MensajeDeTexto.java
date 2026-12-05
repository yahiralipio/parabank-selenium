package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;

public class MensajeDeTexto implements Question<String> {
    private final boolean esExito;

    public MensajeDeTexto(boolean esExito) {
        this.esExito = esExito;
    }

    public static MensajeDeTexto deExito() {
        return new MensajeDeTexto(true);
    }

    public static MensajeDeTexto deError() {
        return new MensajeDeTexto(false);
    }

    @Override
    public String answeredBy(Actor actor) {
        if (esExito) {
            String titulo = Text.of(PaginaRegistro.TITULO_BIENVENIDA).answeredBy(actor);
            String mensaje = Text.of(PaginaRegistro.MENSAJE_EXITO).answeredBy(actor);
            return titulo + " " + mensaje;
        } else {
            return Text.of(PaginaRegistro.MENSAJE_ERROR).answeredBy(actor);
        }
    }
}