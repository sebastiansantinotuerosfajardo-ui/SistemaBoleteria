
package dao;

import interfaces.AuspicioInterface;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelos.Auspicio;
import modelos.Resultado;
import src.SQLServerConnection;

public class AuspicioDAO extends DAOBase implements AuspicioInterface{
    
    SQLServerConnection sqlserverCn = new SQLServerConnection();
    
    @Override
    public Resultado<Auspicio> registrar(Auspicio model) {
        Resultado<Auspicio> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_insertar_auspicio(?, ?, ?, ?)}")) {

            st.setInt(1, model.getCantidad());
            st.setInt(2, model.getEmpresa_id());
            st.setInt(3, model.getEvento_id());
            st.registerOutParameter(4, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(4);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al registrar auspicio -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Auspicio> listar() {
        Resultado<Auspicio> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_auspicio()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<Auspicio> lista = new ArrayList<>();

                while (rs.next()) {
                    Auspicio auspicio = new Auspicio();
                    auspicio.setId(rs.getInt("id"));
                    auspicio.setCantidad(rs.getInt("cantidad"));
                    auspicio.setEmpresa_id(rs.getInt("empresa_id"));
                    auspicio.setEvento_id(rs.getInt("evento_id"));
                    lista.add(auspicio);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar auspicios -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    
    }

    @Override
    public Resultado<Auspicio> actualizar(Auspicio model) {
        Resultado<Auspicio> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_actualizar_auspicio(?, ?, ?, ?, ?)}")) {

            st.setInt(1, model.getId());
            st.setInt(2, model.getCantidad());
            st.setInt(3, model.getEmpresa_id());
            st.setInt(4, model.getEvento_id());
            st.registerOutParameter(5, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(5);
            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al actualizar auspicio -> " + e.getMessage());
        }

        res.setError(error);
        if (mensaje_error != null && !mensaje_error.isEmpty()) mostrarError(mensaje_error);
        return res;
    }

    @Override
    public Resultado<Auspicio> eliminar(int id) {
        Resultado<Auspicio> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_eliminar_auspicio(?, ?)}")) {

            st.setInt(1, id);
            st.registerOutParameter(2, java.sql.Types.VARCHAR);
            st.execute();

            String mensaje = st.getString(2);
            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al eliminar auspicio -> " + e.getMessage());
        }

        res.setError(error);
        if (mensaje_error != null && !mensaje_error.isEmpty()) mostrarError(mensaje_error);
        return res;
    }
    
}
