
package interfaces;

import modelos.Resultado;
import modelos.Promocion;

public interface PromocionInterface {
    Resultado<Promocion> registrar(Promocion model);
    Resultado<Promocion> listar();
    Resultado<Promocion> actualizar(Promocion model);
    Resultado<Promocion> eliminar(int id);
    Resultado<Promocion> activar(int id);
    Resultado<Promocion> listarPorEvento(int eventoId);
}
