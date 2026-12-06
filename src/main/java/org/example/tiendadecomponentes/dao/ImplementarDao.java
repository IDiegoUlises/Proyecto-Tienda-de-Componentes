package org.example.tiendadecomponentes.dao;

import org.example.tiendadecomponentes.controlador.ConexionBD;
import org.example.tiendadecomponentes.modelo.Bobina;
import org.example.tiendadecomponentes.modelo.ModeloComponente;
import org.example.tiendadecomponentes.modelo.Resistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ImplementarDao implements componenteDao{

    private static final int RESISTENCIA = 1;
    private static final int BOBINA = 2;


    @Override
    public List<ModeloComponente> obtenerTodos() throws PersistenciaException {

        String sql = """
SELECT id, id_tipo, nombre_componente, estado_componente,
marca_componente, tipo_componente,
tipo_encapsulado, valor_resistencia,voltaje,tolerancia
FROM componente
ORDER BY id
""";

        //crea la lista que contiene las flotas
        List<ModeloComponente> lista = new ArrayList<>();

        //realiza la conexion y ejecuta el query
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            //si se reciben datos
            while (rs.next()) {
                int id = rs.getInt("id");
                int idTipo = rs.getInt("id_tipo");
                String nombreComponente = rs.getString("nombre_componente");
                String tipoComponente = rs.getString("tipo_componente");
                String estadoComponente = rs.getString("estado_componente");
                String marcaComponente = rs.getString("marca_componente");


                //se crea el objeto EvidenciaForense que contrendran la muestra toxina y registro encriptado
                ModeloComponente modeloComponente;


                if (idTipo == RESISTENCIA) {
                    modeloComponente = new Resistencia(
                            estadoComponente,
                            marcaComponente,
                            nombreComponente,
                            rs.getString("tipo_componente"),
                            rs.getString("tipo_encapsulado"),
                            rs.getInt("valor_resistencia"),
                            rs.getInt("tolerancia"),
                            rs.getInt("voltaje")

                    );
                }
                else {
                    modeloComponente = new Bobina(
                            estadoComponente,
                            marcaComponente,
                            nombreComponente,
                            tipoComponente,
                            rs.getString("tipo_encapsulado"),
                            rs.getInt("tolerancia"),
                            rs.getInt("voltaje")


                    );
                }
                modeloComponente.setId(id);
                lista.add(modeloComponente);
            }
            return lista;

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible obtener la lista de oficial desde la base de datos.", e);
        }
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
