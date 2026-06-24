
package interfaces;

import modelos.Resultado;
import modelos.VentaDetalle;

public interface VentaDetalleInterface {
    Resultado <VentaDetalle> registrar(VentaDetalle model);
    Resultado <VentaDetalle> listar();
}
