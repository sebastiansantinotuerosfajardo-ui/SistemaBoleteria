
package controladores;

import interfaces.ZonaInterface;
import dao.ZonaDAO;
import modelos.Zona;
import modelos.Resultado;

public class ZonaController {
    
    private final ZonaInterface dao = new ZonaDAO();

    public Resultado<Zona> registrar(Zona model) {
        return dao.registrar(model);
    }

    public Resultado<Zona> listar() {
        return dao.listar();
    }
    
    public Resultado<Zona> actualizar(Zona model) {
        return dao.actualizar(model);
    }

    public Resultado<Zona> eliminar(int localId, int id) {
        return dao.eliminar(localId, id);
    }
}
