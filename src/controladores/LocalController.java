
package controladores;

import dao.LocalDAO;
import interfaces.LocalInterface;
import modelos.Local;
import modelos.Resultado;

public class LocalController {
    private final LocalInterface dao = new LocalDAO();

    public Resultado<Local> registrar(Local model) {
        return dao.registrar(model);
    }

    public Resultado<Local> listar() {
        return dao.listar();
    }
    
    public Resultado<Local> actualizar(Local model) {
        return dao.actualizar(model);
    }
    
    public Resultado<Local> eliminar(int id) {
        return dao.eliminar(id);
    }
    
    public Resultado<Local> listarPorDistrito(int distritoId) {
        return dao.listarPorDistrito(distritoId);
    }
    
    public Resultado<Local> listarPorNombre(String nombre) {
        return dao.listarPorNombre(nombre);
    }
}
