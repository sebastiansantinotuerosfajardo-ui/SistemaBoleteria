
package controladores;

import interfaces.AuspicioInterface;
import dao.AuspicioDAO;
import modelos.Auspicio;
import modelos.Resultado;

public class AuspicioController {
    private final AuspicioInterface dao = new AuspicioDAO();

    public Resultado<Auspicio> registrar(Auspicio model) {
        return dao.registrar(model);
    }

    public Resultado<Auspicio> listar() {
        return dao.listar();
    }
    
    public Resultado<Auspicio> actualizar(Auspicio model) {
        return dao.actualizar(model);
    }

    public Resultado<Auspicio> eliminar(int id) {
        return dao.eliminar(id);
    }
}
