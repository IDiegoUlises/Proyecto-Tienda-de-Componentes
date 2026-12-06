package org.example.tiendadecomponentes.modelo;

public class Resistencia extends ModeloComponente{

    private int valorResistencia;
    private int tolerancia;
    private int voltajeMaximo;
    private String tipoEncapsulado;

    public Resistencia() {
    }

    public Resistencia(String estadoComponente, String identificadorID, String marcaComponente, String nombreComponente, String tipoComponente, String tipoEncapsulado, int valorResistencia, int tolerancia, int voltajeMaximo) {
        super(estadoComponente, identificadorID, marcaComponente, nombreComponente, tipoComponente);
        this.tipoEncapsulado = tipoEncapsulado;
        this.valorResistencia = valorResistencia;
        this.tolerancia = tolerancia;
        this.voltajeMaximo = voltajeMaximo;
    }

    public String getTipoEncapsulado() {
        return tipoEncapsulado;
    }

    public void setTipoEncapsulado(String tipoEncapsulado) {
        this.tipoEncapsulado = tipoEncapsulado;
    }

    public int getTolerancia() {
        return tolerancia;
    }

    public void setTolerancia(int tolerancia) {
        this.tolerancia = tolerancia;
    }

    public int getValorResistencia() {
        return valorResistencia;
    }

    public void setValorResistencia(int valorResistencia) {
        this.valorResistencia = valorResistencia;
    }

    public int getVoltajeMaximo() {
        return voltajeMaximo;
    }

    public void setVoltajeMaximo(int voltajeMaximo) {
        this.voltajeMaximo = voltajeMaximo;
    }
}
