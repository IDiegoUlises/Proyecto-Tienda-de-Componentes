package org.example.tiendadecomponentes.modelo;

public class Bobina extends ModeloComponente{

    private int tolerencia;
    private int voltaje;
    private String tipoComponente;
    private String tipoEncapsulado;

    public Bobina() {
    }

    public Bobina(String estadoComponente, String marcaComponente, String nombreComponente, String tipoComponente , String tipoEncapsulado, int tolerencia, int voltaje) {
        super(estadoComponente, marcaComponente,nombreComponente,tipoComponente);
        this.tipoComponente = tipoComponente;
        this.tipoEncapsulado = tipoEncapsulado;
        this.tolerencia = tolerencia;
        this.voltaje = voltaje;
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

    @Override
    public String getTipoComponente() {
        return tipoComponente;
    }

    @Override
    public void setTipoComponente(String tipoComponente) {
        this.tipoComponente = tipoComponente;
    }
}
