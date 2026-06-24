
package interfaces;

import modelos.Resultado;
import modelos.Distrito;

public interface DistritoInterface {
    Resultado<Distrito> registrar(Distrito model);
    Resultado<Distrito> listar();
    Resultado<Distrito> actualizar(Distrito model);
    Resultado<Distrito> eliminar(int id);
}