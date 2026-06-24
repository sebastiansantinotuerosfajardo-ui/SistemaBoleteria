
package interfaces;

import modelos.Pago;
import modelos.Resultado;

public interface PagoInterface {
    Resultado<Pago> registrar(Pago model);
    Resultado<Pago> listar();
    Resultado<Pago> anularPago(int ventaId, int metodoId);
}
