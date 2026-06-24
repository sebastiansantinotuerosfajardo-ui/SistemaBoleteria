
package interfaces;

import modelos.Resultado;
import modelos.Zona;

public interface ZonaInterface {
    Resultado<Zona> registrar(Zona model);
    Resultado<Zona> listar();
    Resultado<Zona> actualizar(Zona model);
    Resultado<Zona> eliminar(int localId, int id);
}