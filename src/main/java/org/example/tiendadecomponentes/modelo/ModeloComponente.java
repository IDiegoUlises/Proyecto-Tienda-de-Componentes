package org.example.tiendadecomponentes.modelo;
//aqui van los datos generales del modelo
//nombre del componente, tipo del componente, estado del componente, marca del componente
//no olvidar el ID del componente, ya que es algo que lleva cada componente

public abstract class ModeloComponente {

private String nombreComponente;
private String tipoComponente;
private String estadoComponente;
private String marcaComponente;

private int id;

    public ModeloComponente(String estadoComponente, String marcaComponente, String tipoComponente, String nombreComponente) {
        this.estadoComponente = estadoComponente;
        this.marcaComponente = marcaComponente;
        this.nombreComponente = nombreComponente;
        this.tipoComponente = tipoComponente;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ModeloComponente() {
    }

    public String getEstadoComponente() {
        return estadoComponente;
    }

    public void setEstadoComponente(String estadoComponente) {
        this.estadoComponente = estadoComponente;
    }


    public String getMarcaComponente() {
        return marcaComponente;
    }

    public void setMarcaComponente(String marcaComponente) {
        this.marcaComponente = marcaComponente;
    }

    public String getNombreComponente() {
        return nombreComponente;
    }

    public void setNombreComponente(String nombreComponente) {
        this.nombreComponente = nombreComponente;
    }

    public String getTipoComponente() {
        return tipoComponente;
    }

    public void setTipoComponente(String tipoComponente) {
        this.tipoComponente = tipoComponente;
    }
}
