package dao;

import interfaces.GeneroInterface;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelos.Genero;
import modelos.Resultado;
import src.SQLServerConnection;

public class GeneroDAO extends DAOBase implements GeneroInterface {
 
    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<Genero> registrar(Genero model) {
        Resultado<Genero> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        String descripcion = model.getDescripcion();

        if (descripcion == null || !descripcion.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$")) {
            res.setError(true);
            mostrarError("La descripción solo debe contener letras y espacios.");
            return res;
        }

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_insertar_genero(?, ?, ?)}")) {

            st.setString(1, descripcion);
            st.setInt(2, model.getCategoria_id());
            st.registerOutParameter(3, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(3);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al registrar género -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }

    @Override
    public Resultado<Genero> listar() {
        Resultado<Genero> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_genero()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<Genero> lista = new ArrayList<>();

                while (rs.next()) {
                    Genero gen = new Genero();
                    gen.setId(rs.getInt("id"));
                    gen.setDescripcion(rs.getString("descripcion"));
                    gen.setCategoria_id(rs.getInt("categoria_id"));
                    lista.add(gen);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar géneros -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Genero> actualizar(Genero model) {
        Resultado<Genero> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        String descripcion = model.getDescripcion();

        if (descripcion == null || !descripcion.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$")) {
            res.setError(true);
            mostrarError("La descripción solo debe contener letras y espacios.");
            return res;
        }

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_actualizar_genero(?, ?, ?, ?)}")) {

            st.setInt(1, model.getId());
            st.setString(2, descripcion);
            st.setInt(3, model.getCategoria_id());
            st.registerOutParameter(4, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(4);

            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al actualizar género -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Genero> eliminar(int id) {
        Resultado<Genero> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_eliminar_genero(?, ?)}")) {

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
            mensaje_error = agregarError(mensaje_error, "Error al eliminar género -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
    @Override
    public Resultado<Genero> listarPorCategoria(int categoriaId) {
        Resultado<Genero> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_generos_por_categoria(?)}")) {

            st.setInt(1, categoriaId);
            
            try (ResultSet rs = st.executeQuery()) {
                List<Genero> lista = new ArrayList<>();

                while (rs.next()) {
                    Genero gen = new Genero();
                    gen.setId(rs.getInt("id"));
                    gen.setDescripcion(rs.getString("descripcion"));
                    gen.setCategoria_id(rs.getInt("categoria_id"));
                    lista.add(gen);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar géneros por categoría -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;
    }
}