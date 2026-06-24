
package interfaces;

import modelos.Auspicio;
import modelos.Resultado;

public interface AuspicioInterface {
    Resultado<Auspicio> registrar(Auspicio model);
    Resultado<Auspicio> listar();
    Resultado<Auspicio> actualizar(Auspicio model);
    Resultado<Auspicio> eliminar(int id);
}
