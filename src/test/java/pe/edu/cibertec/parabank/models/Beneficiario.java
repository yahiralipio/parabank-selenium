package pe.edu.cibertec.parabank.models;

public class Beneficiario {
    private String nombre;
    private String monto;

    public Beneficiario(String nombre, String monto) {
        this.nombre = nombre;
        this.monto = monto;
    }

    public String getNombre() { return nombre; }
    public String getMonto() { return monto; }
}