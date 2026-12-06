package org.example.tiendadecomponentes.dao;

import org.example.tiendadecomponentes.modelo.ModeloComponente;

import java.util.List;

public interface componenteDao  {

    //la lista que contiene el arraylist y utiliza la excepcion
    List<ModeloComponente> obtenerTodos() throws PersistenciaException;

    //mysql que inserta los datos
    void insertar(ModeloComponente modeloComponente) throws PersistenciaException;

    //mysql que actualiza los datos
    void actualizar(ModeloComponente modeloComponente) throws PersistenciaException;

    //mysql que elimina los datos
    void eliminar(int id) throws PersistenciaException;
}
