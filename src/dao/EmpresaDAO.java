
package dao;

import interfaces.EmpresaInterface;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import modelos.Empresa;
import modelos.Resultado;
import src.SQLServerConnection;

public class EmpresaDAO extends DAOBase implements EmpresaInterface {

    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<Empresa> registrar(Empresa model) {
        Resultado<Empresa> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        if (!model.getRuc().matches("^20\\d{9}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "RUC no válido (debe comenzar con 20 y tener 11 dígitos)");
        }
        if (!model.getRazon_social().matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ0-9\\s\\.\\-]{10,60}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Razón social no válida (10-60 caracteres)");
        }

        if (!error) {
            try (Connection cn = sqlserverCn.getConnection(); 
                    CallableStatement st = cn.prepareCall("{call sp_insertar_empresa(?, ?, ?)}")) {
                st.setString(1, model.getRuc());
                st.setString(2, model.getRazon_social());
                st.registerOutParameter(3, Types.VARCHAR);
                st.execute();

                String mensaje = st.getString(3);

                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }
            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al registrar empresa -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Empresa> listar() {
        Resultado<Empresa> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection(); 
                CallableStatement st = cn.prepareCall("{call sp_listar_empresa()}")) {
            try (ResultSet rs = st.executeQuery()) {
                List<Empresa> lista = new ArrayList<>();

                while (rs.next()) {
                    Empresa emp = new Empresa();
                    emp.setId(rs.getInt("id"));
                    emp.setRuc(rs.getString("ruc"));
                    emp.setRazon_social(rs.getString("razon_social"));
                    lista.add(emp);
                }

                res.setLista(lista);
            }
        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar empresas -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Empresa> actualizar(Empresa model) {
        Resultado<Empresa> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        if (!model.getRuc().matches("^20\\d{9}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "RUC no válido (debe comenzar con 20 y tener 11 dígitos)");
        }
        if (!model.getRazon_social().matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ0-9\\s\\.\\-]{10,60}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Razón social no válida (10-60 caracteres)");
        }

        if (!error) {
            try (Connection cn = sqlserverCn.getConnection(); 
                    CallableStatement st = cn.prepareCall("{call sp_actualizar_empresa(?, ?, ?, ?)}")) {
                st.setInt(1, model.getId());
                st.setString(2, model.getRuc());
                st.setString(3, model.getRazon_social());
                st.registerOutParameter(4, Types.VARCHAR);
                st.execute();

                String mensaje = st.getString(4);

                if (mensaje != null && !mensaje.isEmpty()) {
                    error = true;
                    mensaje_error = agregarError(mensaje_error, mensaje);
                }
            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al actualizar empresa -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Empresa> eliminar(int id) {
        Resultado<Empresa> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection(); 
                CallableStatement st = cn.prepareCall("{call sp_eliminar_empresa(?, ?)}")) {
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
            mensaje_error = agregarError(mensaje_error, "Error al eliminar empresa -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Empresa> buscarPorRUC(String ruc) {
        Resultado<Empresa> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection(); 
                CallableStatement st = cn.prepareCall("{call sp_buscar_empresa_por_ruc(?)}")) {
            st.setString(1, ruc);
            
            try (ResultSet rs = st.executeQuery()) {
                List<Empresa> lista = new ArrayList<>();

                while (rs.next()) {
                    Empresa emp = new Empresa();
                    emp.setId(rs.getInt("id"));
                    emp.setRuc(rs.getString("ruc"));
                    emp.setRazon_social(rs.getString("razon_social"));
                    lista.add(emp);
                }

                res.setLista(lista);
            }
        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al buscar empresa por RUC -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Empresa> buscarPorRazonSocial(String razonSocial) {
        Resultado<Empresa> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection(); 
                CallableStatement st = cn.prepareCall("{call sp_buscar_empresa_por_razon_social(?)}")) {
            st.setString(1, razonSocial);
            
            try (ResultSet rs = st.executeQuery()) {
                List<Empresa> lista = new ArrayList<>();

                while (rs.next()) {
                    Empresa emp = new Empresa();
                    emp.setId(rs.getInt("id"));
                    emp.setRuc(rs.getString("ruc"));
                    emp.setRazon_social(rs.getString("razon_social"));
                    lista.add(emp);
                }

                res.setLista(lista);
            }
        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al buscar empresa por razón social -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
}
