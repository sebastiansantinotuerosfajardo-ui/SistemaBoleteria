
package dao;

import interfaces.ParticipanteInterface;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import modelos.Participante;
import modelos.Resultado;
import src.SQLServerConnection;

public class ParticipanteDAO extends DAOBase implements ParticipanteInterface {

    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<Participante> registrar(Participante model) {
        Resultado<Participante> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        if (model.getNombre() == null || model.getNombre().trim().isEmpty()) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Debe ingresar un nombre.");
        } else if (!model.getNombre().matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]{2,50}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "El nombre solo puede contener letras y espacios.");
        }

        if (model.getGenero_id() <= 0) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Debe seleccionar un género válido.");
        }

        if (!error) {
            try (Connection cn = sqlserverCn.getConnection();
                 CallableStatement st = cn.prepareCall("{call sp_insertar_participante(?, ?, ?)}")) {

                st.setString(1, model.getNombre());
                st.setInt(2, model.getGenero_id());
                st.registerOutParameter(3, Types.VARCHAR);

                st.execute();
                String mensaje = st.getString(3);

                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }

            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al registrar participante -> " + e.getMessage());
            }
        }

        res.setError(error);
        res.setDato(model);

        if (mensaje_error != null && !mensaje_error.isEmpty()) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Participante> listar() {
        Resultado<Participante> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_participante()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<Participante> lista = new ArrayList<>();

                while (rs.next()) {
                    Participante part = new Participante();
                    part.setId(rs.getInt("id"));
                    part.setNombre(rs.getString("nombre"));
                    part.setGenero_id(rs.getInt("genero_id"));
                    lista.add(part);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar participantes -> " + e.getMessage());
        }

        res.setError(error);
        if (mensaje_error != null && !mensaje_error.isEmpty()) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Participante> actualizar(Participante model) {
        Resultado<Participante> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        if (model.getNombre() == null || model.getNombre().trim().isEmpty()) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Debe ingresar un nombre.");
        } else if (!model.getNombre().matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]{2,100}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "El nombre solo puede contener letras y espacios.");
        }

        if (model.getGenero_id() <= 0) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Debe seleccionar un género válido.");
        }

        if (!error) {
            try (Connection cn = sqlserverCn.getConnection();
                 CallableStatement st = cn.prepareCall("{call sp_actualizar_participante(?, ?, ?, ?)}")) {

                st.setInt(1, model.getId());
                st.setString(2, model.getNombre());
                st.setInt(3, model.getGenero_id());
                st.registerOutParameter(4, Types.VARCHAR);

                st.execute();

                String mensaje = st.getString(4);
                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }

            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al actualizar participante -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && !mensaje_error.isEmpty()) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Participante> eliminar(int id) {
      Resultado<Participante> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_eliminar_participante(?, ?)}")) {

            st.setInt(1, id);
            st.registerOutParameter(2, Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(2);
            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al eliminar participante -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && !mensaje_error.isEmpty()) {
            mostrarError(mensaje_error);
        }

        return res;
    }
}

