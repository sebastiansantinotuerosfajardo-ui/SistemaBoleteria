
package interfaces;

import modelos.Resultado;
import modelos.MetodoPago;

public interface MetodoPagoInterface {
    Resultado<MetodoPago> registrar(MetodoPago model);
    Resultado<MetodoPago> listar();
    Resultado<MetodoPago> actualizar(MetodoPago model);
    Resultado<MetodoPago> eliminar(int id);
}