
package dao;

import interfaces.PromocionInterface;
import modelos.Promocion;
import modelos.Resultado;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import src.SQLServerConnection;

public class PromocionDAO extends DAOBase implements PromocionInterface{
    
    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<Promocion> registrar(Promocion model) {
        Resultado<Promocion> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        String descripcion = model.getDescripcion();
        if (descripcion == null || descripcion.trim().isEmpty() || !descripcion.matches("^[A-Za-záéíóúÁÉÍÓÚñÑ0-9\\s]{3,100}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Descripción no válida (3-100 caracteres alfanuméricos)");
        }
        
        boolean tieneImporte = model.getImporte() != null && model.getImporte().isPresent();
        boolean tienePorcentaje = model.getPorcentaje() != null && model.getPorcentaje().isPresent();
        
        if (!tieneImporte && !tienePorcentaje) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Debe ingresar un valor de descuento");
        }
        
        if (tieneImporte && tienePorcentaje) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Solo puede seleccionar importe o porcentaje, no ambos");
        }
        
        if (!error) {
            try (Connection cn = sqlserverCn.getConnection();
                 CallableStatement st = cn.prepareCall("{call sp_insertar_promocion(?, ?, ?, ?, ?)}")) {

                st.setString(1, model.getDescripcion());
                
                double valor = 0;
                String tipoDescuento = "";
                
                if (tieneImporte) {
                    valor = model.getImporte().get();
                    if (valor <= 0 || valor > 9999.99) {
                        error = true;
                        mensaje_error = agregarError(mensaje_error, "El importe debe estar entre 0.01 y 9999.99");
                    } else {
                        tipoDescuento = "Importe"; // FIX: era "IMPORTE"
                    }
                } else if (tienePorcentaje) {
                    valor = model.getPorcentaje().get();
                    if (valor <= 0 || valor > 100) {
                        error = true;
                        mensaje_error = agregarError(mensaje_error, "El porcentaje debe estar entre 0.01 y 100");
                    } else {
                        tipoDescuento = "Porcentaje"; // FIX: era "PORCENTAJE"
                    }
                }
                
                if (!error) {
                    st.setDouble(2, valor);
                    st.setString(3, tipoDescuento);
                    st.setInt(4, model.getEvento_id());
                    st.registerOutParameter(5, Types.VARCHAR);

                    st.execute();

                    String mensaje = st.getString(5);

                    if (mensaje != null && !mensaje.isEmpty()) {
                        error = true;
                        mensaje_error = agregarError(mensaje_error, mensaje);
                    }
                }

            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al registrar promoción -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }

    @Override
    public Resultado<Promocion> listar() {
        Resultado<Promocion> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_promocion()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<Promocion> lista = new ArrayList<>();

                while (rs.next()) {
                    Promocion promocion = new Promocion();
                    promocion.setId(rs.getInt("id"));
                    promocion.setDescripcion(rs.getString("descripcion"));
                    
                    String tipoDescuento = rs.getString("tipo_descuento");
                    double valor = rs.getDouble("valor");
                    
                    if ("Importe".equals(tipoDescuento)) { // FIX: era "IMPORTE"
                        promocion.setImporte(Optional.of(valor));
                        promocion.setPorcentaje(Optional.empty());
                    } else if ("Porcentaje".equals(tipoDescuento)) { // FIX: era "PORCENTAJE"
                        promocion.setPorcentaje(Optional.of(valor));
                        promocion.setImporte(Optional.empty());
                    }
                    
                    promocion.setEvento_id(rs.getInt("evento_id"));
                    lista.add(promocion);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar promociones -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }
    
    @Override
    public Resultado<Promocion> actualizar(Promocion model) {
        Resultado<Promocion> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        String descripcion = model.getDescripcion();
        if (descripcion == null || descripcion.trim().isEmpty() || !descripcion.matches("^[A-Za-záéíóúÁÉÍÓÚñÑ0-9\\s]{3,100}$")) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Descripción no válida (3-100 caracteres alfanuméricos)");
        }
        
        boolean tieneImporte = model.getImporte() != null && model.getImporte().isPresent();
        boolean tienePorcentaje = model.getPorcentaje() != null && model.getPorcentaje().isPresent();
        
        if (!tieneImporte && !tienePorcentaje) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Debe ingresar un valor de descuento");
        }
        
        if (tieneImporte && tienePorcentaje) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Solo puede seleccionar importe o porcentaje, no ambos");
        }
        
        if (!error) {
            try (Connection cn = sqlserverCn.getConnection();
                 CallableStatement st = cn.prepareCall("{call sp_actualizar_promocion(?, ?, ?, ?, ?, ?)}")) {

                st.setInt(1, model.getId());
                st.setString(2, model.getDescripcion());
                
                double valor = 0;
                String tipoDescuento = "";
                
                if (tieneImporte) {
                    valor = model.getImporte().get();
                    if (valor <= 0 || valor > 9999.99) {
                        error = true;
                        mensaje_error = agregarError(mensaje_error, "El importe debe estar entre 0.01 y 9999.99");
                    } else {
                        tipoDescuento = "Importe"; // FIX: era "IMPORTE"
                    }
                } else if (tienePorcentaje) {
                    valor = model.getPorcentaje().get();
                    if (valor <= 0 || valor > 100) {
                        error = true;
                        mensaje_error = agregarError(mensaje_error, "El porcentaje debe estar entre 0.01 y 100");
                    } else {
                        tipoDescuento = "Porcentaje"; // FIX: era "PORCENTAJE"
                    }
                }
                
                if (!error) {
                    st.setDouble(3, valor);
                    st.setString(4, tipoDescuento);
                    st.setInt(5, model.getEvento_id());
                    st.registerOutParameter(6, Types.VARCHAR);

                    st.execute();

                    String mensaje = st.getString(6);

                    if (mensaje != null && !mensaje.isEmpty()) {
                        error = true;
                        mensaje_error = agregarError(mensaje_error, mensaje);
                    }
                }

            } catch (SQLException e) {
                error = true;
                mensaje_error = agregarError(mensaje_error, "Error al actualizar promoción -> " + e.getMessage());
            }
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }
    
    @Override
    public Resultado<Promocion> eliminar(int id) {
        Resultado<Promocion> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_eliminar_promocion(?, ?)}")) {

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
            mensaje_error = agregarError(mensaje_error, "Error al eliminar promoción -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }
    
    @Override
    public Resultado<Promocion> activar(int id) {
        Resultado<Promocion> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_activar_promocion(?, ?)}")) {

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
            mensaje_error = agregarError(mensaje_error, "Error al activar promoción -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }
    
    @Override
    public Resultado<Promocion> listarPorEvento(int eventoId) {
        Resultado<Promocion> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_promociones_por_evento(?)}")) {

            st.setInt(1, eventoId);
            
            try (ResultSet rs = st.executeQuery()) {
                List<Promocion> lista = new ArrayList<>();

                while (rs.next()) {
                    Promocion promocion = new Promocion();
                    promocion.setId(rs.getInt("id"));
                    promocion.setDescripcion(rs.getString("descripcion"));
                    
                    String tipoDescuento = rs.getString("tipo_descuento");
                    double valor = rs.getDouble("valor");
                    
                    if ("Importe".equals(tipoDescuento)) { // FIX: era "IMPORTE"
                        promocion.setImporte(Optional.of(valor));
                        promocion.setPorcentaje(Optional.empty());
                    } else if ("Porcentaje".equals(tipoDescuento)) { // FIX: era "PORCENTAJE"
                        promocion.setPorcentaje(Optional.of(valor));
                        promocion.setImporte(Optional.empty());
                    }
                    
                    promocion.setEvento_id(rs.getInt("evento_id"));
                    lista.add(promocion);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar promociones por evento -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }
}