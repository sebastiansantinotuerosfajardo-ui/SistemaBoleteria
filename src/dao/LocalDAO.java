
package dao;

import interfaces.LocalInterface;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import modelos.Local;
import modelos.Resultado;
import src.SQLServerConnection;

public class LocalDAO extends DAOBase implements LocalInterface {

    SQLServerConnection sqlserverCn = new SQLServerConnection();
    
    @Override
    public Resultado<Local> registrar(Local model) {
        Resultado<Local> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        if (!model.getNombre().matches( "^[A-Za-zÁÉÍÓÚáéíóúÑñ0-9\\s\\.\\-]{5,100}$" )) { 
            error = true;
            mensaje_error = agregarError(mensaje_error, "Nombre no válido (5-100 caracteres)"); 
        } 

        if (!model.getDireccion().matches( "^[A-Za-zÁÉÍÓÚáéíóúÑñ0-9\\s\\.\\-]{5,100}$" )) { 
            error = true;
            mensaje_error = agregarError(mensaje_error, "Dirección no válida (5-100 caracteres)"); 
        } 
        if (Objects.isNull(model.getCapacidad()) || model.getCapacidad() < 100) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Capacidad mínima: 100");
        }
        if (Objects.isNull(model.getAsientos()) || model.getAsientos() < 50) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Asientos mínimos: 50");
        }
        if (model.getAsientos() > model.getCapacidad()) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Los asientos no pueden superar la capacidad");
        }
        if (Objects.isNull(model.getDistrito_id()) || model.getDistrito_id() <= 0) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Distrito no válido");
        }

        if (!error) {
            try (Connection cn = sqlserverCn.getConnection(); 
                    CallableStatement st = cn.prepareCall("{call sp_insertar_local(?, ?, ?, ?, ?, ?)}")) {
                st.setString(1, model.getNombre());
                st.setString(2, model.getDireccion());
                st.setInt(3, model.getCapacidad());
                st.setInt(4, model.getAsientos());
                st.setInt(5, model.getDistrito_id());
                st.registerOutParameter(6, Types.VARCHAR);
                st.execute();

                String mensaje = st.getString(6);

                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }
            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al registrar local -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Local> listar() {
        Resultado<Local> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection(); 
                CallableStatement st = cn.prepareCall("{call sp_listar_local()}")) {
            try (ResultSet rs = st.executeQuery()) {
                List<Local> lista = new ArrayList<>();

                while (rs.next()) {
                    Local loc = new Local();
                    loc.setId(rs.getInt("id"));
                    loc.setNombre(rs.getString("nombre"));
                    loc.setDireccion(rs.getString("direccion"));
                    loc.setCapacidad(rs.getInt("capacidad"));
                    loc.setAsientos(rs.getInt("asientos"));
                    loc.setDistrito_id(rs.getInt("distrito_id"));
                    loc.setDistrito(rs.getString("distrito"));
                    lista.add(loc);
                }

                res.setLista(lista);
            }
        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar locales -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Local> actualizar(Local model) {
        Resultado<Local> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        if (!model.getNombre().matches( "^[A-Za-zÁÉÍÓÚáéíóúÑñ0-9\\s\\.\\-]{5,100}$" )) { 
            error = true;
            mensaje_error = agregarError(mensaje_error, "Nombre no válido (5-100 caracteres)"); 
        } 

        if (!model.getDireccion().matches( "^[A-Za-zÁÉÍÓÚáéíóúÑñ0-9\\s\\.\\-]{5,100}$" )) { 
            error = true;
            mensaje_error = agregarError(mensaje_error, "Dirección no válida (5-100 caracteres)"); 
        } 
        if (Objects.isNull(model.getCapacidad()) || model.getCapacidad() < 100) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Capacidad mínima: 100");
        }
        if (Objects.isNull(model.getAsientos()) || model.getAsientos() < 50) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Asientos mínimos: 50");
        }
        if (model.getAsientos() > model.getCapacidad()) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Los asientos no pueden superar la capacidad");
        }
        if (Objects.isNull(model.getDistrito_id()) || model.getDistrito_id() <= 0) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Distrito no válido");
        }

        if (!error) {
            try (Connection cn = sqlserverCn.getConnection(); 
                    CallableStatement st = cn.prepareCall("{call sp_actualizar_local(?, ?, ?, ?, ?, ?, ?)}")) {
                st.setInt(1, model.getId());
                st.setString(2, model.getNombre());
                st.setString(3, model.getDireccion());
                st.setInt(4, model.getCapacidad());
                st.setInt(5, model.getAsientos());
                st.setInt(6, model.getDistrito_id());
                st.registerOutParameter(7, Types.VARCHAR);
                st.execute();

                String mensaje = st.getString(7);

                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }
            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al actualizar local -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Local> eliminar(int id) {
        Resultado<Local> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection(); 
                CallableStatement st = cn.prepareCall("{call sp_eliminar_local(?, ?)}")) {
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
            mensaje_error = agregarError(mensaje_error, "Error al eliminar local -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Local> listarPorDistrito(int distritoId) {
        Resultado<Local> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection(); 
                CallableStatement st = cn.prepareCall("{call sp_listar_locales_por_distrito(?)}")) {
            st.setInt(1, distritoId);
            
            try (ResultSet rs = st.executeQuery()) {
                List<Local> lista = new ArrayList<>();

                while (rs.next()) {
                    Local loc = new Local();
                    loc.setId(rs.getInt("id"));
                    loc.setNombre(rs.getString("nombre"));
                    loc.setDireccion(rs.getString("direccion"));
                    loc.setCapacidad(rs.getInt("capacidad"));
                    loc.setAsientos(rs.getInt("asientos"));
                    loc.setDistrito_id(rs.getInt("distrito_id"));
                    loc.setDistrito(rs.getString("distrito"));
                    lista.add(loc);
                }

                res.setLista(lista);
            }
        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar locales por distrito -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Local> listarPorNombre(String nombre) {
        Resultado<Local> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection(); 
                CallableStatement st = cn.prepareCall("{call sp_listar_locales_por_nombre(?)}")) {
            st.setString(1, nombre);
            
            try (ResultSet rs = st.executeQuery()) {
                List<Local> lista = new ArrayList<>();

                while (rs.next()) {
                    Local loc = new Local();
                    loc.setId(rs.getInt("id"));
                    loc.setNombre(rs.getString("nombre"));
                    loc.setDireccion(rs.getString("direccion"));
                    loc.setCapacidad(rs.getInt("capacidad"));
                    loc.setAsientos(rs.getInt("asientos"));
                    loc.setDistrito_id(rs.getInt("distrito_id"));
                    loc.setDistrito(rs.getString("distrito"));
                    lista.add(loc);
                }

                res.setLista(lista);
            }
        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar locales por nombre -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
}
