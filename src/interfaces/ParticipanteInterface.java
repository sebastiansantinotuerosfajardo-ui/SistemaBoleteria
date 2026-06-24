
package interfaces;

import modelos.Resultado;
import modelos.Participante;

public interface ParticipanteInterface {
    Resultado<Participante> registrar(Participante model);
    Resultado<Participante> listar();
    Resultado<Participante> actualizar(Participante model);
    Resultado<Participante> eliminar(int id);
}
