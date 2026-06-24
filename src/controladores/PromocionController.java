
package controladores;

import interfaces.PromocionInterface;
import dao.PromocionDAO;
import modelos.Promocion;
import modelos.Resultado;

public class PromocionController {

    private final PromocionInterface dao = new PromocionDAO();

    public Resultado<Promocion> registrar(Promocion model) {
        return dao.registrar(model);
    }

    public Resultado<Promocion> listar() {
        return dao.listar();
    }
    
    public Resultado<Promocion> actualizar(Promocion model) {
        return dao.actualizar(model);
    }
    
    public Resultado<Promocion> eliminar(int id) {
        return dao.eliminar(id);
    }
    
    public Resultado<Promocion> activar(int id) {
        return dao.activar(id);
    }
    
    public Resultado<Promocion> listarPorEvento(int eventoId) {
        return dao.listarPorEvento(eventoId);
    }
}
