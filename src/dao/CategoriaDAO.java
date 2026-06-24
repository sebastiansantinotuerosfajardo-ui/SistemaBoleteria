package dao;

import interfaces.CategoriaInterface;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelos.Categoria;
import modelos.Resultado;
import src.SQLServerConnection;

public class CategoriaDAO extends DAOBase implements CategoriaInterface {
    
    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<Categoria> registrar(Categoria model) {
        Resultado<Categoria> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_insertar_categoria(?, ?)}")) {

            st.setString(1, model.getDescripcion());
            st.registerOutParameter(2, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(2);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al registrar categoria -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Categoria> listar() {
        Resultado<Categoria> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_categoria()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<Categoria> lista = new ArrayList<>();

                while (rs.next()) {
                    Categoria cat = new Categoria();
                    cat.setId(rs.getInt("id"));
                    cat.setDescripcion(rs.getString("descripcion"));
                    lista.add(cat);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar categorias -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Categoria> actualizar(Categoria model) {
        Resultado<Categoria> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_actualizar_categoria(?, ?, ?)}")) {

            st.setInt(1, model.getId());
            st.setString(2, model.getDescripcion());
            st.registerOutParameter(3, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(3);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al actualizar categoria -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Categoria> eliminar(int id) {
        Resultado<Categoria> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_eliminar_categoria(?, ?)}")) {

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
            mensaje_error = agregarError(mensaje_error, "Error al eliminar categoria -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
}