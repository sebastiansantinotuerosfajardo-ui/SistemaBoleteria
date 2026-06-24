
package dao;

import interfaces.ClienteInterface;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import modelos.Cliente;
import modelos.Resultado;
import src.SQLServerConnection;

public class ClienteDAO extends DAOBase implements ClienteInterface {

    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<Cliente> registrar(Cliente model) {
        Resultado<Cliente> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        // Validaciones
        if (!model.getNombres().matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ]{2}[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]{0,48}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Nombres no válidos");
        }
        if (!model.getApellidos().matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ]{2}[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]{0,48}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Apellidos no válidos");
        }
        if (model.getTipo_documento().equals("DNI") && !model.getNumero_documento().matches("^[0-9]{8}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "DNI no válido");
        }
        if (model.getTipo_documento().equals("RUC") && !model.getNumero_documento().matches("^10\\d{9}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "RUC no válido");
        }

        if (!error) {
            try (Connection cn = sqlserverCn.getConnection(); 
                 CallableStatement st = cn.prepareCall("{call sp_insertar_cliente(?, ?, ?, ?, ?)}")) {
                
                st.setString(1, model.getNombres());
                st.setString(2, model.getApellidos());           
                st.setString(3, model.getTipo_documento());           
                st.setString(4, model.getNumero_documento());           
                st.registerOutParameter(5, Types.VARCHAR);
                st.execute();

                String mensaje = st.getString(5);

                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }
            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al registrar cliente -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Cliente> listar() {
        Resultado<Cliente> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;
        
        try (Connection cn = sqlserverCn.getConnection(); 
             CallableStatement st = cn.prepareCall("{call sp_listar_cliente()}")) {
            
            try (ResultSet rs = st.executeQuery()) {
                List<Cliente> lista = new ArrayList<>();

                while (rs.next()) {
                    Cliente cli = new Cliente();

                    cli.setId(rs.getInt("id"));
                    cli.setNombres(rs.getString("nombres"));
                    cli.setApellidos(rs.getString("apellidos"));
                    cli.setTipo_documento(rs.getString("tipo_documento"));
                    cli.setNumero_documento(rs.getString("numero_documento"));

                    lista.add(cli);
                }

                res.setLista(lista);
            }
        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar clientes -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Cliente> actualizar(Cliente model) {
        Resultado<Cliente> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        // Validaciones
        if (!model.getNombres().matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ]{2}[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]{0,48}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Nombres no válidos");
        }
        if (!model.getApellidos().matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ]{2}[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]{0,48}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Apellidos no válidos");
        }
        if (model.getTipo_documento().equals("DNI") && !model.getNumero_documento().matches("^[0-9]{8}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "DNI no válido (8 dígitos)");
        }
        if (model.getTipo_documento().equals("RUC") && !model.getNumero_documento().matches("^10\\d{9}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "RUC no válido (debe comenzar con 10 y tener 11 dígitos)");
        }

        if (!error) {
            try (Connection cn = sqlserverCn.getConnection(); 
                 CallableStatement st = cn.prepareCall("{call sp_actualizar_cliente(?, ?, ?, ?, ?, ?)}")) {
                
                st.setInt(1, model.getId());
                st.setString(2, model.getNombres());
                st.setString(3, model.getApellidos());           
                st.setString(4, model.getTipo_documento());           
                st.setString(5, model.getNumero_documento());           
                st.registerOutParameter(6, Types.VARCHAR);
                st.execute();

                String mensaje = st.getString(6);

                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }
            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al actualizar cliente -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Cliente> eliminar(int id) {
        Resultado<Cliente> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection(); 
             CallableStatement st = cn.prepareCall("{call sp_eliminar_cliente(?, ?)}")) {
            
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
            mensaje_error = agregarError(mensaje_error, "Error al eliminar cliente -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Cliente> buscarPorDocumento(String numeroDocumento) {
        Resultado<Cliente> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection(); 
             CallableStatement st = cn.prepareCall("{call sp_buscar_cliente_por_documento(?)}")) {
            
            st.setString(1, numeroDocumento);
            
            try (ResultSet rs = st.executeQuery()) {
                List<Cliente> lista = new ArrayList<>();

                while (rs.next()) {
                    Cliente cli = new Cliente();
                    cli.setId(rs.getInt("id"));
                    cli.setNombres(rs.getString("nombres"));
                    cli.setApellidos(rs.getString("apellidos"));
                    cli.setTipo_documento(rs.getString("tipo_documento"));
                    cli.setNumero_documento(rs.getString("numero_documento"));
                    lista.add(cli);
                }

                res.setLista(lista);
            }
        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al buscar cliente por documento -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
}
