
package interfaces;

import modelos.Entrada;
import modelos.Resultado;

public interface EntradaInterface {
    Resultado<Entrada> registrar(Entrada model);
    Resultado<Entrada> listar();
}
