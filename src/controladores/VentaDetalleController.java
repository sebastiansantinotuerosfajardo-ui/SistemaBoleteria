
package controladores;

import interfaces.VentaDetalleInterface;
import dao.VentaDetalleDAO;
import modelos.VentaDetalle;
import modelos.Resultado;

public class VentaDetalleController {
    
    private final VentaDetalleInterface dao = new VentaDetalleDAO();

    public Resultado<VentaDetalle> registrar(VentaDetalle model) {
        return dao.registrar(model);
    }

    public Resultado<VentaDetalle> listar() {
        return dao.listar();
    }
}