
package controladores;

import interfaces.PagoInterface;
import dao.PagoDAO;
import modelos.Pago;
import modelos.Resultado;

public class PagoController {
    
    private final PagoInterface dao = new PagoDAO();

    public Resultado<Pago> registrar(Pago model) {
        return dao.registrar(model);
    }

    public Resultado<Pago> listar() {
        return dao.listar();
    }
    
    public Resultado<Pago> anularPago(int ventaId, int metodoId) {
        return dao.anularPago(ventaId, metodoId);
    }
}
