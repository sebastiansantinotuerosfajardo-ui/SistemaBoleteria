
package dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import src.SQLServerConnection;
import interfaces.PagoInterface;
import modelos.Pago;
import modelos.Resultado;

public class PagoDAO extends DAOBase implements PagoInterface{
    
    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<Pago> registrar(Pago model) {
        Resultado<Pago> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
            CallableStatement st = cn.prepareCall("{call sp_insertar_pago(?, ?, ?, ?, ?, ?, ?)}")) {

            st.setInt(1, model.getVenta_id());
            st.setInt(2, model.getMetodo_id());
            st.setBigDecimal(3, model.getMonto());
            st.setTimestamp(4, Timestamp.valueOf(model.getFecha()));
            st.setString(5, model.getEstado());
            st.setString(6, model.getObservacion());
            st.registerOutParameter(7, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(7);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al registrar pago -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }

    @Override
    public Resultado<Pago> listar() {
        Resultado<Pago> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_pago()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<Pago> lista = new ArrayList<>();

                while (rs.next()) {
                    Pago pago = new Pago();
                    pago.setVenta_id(rs.getInt("venta_id"));
                    pago.setMetodo_id(rs.getInt("metodo_id"));
                    pago.setMonto(rs.getBigDecimal("monto"));
                    
                    Timestamp fechaTimestamp = rs.getTimestamp("fecha");
                    if (fechaTimestamp != null) {
                        pago.setFecha(fechaTimestamp.toLocalDateTime());
                    }
                    
                    pago.setEstado(rs.getString("estado"));
                    pago.setObservacion(rs.getString("observacion"));
                    lista.add(pago);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar pagos -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }

    @Override
    public Resultado<Pago> anularPago(int ventaId, int metodoId) {
        Resultado<Pago> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_anular_pago(?, ?, ?)}")) {

            st.setInt(1, ventaId);
            st.setInt(2, metodoId);
            st.registerOutParameter(3, java.sql.Types.VARCHAR);
            st.execute();

            String mensaje = st.getString(3);
            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al anular pago -> " + e.getMessage());
        }

        res.setError(error);
        if (mensaje_error != null && !mensaje_error.isEmpty()) mostrarError(mensaje_error);
        return res;
    }
    
}
