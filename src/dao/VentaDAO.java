
package dao;

import interfaces.VentaInterface;
import modelos.Resultado;
import modelos.Venta;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import src.SQLServerConnection;

public class VentaDAO extends DAOBase implements VentaInterface{
    
    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<Venta> registrar(Venta model) {
        Resultado<Venta> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
            CallableStatement st = cn.prepareCall("{call sp_insertar_venta(?, ?, ?, ?, ?, ?)}")) {      

            st.setTimestamp(1, Timestamp.valueOf(model.getFecha()));
            st.setString(2, model.getTipo_comprobante());
            st.setString(3, model.getNumero_comprobante());
            st.setInt(4, model.getCliente_id());
            st.setInt(5, model.getEvento_id());
            st.registerOutParameter(6, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(6);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al registrar venta -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }

    @Override
    public Resultado<Venta> listar() {
        Resultado<Venta> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_venta()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<Venta> lista = new ArrayList<>();

                while (rs.next()) {
                    Venta venta = new Venta();
                    venta.setId(rs.getInt("id"));
                    
                    Timestamp fechaTimestamp = rs.getTimestamp("fecha");
                    if (fechaTimestamp != null) {
                        venta.setFecha(fechaTimestamp.toLocalDateTime());
                    }
                    
                    venta.setTipo_comprobante(rs.getString("tipo_comprobante"));
                    venta.setNumero_comprobante(rs.getString("numero_comprobante"));
                    venta.setCliente_id(rs.getInt("cliente_id"));
                    venta.setEvento_id(rs.getInt("evento_id"));
                    lista.add(venta);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar ventas -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }

    @Override
    public Resultado<Venta> eliminar(int id) {
        Resultado<Venta> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_eliminar_venta(?, ?)}")) {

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
            mensaje_error = agregarError(mensaje_error, "Error al eliminar venta -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }

}