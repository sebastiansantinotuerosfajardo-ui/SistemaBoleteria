
package dao;

import interfaces.EntradaInterface;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelos.Entrada;
import modelos.Resultado;
import src.SQLServerConnection;

public class EntradaDAO extends DAOBase implements EntradaInterface{
    
    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<Entrada> registrar(Entrada model) {
        Resultado<Entrada> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
            // FIX: era (?, ?, ?, ?, ?, ?, ?) — faltaba el 8vo ? para el OUTPUT
            CallableStatement st = cn.prepareCall("{call sp_insertar_entrada(?, ?, ?, ?, ?, ?, ?, ?)}")) {

            st.setString(1, model.getCodigo());
            st.setBigDecimal(2, model.getPrecio());
            st.setInt(3, model.getEvento_id());
            st.setInt(4, model.getTipo_id());
            st.setInt(5, model.getLocal_id());
            st.setInt(6, model.getZona_id());
            if (model.getAuspicio_id() == 0) {
                st.setNull(7, java.sql.Types.INTEGER);
            } else {
                st.setInt(7, model.getAuspicio_id());
            }
            st.registerOutParameter(8, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(8);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al registrar entrada -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Entrada> listar() {
        Resultado<Entrada> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_entrada()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<Entrada> lista = new ArrayList<>();

                while (rs.next()) {
                    Entrada entrada = new Entrada();
                    entrada.setId(rs.getInt("id"));
                    entrada.setCodigo(rs.getString("codigo"));
                    entrada.setPrecio(rs.getBigDecimal("precio"));
                    entrada.setEvento_id(rs.getInt("evento_id"));
                    entrada.setTipo_id(rs.getInt("tipo_id"));
                    entrada.setLocal_id(rs.getInt("local_id"));
                    entrada.setZona_id(rs.getInt("zona_id"));
                    entrada.setAuspicio_id(rs.getInt("auspicio_id"));
                    lista.add(entrada);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar entradas -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;         
    }
    
}