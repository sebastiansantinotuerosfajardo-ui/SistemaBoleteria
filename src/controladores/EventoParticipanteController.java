
package controladores;

import interfaces.EventoParticipanteInterface;
import dao.EventoParticipanteDAO;
import modelos.EventoParticipante;
import modelos.Resultado;

public class EventoParticipanteController {
    
    private final EventoParticipanteInterface dao = new EventoParticipanteDAO();

    public Resultado<EventoParticipante> registrar(EventoParticipante model) {
        return dao.registrar(model);
    }

    public Resultado<EventoParticipante> listar() {
        return dao.listar();
    }
    
    public Resultado<EventoParticipante> eliminar(int eventoId, int participanteId) {
        return dao.eliminar(eventoId, participanteId);
    }
}
