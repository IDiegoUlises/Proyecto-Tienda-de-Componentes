package org.example.tiendadecomponentes.dao;

import org.example.tiendadecomponentes.modelo.ModeloComponente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ImplementarDao implements componenteDao{
    @Override
    public List<ModeloComponente> obtenerTodos() throws PersistenciaException {

        String sql = """
SELECT id, id_tipo, codigo, duracion, cupo_maximo,
entidad, evaluacion_al_dia,
otorga_diploma, inscritos
FROM curso
ORDER BY id
""";

        //crea la lista que contiene las flotas
        List<Curso> lista = new ArrayList<>();

        //realiza la conexion y ejecuta el query
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            //si se reciben datos
            while (rs.next()) {
                int id = rs.getInt("id");
                int idTipo = rs.getInt("id_tipo");
                String codigo = rs.getString("codigo");
                int duracion = rs.getInt("duracion");
                int cupoMaximo = rs.getInt("cupo_maximo");

                //se crea el objeto EvidenciaForense que contrendran la muestra toxina y registro encriptado
                Curso curso;

                if (idTipo == CURSO_CERTIFICADO) {
                    curso = new CursoCertificado(
                            codigo,
                            duracion,
                            cupoMaximo,
                            rs.getString("entidad"),
                            rs.getBoolean("evaluacion_al_dia"),
                            rs.getBoolean("otorga_diploma")
                    );
                }
                else {
                    curso = new CursoLibre(
                            codigo,
                            duracion,
                            cupoMaximo,
                            rs.getInt("inscritos")
                    );
                }
                curso.setId(id);
                lista.add(curso);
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
