
package dao;

import interfaces.EventoParticipanteInterface;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelos.EventoParticipante;
import modelos.Resultado;
import src.SQLServerConnection;

public class EventoParticipanteDAO extends DAOBase implements EventoParticipanteInterface{
    
    SQLServerConnection sqlserverCn = new SQLServerConnection();

    @Override
    public Resultado<EventoParticipante> registrar(EventoParticipante model) {
        Resultado<EventoParticipante> res = new Resultado<>();

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_insertar_evento_participante(?, ?)}")) {

            st.setInt(1, model.getEvento_id());
            st.setInt(2, model.getParticipante_id());

            st.execute();
            res.setError(false);

        } catch (SQLException e) {
            res.setError(true);
            mostrarError("Error al registrar evento-participante -> " + e.getMessage());
        }

        return res;    
    }

    @Override
    public Resultado<EventoParticipante> listar() {
        Resultado<EventoParticipante> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_listar_eventoparticipante()}")) {

            try (ResultSet rs = st.executeQuery()) {
                List<EventoParticipante> lista = new ArrayList<>();

                while (rs.next()) {
                    EventoParticipante eventoPart = new EventoParticipante();
                    eventoPart.setEvento_id(rs.getInt("evento_id"));
                    eventoPart.setParticipante_id(rs.getInt("participante_id"));
                    lista.add(eventoPart);
                }

                res.setLista(lista);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al listar eventos participantes -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && mensaje_error.length() > 0) {
            mostrarError(mensaje_error);
        }

        return res;    
    }

    @Override
    public Resultado<EventoParticipante> eliminar(int eventoId, int participanteId) {
        Resultado<EventoParticipante> res = new Resultado<>();
        boolean error = false;
        String mensaje_error = null;

        try (Connection cn = sqlserverCn.getConnection();
             CallableStatement st = cn.prepareCall("{call sp_eliminar_evento_participante(?, ?, ?)}")) {

            st.setInt(1, eventoId);
            st.setInt(2, participanteId);
            st.registerOutParameter(3, java.sql.Types.VARCHAR);

            st.execute();

            String mensaje = st.getString(3);
            if (mensaje != null && !mensaje.isEmpty()) {
                error = true;
                mensaje_error = agregarError(mensaje_error, mensaje);
            }

        } catch (SQLException e) {
            error = true;
            mensaje_error = agregarError(mensaje_error, "Error al eliminar evento-participante -> " + e.getMessage());
        }

        res.setError(error);

        if (mensaje_error != null && !mensaje_error.isEmpty()) {
            mostrarError(mensaje_error);
        }

        return res;
    }
    
}
