
package controladores;

import interfaces.DistritoInterface;
import dao.DistritoDAO;
import modelos.Distrito;
import modelos.Resultado;

public class DistritoController {

    private final DistritoInterface dao = new DistritoDAO();

    public Resultado<Distrito> registrar(Distrito model) {
        return dao.registrar(model);
    }

    public Resultado<Distrito> listar() {
        return dao.listar();
    }
    
    public Resultado<Distrito> actualizar(Distrito model) {
        return dao.actualizar(model);
    }
    
    public Resultado<Distrito> eliminar(int id) {
        return dao.eliminar(id);
    }
}
