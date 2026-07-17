
package interfaces;

import modelos.Resultado;
import modelos.Venta;

public interface VentaInterface {
    Resultado<Venta> registrar(Venta model);
    Resultado<Venta> listar();

    public Resultado<Venta> eliminar(int id);
}
