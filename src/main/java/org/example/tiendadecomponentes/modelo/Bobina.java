package org.example.tiendadecomponentes.modelo;

public class Bobina extends ModeloComponente{

    private int inductancia;
    private int tolerencia;
    private int voltaje;
    private String tipoEncapsulado;

    public Bobina() {
    }

    public Bobina(String estadoComponente, String identificadorID, String marcaComponente, String nombreComponente, String tipoComponente, int inductancia, String tipoEncapsulado, int tolerencia, int voltaje) {
        super(estadoComponente, identificadorID, marcaComponente, nombreComponente, tipoComponente);
        this.inductancia = inductancia;
        this.tipoEncapsulado = tipoEncapsulado;
        this.tolerencia = tolerencia;
        this.voltaje = voltaje;
    }

    public int getInductancia() {
        return inductancia;
    }

    public void setInductancia(int inductancia) {
        this.inductancia = inductancia;
    }

    public String getTipoEncapsulado() {
        return tipoEncapsulado;
    }

    public void setTipoEncapsulado(String tipoEncapsulado) {
        this.tipoEncapsulado = tipoEncapsulado;
    }

    public int getTolerencia() {
        return tolerencia;
    }

    public void setTolerencia(int tolerencia) {
        this.tolerencia = tolerencia;
    }

    public int getVoltaje() {
        return voltaje;
    }

    public void setVoltaje(int voltaje) {
        this.voltaje = voltaje;
    }
}
