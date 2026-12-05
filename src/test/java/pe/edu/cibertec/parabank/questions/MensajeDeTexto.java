package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;

public class MensajeDeTexto implements Question<String> {
    private final String tipo;

    public MensajeDeTexto(String tipo) {
        this.tipo = tipo;
    }

    public static MensajeDeTexto delTitulo() {
        return new MensajeDeTexto("titulo");
    }

    public static MensajeDeTexto delMensajeExito() {
        return new MensajeDeTexto("exito");
    }

    public static MensajeDeTexto delMensajeError() {
        return new MensajeDeTexto("error");
    }

    @Override
    public String answeredBy(Actor actor) {
        if (tipo.equals("titulo")) {
            return Text.of(PaginaRegistro.TITULO_BIENVENIDA).answeredBy(actor);
        } else if (tipo.equals("exito")) {
            return Text.of(PaginaRegistro.MENSAJE_EXITO).answeredBy(actor);
        } else {
            return Text.of(PaginaRegistro.MENSAJE_ERROR).answeredBy(actor);
        }
    }
}