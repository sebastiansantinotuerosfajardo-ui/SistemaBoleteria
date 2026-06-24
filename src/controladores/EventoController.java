
package controladores;

import interfaces.EventoInterface;
import dao.EventoDAO;
import modelos.Evento;
import modelos.Resultado;

public class EventoController {

    private final EventoInterface dao = new EventoDAO();

    public Resultado<Evento> registrar(Evento model) {
        return dao.registrar(model);
    }

    public Resultado<Evento> listar() {
        return dao.listar();
    }
    
    public Resultado<Evento> actualizar(Evento model) {
        return dao.actualizar(model);
    }
    
    public Resultado<Evento> eliminar(int id) {
        return dao.eliminar(id);
    }
    
    public Resultado<Evento> actualizarEstado(int id, String estado) {
        return dao.actualizarEstado(id, estado);
    }
    
    public Resultado<Evento> listarPorNombre(String nombre) {
        return dao.listarPorNombre(nombre);
    }
    
    public Resultado<Evento> buscarPorId(int id) {
        return dao.buscarPorId(id);
    }
}
