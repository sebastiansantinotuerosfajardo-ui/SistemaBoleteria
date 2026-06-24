
package interfaces;

import modelos.EventoParticipante;
import modelos.Resultado;

public interface EventoParticipanteInterface {
    Resultado<EventoParticipante> registrar(EventoParticipante model);
    Resultado<EventoParticipante> listar();
    Resultado<EventoParticipante> eliminar(int eventoId, int participanteId);
}
