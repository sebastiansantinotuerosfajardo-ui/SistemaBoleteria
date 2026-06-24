
package dao;

import interfaces.TipoEntradaInterface;
import modelos.Resultado;
import modelos.TipoEntrada;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import src.SQLServerConnection;

public class TipoEntradaDAO extends DAOBase implements TipoEntradaInterface{
    
    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<TipoEntrada> registrar(TipoEntrada model) {
        Resultado<TipoEntrada> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_insertar_tipoentrada(?, ?)}")) {

            st.setString(1, model.getDescripcion());
            st.registerOutParameter(2, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(2);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al registrar tipo entrada -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }

    @Override
    public Resultado<TipoEntrada> listar() {
        Resultado<TipoEntrada> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_tipoentrada()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<TipoEntrada> lista = new ArrayList<>();

                while (rs.next()) {
                    TipoEntrada tipoEntrada = new TipoEntrada();
                    tipoEntrada.setId(rs.getInt("id"));
                    tipoEntrada.setDescripcion(rs.getString("descripcion"));
                    lista.add(tipoEntrada);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar tipos entrada -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }

    @Override
    public Resultado<TipoEntrada> actualizar(TipoEntrada model) {
        Resultado<TipoEntrada> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        if (model.getDescripcion() == null || model.getDescripcion().trim().isEmpty()) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Debe ingresar una descripción.");
        } else if (!model.getDescripcion().matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]{3,50}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "La descripción solo puede contener letras y espacios (3-50 caracteres).");
        }

        if (!error) {
            try (Connection cn = sqlserverCn.getConnection();
                 CallableStatement st = cn.prepareCall("{call sp_actualizar_tipoentrada(?, ?, ?)}")) {

                st.setInt(1, model.getId());
                st.setString(2, model.getDescripcion());
                st.registerOutParameter(3, java.sql.Types.VARCHAR);

                st.execute();

                String mensaje = st.getString(3);
                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }

            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al actualizar tipo de entrada -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && !mensaje_error.isEmpty()) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<TipoEntrada> eliminar(int id) {
        Resultado<TipoEntrada> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_eliminar_tipoentrada(?, ?)}")) {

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
            mensaje_error = agregarError(mensaje_error, "Error al eliminar tipo de entrada -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && !mensaje_error.isEmpty()) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
}
