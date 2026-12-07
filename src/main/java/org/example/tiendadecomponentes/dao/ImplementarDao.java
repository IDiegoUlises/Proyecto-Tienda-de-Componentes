package org.example.tiendadecomponentes.dao;

import org.example.tiendadecomponentes.controlador.ConexionBD;
import org.example.tiendadecomponentes.modelo.Bobina;
import org.example.tiendadecomponentes.modelo.ModeloComponente;
import org.example.tiendadecomponentes.modelo.Resistencia;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ImplementarDao implements componenteDao {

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
        String sql = """
    INSERT INTO componente(id_tipo, nombre_componente, estado_componente, marca_componente, tipo_componente,
    tipo_encapsulado, valor_resistencia, voltaje,tolerancia)
    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
    """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql,
                     Statement.RETURN_GENERATED_KEYS)) {

            if (modeloComponente instanceof Resistencia resistencia) {
                ps.setInt(1, RESISTENCIA);
                ps.setString(2, resistencia.getNombreComponente());
                ps.setString(3, resistencia.getEstadoComponente());
                ps.setString(4, resistencia.getMarcaComponente());
                ps.setString(5, resistencia.getTipoEncapsulado());
                ps.setString(6, resistencia.getTipoEncapsulado());
                ps.setInt(7 ,resistencia.getValorResistencia());
                ps.setInt(8 ,resistencia.getVoltajeMaximo());
                ps.setInt(9 ,resistencia.getTolerancia());
            }
            else if (modeloComponente instanceof Bobina bobina) {
                ps.setInt(1, BOBINA);
                ps.setString(2, bobina.getNombreComponente());
                ps.setString(3, bobina.getEstadoComponente());
                ps.setString(4, bobina.getMarcaComponente());
                ps.setString(5, bobina.getTipoComponente());
                ps.setString(6, bobina.getTipoEncapsulado());
                ps.setNull(7, Types.BOOLEAN);
                ps.setInt(8, bobina.getVoltaje());
                ps.setInt(9, bobina.getTolerencia());
            }

            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    modeloComponente.setId(keys.getInt(1));
                } else {
                    throw new SQLException("No se obtuvo el identificador generado de la flota.");
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible registrar la flota.", e);
        }

    }

    @Override
    public void actualizar(ModeloComponente modeloComponente) throws PersistenciaException {
        String sql = """
                
UPDATE componente
SET id_tipo = ?, nombre_componente = ?, estado_componente = ?, marca_componente = ?,
tipo_componente = ?, tipo_encapsulado = ?,
valor_resistencia = ?, voltaje = ?, tolerancia = ?
WHERE id = ?
""";

            try (Connection conn = ConexionBD.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql,
                         Statement.RETURN_GENERATED_KEYS)) {

                if (modeloComponente instanceof Resistencia resistencia) {
                    ps.setInt(1, RESISTENCIA);
                    ps.setString(2, resistencia.getNombreComponente());
                    ps.setString(3, resistencia.getEstadoComponente());
                    ps.setString(4, resistencia.getMarcaComponente());
                    ps.setString(5, resistencia.getTipoEncapsulado());
                    ps.setString(6, resistencia.getTipoEncapsulado());
                    ps.setInt(7, resistencia.getValorResistencia());
                    ps.setInt(8, resistencia.getVoltajeMaximo());
                    ps.setInt(9, resistencia.getTolerancia());
                } else if (modeloComponente instanceof Bobina bobina) {
                    ps.setInt(1, BOBINA);
                    ps.setString(2, bobina.getNombreComponente());
                    ps.setString(3, bobina.getEstadoComponente());
                    ps.setString(4, bobina.getMarcaComponente());
                    ps.setString(5, bobina.getTipoComponente());
                    ps.setString(6, bobina.getTipoEncapsulado());
                    ps.setNull(7, Types.BOOLEAN);
                    ps.setInt(8, bobina.getVoltaje());
                    ps.setInt(9, bobina.getTolerencia());
                }

                ps.setInt(9, modeloComponente.getId());
                ps.executeUpdate();

            } catch (SQLException e) {
                throw new PersistenciaException("No fue posible actualizar los datos de la flota.", e);
            }

        }


    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM componente WHERE id = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible eliminar la flota.", e);
        }

    }
}
