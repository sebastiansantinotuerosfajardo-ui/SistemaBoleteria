
package controladores;

import interfaces.MetodoPagoInterface;
import dao.MetodoPagoDAO;
import modelos.MetodoPago;
import modelos.Resultado;

public class MetodoPagoController {
    
    private final MetodoPagoInterface dao = new MetodoPagoDAO();

    public Resultado<MetodoPago> registrar(MetodoPago model) {
        return dao.registrar(model);
    }

    public Resultado<MetodoPago> listar() {
        return dao.listar();
    }
    
    public Resultado<MetodoPago> actualizar(MetodoPago model) {
        return dao.actualizar(model);
    }

    public Resultado<MetodoPago> eliminar(int id) {
        return dao.eliminar(id);
    }
}