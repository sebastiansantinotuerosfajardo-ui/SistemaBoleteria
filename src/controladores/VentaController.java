
package controladores;

import interfaces.VentaInterface;
import dao.VentaDAO;
import modelos.Venta;
import modelos.Resultado;

public class VentaController {
    
    private final VentaInterface dao = new VentaDAO();

    public Resultado<Venta> registrar(Venta model) {
        return dao.registrar(model);
    }

    public Resultado<Venta> listar() {
        return dao.listar();
    }
    
    public Resultado<Venta> eliminar(int id) {
        return dao.eliminar(id);
    }
}