
package dao;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.sql.Timestamp;
import interfaces.EventoInterface;
import modelos.Evento;
import modelos.Resultado;
import src.SQLServerConnection;

public class EventoDAO extends DAOBase implements EventoInterface{
    
    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<Evento> registrar(Evento model) {
        Resultado<Evento> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_insertar_evento(?, ?, ?, ?, ?, ?, ?, ?)}")) {

            st.setString(1, model.getNombre());
            st.setString(2, model.getDescripcion());
            st.setTimestamp(3, Timestamp.valueOf(model.getFecha()));
            st.setInt(4, model.getEntradas_totales());
            st.setInt(5, model.getEntradas_disponibles());
            st.setString(6, model.getEstado());
            st.setInt(7, model.getLocal_id());
            st.registerOutParameter(8, Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(8);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al registrar evento -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Evento> listar() {
        Resultado<Evento> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_evento()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<Evento> lista = new ArrayList<>();

                while (rs.next()) {
                    Evento evento = new Evento();
                    evento.setId(rs.getInt("id"));
                    evento.setNombre(rs.getString("nombre"));
                    evento.setDescripcion(rs.getString("descripcion"));
                    
                    Timestamp fechaTimestamp = rs.getTimestamp("fecha");
                    if (fechaTimestamp != null) {
                        evento.setFecha(fechaTimestamp.toLocalDateTime());
                    }
                    
                    evento.setEntradas_totales(rs.getInt("entradas_totales"));
                    evento.setEntradas_disponibles(rs.getInt("entradas_disponibles"));
                    evento.setEstado(rs.getString("estado"));
                    evento.setLocal_id(rs.getInt("local_id"));
                    lista.add(evento);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar eventos -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Evento> actualizar(Evento model) {
        Resultado<Evento> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_actualizar_evento(?, ?, ?, ?, ?, ?, ?, ?, ?)}")) {

            st.setInt(1, model.getId());
            st.setString(2, model.getNombre());
            st.setString(3, model.getDescripcion());
            st.setTimestamp(4, Timestamp.valueOf(model.getFecha()));
            st.setInt(5, model.getEntradas_totales());
            st.setInt(6, model.getEntradas_disponibles());
            st.setString(7, model.getEstado());
            st.setInt(8, model.getLocal_id());
            st.registerOutParameter(9, Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(9);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al actualizar evento -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Evento> eliminar(int id) {
        Resultado<Evento> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_eliminar_evento(?, ?)}")) {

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
            mensaje_error = agregarError(mensaje_error, "Error al eliminar evento -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Evento> actualizarEstado(int id, String estado) {
        Resultado<Evento> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_actualizar_estado_evento(?, ?, ?)}")) {

            st.setInt(1, id);
            st.setString(2, estado);
            st.registerOutParameter(3, Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(3);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al actualizar estado del evento -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Evento> listarPorNombre(String nombre) {
        Resultado<Evento> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_eventos_por_nombre(?)}")) {

            st.setString(1, nombre);
            
            try (ResultSet rs = st.executeQuery()) {
                List<Evento> lista = new ArrayList<>();

                while (rs.next()) {
                    Evento evento = new Evento();
                    evento.setId(rs.getInt("id"));
                    evento.setNombre(rs.getString("nombre"));
                    evento.setDescripcion(rs.getString("descripcion"));
                    
                    Timestamp fechaTimestamp = rs.getTimestamp("fecha");
                    if (fechaTimestamp != null) {
                        evento.setFecha(fechaTimestamp.toLocalDateTime());
                    }
                    
                    evento.setEntradas_totales(rs.getInt("entradas_totales"));
                    evento.setEntradas_disponibles(rs.getInt("entradas_disponibles"));
                    evento.setEstado(rs.getString("estado"));
                    evento.setLocal_id(rs.getInt("local_id"));
                    lista.add(evento);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar eventos por nombre -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Evento> buscarPorId(int id) {
        Resultado<Evento> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_buscar_evento_por_id(?)}")) {

            st.setInt(1, id);
            
            try (ResultSet rs = st.executeQuery()) {
                List<Evento> lista = new ArrayList<>();

                while (rs.next()) {
                    Evento evento = new Evento();
                    evento.setId(rs.getInt("id"));
                    evento.setNombre(rs.getString("nombre"));
                    evento.setDescripcion(rs.getString("descripcion"));
                    
                    Timestamp fechaTimestamp = rs.getTimestamp("fecha");
                    if (fechaTimestamp != null) {
                        evento.setFecha(fechaTimestamp.toLocalDateTime());
                    }
                    
                    evento.setEntradas_totales(rs.getInt("entradas_totales"));
                    evento.setEntradas_disponibles(rs.getInt("entradas_disponibles"));
                    evento.setEstado(rs.getString("estado"));
                    evento.setLocal_id(rs.getInt("local_id"));
                    lista.add(evento);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al buscar evento por ID -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
} 
