
package dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import modelos.MetodoPago;
import modelos.Resultado;
import src.SQLServerConnection;
import interfaces.MetodoPagoInterface;

public class MetodoPagoDAO extends DAOBase implements MetodoPagoInterface {

    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<MetodoPago> registrar(MetodoPago model) {
        Resultado<MetodoPago> res = new Resultado<>();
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
                 CallableStatement st = cn.prepareCall("{call sp_insertar_metodopago(?, ?)}")) {

                st.setString(1, model.getDescripcion());
                st.registerOutParameter(2, Types.VARCHAR);

                st.execute();

                String mensaje = st.getString(2);
                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }

            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al registrar método de pago -> " + e.getMessage());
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
    public Resultado<MetodoPago> listar() {
        Resultado<MetodoPago> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_metodopago()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<MetodoPago> lista = new ArrayList<>();

                while (rs.next()) {
                    MetodoPago metodo = new MetodoPago();
                    metodo.setId(rs.getInt("id"));
                    metodo.setDescripcion(rs.getString("descripcion"));
                    lista.add(metodo);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar métodos de pago -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && !mensaje_error.isEmpty()) {
            mostrarError(mensaje_error);
        }

        return res;
        
        
    }

    @Override
    public Resultado<MetodoPago> actualizar(MetodoPago model) {
        Resultado<MetodoPago> res = new Resultado<>();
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
                 CallableStatement st = cn.prepareCall("{call sp_actualizar_metodopago(?, ?, ?)}")) {

                st.setInt(1, model.getId());
                st.setString(2, model.getDescripcion());
                st.registerOutParameter(3, Types.VARCHAR);

                st.execute();

                String mensaje = st.getString(3);
                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }

            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al actualizar método de pago -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && !mensaje_error.isEmpty()) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<MetodoPago> eliminar(int id) {
        Resultado<MetodoPago> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_eliminar_metodopago(?, ?)}")) {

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
            mensaje_error = agregarError(mensaje_error, "Error al eliminar método de pago -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && !mensaje_error.isEmpty()) {
            mostrarError(mensaje_error);
        }

        return res;
    }
}

 
