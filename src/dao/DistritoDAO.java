
package dao;

import interfaces.DistritoInterface;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import modelos.Distrito;
import modelos.Resultado;
import src.SQLServerConnection;

public class DistritoDAO extends DAOBase implements DistritoInterface {

    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<Distrito> registrar(Distrito model) {
        Resultado<Distrito> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        // Validación
        if (!model.getNombre().matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]{3,60}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Solo valores alfabéticos. Mín: 3. Máx: 60");
        }

        if (!error) {
            try (Connection cn = sqlserverCn.getConnection(); 
                 CallableStatement st = cn.prepareCall("{call sp_insertar_distrito(?, ?)}")) {
                
                st.setString(1, model.getNombre());           
                st.registerOutParameter(2, Types.VARCHAR);
                st.execute();

                String mensaje = st.getString(2);

                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }
            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al registrar distrito -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Distrito> listar() {
        Resultado<Distrito> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection(); 
             CallableStatement st = cn.prepareCall("{call sp_listar_distrito()}")) {
            
            try (ResultSet rs = st.executeQuery()) {
                List<Distrito> lista = new ArrayList<>();

                while (rs.next()) {
                    Distrito dis = new Distrito();
                    dis.setId(rs.getInt("id"));
                    dis.setNombre(rs.getString("nombre"));
                    lista.add(dis);
                }

                res.setLista(lista);
            }
        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar distritos -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Distrito> actualizar(Distrito model) {
        Resultado<Distrito> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        // Validación
        if (!model.getNombre().matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]{3,60}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Solo valores alfabéticos. Mín: 3. Máx: 60");
        }

        if (!error) {
            try (Connection cn = sqlserverCn.getConnection(); 
                 CallableStatement st = cn.prepareCall("{call sp_actualizar_distrito(?, ?, ?)}")) {
                
                st.setInt(1, model.getId());
                st.setString(2, model.getNombre());           
                st.registerOutParameter(3, Types.VARCHAR);
                st.execute();

                String mensaje = st.getString(3);

                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }
            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al actualizar distrito -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Distrito> eliminar(int id) {
        Resultado<Distrito> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection(); 
             CallableStatement st = cn.prepareCall("{call sp_eliminar_distrito(?, ?)}")) {
            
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
            mensaje_error = agregarError(mensaje_error, "Error al eliminar distrito -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
}
