
package dao;

import interfaces.ZonaInterface;
import modelos.Resultado;
import modelos.Zona;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import src.SQLServerConnection;

public class ZonaDAO extends DAOBase implements ZonaInterface{
    
    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<Zona> registrar(Zona model) {
        Resultado<Zona> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_insertar_zona(?, ?, ?, ?)}")) {

            st.setInt(1, model.getLocal_id());
            st.setString(2, model.getNombre());
            st.setInt(3, model.getCapacidad());
            st.registerOutParameter(4, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(4);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al registrar zona -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;  
    }
        
    @Override
    public Resultado<Zona> listar() {
        Resultado<Zona> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_zona()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<Zona> lista = new ArrayList<>();

                while (rs.next()) {
                    Zona zona = new Zona();
                    zona.setLocal_id(rs.getInt("local_id"));
                    zona.setId(rs.getInt("id"));
                    zona.setNombre(rs.getString("nombre"));
                    zona.setCapacidad(rs.getInt("capacidad"));
                    // FIX BUG 4: leer local_nombre directamente del SP (ya no se hacen N consultas extra)
                    zona.setNombreLocal(rs.getString("local_nombre"));
                    lista.add(zona);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar zonas -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Zona> actualizar(Zona model) {
        Resultado<Zona> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        if (model.getNombre() == null || model.getNombre().trim().isEmpty()) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Debe ingresar un nombre.");
        } else if (!model.getNombre().matches("^[A-Za-záéíóúÁÉÍÓÚñÑ0-9\\s]{3,100}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Nombre no válido (3-100 caracteres).");
        }

        if (model.getCapacidad() <= 0) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "La capacidad debe ser mayor a 0.");
        }

        if (!error) {
            try (Connection cn = sqlserverCn.getConnection();
                 CallableStatement st = cn.prepareCall("{call sp_actualizar_zona(?, ?, ?, ?, ?)}")) {

                st.setInt(1, model.getLocal_id());
                st.setInt(2, model.getId());
                st.setString(3, model.getNombre());
                st.setInt(4, model.getCapacidad());
                st.registerOutParameter(5, java.sql.Types.VARCHAR);

                st.execute();

                String mensaje = st.getString(5);
                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }

            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al actualizar zona -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && !mensaje_error.isEmpty()) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Zona> eliminar(int localId, int id) {
        Resultado<Zona> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_eliminar_zona(?, ?, ?)}")) {

            st.setInt(1, localId);
            st.setInt(2, id);
            st.registerOutParameter(3, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(3);
            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al eliminar zona -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && !mensaje_error.isEmpty()) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
}