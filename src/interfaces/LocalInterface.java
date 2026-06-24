
package interfaces;

import modelos.Resultado;
import modelos.Local;

public interface LocalInterface {
    Resultado<Local> registrar(Local model);
    Resultado<Local> listar();
    Resultado<Local> actualizar(Local model);
    Resultado<Local> eliminar(int id);
    Resultado<Local> listarPorDistrito(int distritoId);
    Resultado<Local> listarPorNombre(String nombre);
}