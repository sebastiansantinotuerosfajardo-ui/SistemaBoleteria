
package controladores;

import interfaces.ParticipanteInterface;
import dao.ParticipanteDAO;
import modelos.Participante;
import modelos.Resultado;

public class ParticipanteController {
    
    private final ParticipanteInterface dao = new ParticipanteDAO();

    public Resultado<Participante> registrar(Participante model) {
        return dao.registrar(model);
    }

    public Resultado<Participante> listar() {
        return dao.listar();
    }
    
    public Resultado<Participante> actualizar(Participante model) {
        return dao.actualizar(model);
    }

    public Resultado<Participante> eliminar(int id) {
        return dao.eliminar(id);
    }
}