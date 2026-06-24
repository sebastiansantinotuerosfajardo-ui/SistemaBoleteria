
package dao;

import interfaces.VentaDetalleInterface;
import modelos.Resultado;
import modelos.VentaDetalle;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import src.SQLServerConnection;

public class VentaDetalleDAO extends DAOBase implements VentaDetalleInterface{
    
    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<VentaDetalle> registrar(VentaDetalle model) {
        Resultado<VentaDetalle> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             // FIX: era (?, ?, ?, ?, ?) — faltaba el 6to ? para el OUTPUT
             CallableStatement st = cn.prepareCall("{call sp_insertarventa_detalle(?, ?, ?, ?, ?, ?)}")) {

            st.setInt(1, model.getVenta_id());
            st.setInt(2, model.getEntrada_id());
            st.setInt(3, model.getCantidad());
            st.setBigDecimal(4, model.getPrecio());
            st.setBigDecimal(5, model.getDescuento());
            st.registerOutParameter(6, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(6);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al registrar venta detalle -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }

    @Override
    public Resultado<VentaDetalle> listar() {
        Resultado<VentaDetalle> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_ventadetalle()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<VentaDetalle> lista = new ArrayList<>();

                while (rs.next()) {
                    VentaDetalle ventaDetalle = new VentaDetalle();
                    ventaDetalle.setVenta_id(rs.getInt("venta_id"));
                    ventaDetalle.setEntrada_id(rs.getInt("entrada_id"));
                    ventaDetalle.setCantidad(rs.getInt("cantidad"));
                    ventaDetalle.setPrecio(rs.getBigDecimal("precio"));
                    ventaDetalle.setDescuento(rs.getBigDecimal("descuento"));
                    lista.add(ventaDetalle);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar ventas detalle -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }
    
}