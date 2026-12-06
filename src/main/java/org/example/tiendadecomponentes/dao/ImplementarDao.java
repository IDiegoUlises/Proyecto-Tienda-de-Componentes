package org.example.tiendadecomponentes.dao;

import org.example.tiendadecomponentes.modelo.ModeloComponente;

import java.util.List;

public class ImplementarDao implements componenteDao{
    @Override
    public List<ModeloComponente> obtenerTodos() throws PersistenciaException {
        return List.of();
    }

    @Override
    public void insertar(ModeloComponente modeloComponente) throws PersistenciaException {

    }

    @Override
    public void actualizar(ModeloComponente modeloComponente) throws PersistenciaException {
        
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

    }
}
