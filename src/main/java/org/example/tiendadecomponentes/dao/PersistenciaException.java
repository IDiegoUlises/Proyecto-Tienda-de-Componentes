package org.example.tiendadecomponentes.dao;

public class PersistenciaException extends Exception{

    //aqui para manejar los errores
    public PersistenciaException(String mensaje) {
        super(mensaje);
    }
    public PersistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
