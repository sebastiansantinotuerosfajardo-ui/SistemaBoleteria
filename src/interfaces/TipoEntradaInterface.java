
package interfaces;

import modelos.TipoEntrada;
import modelos.Resultado;

public interface TipoEntradaInterface {
    Resultado<TipoEntrada> registrar(TipoEntrada model);
    Resultado<TipoEntrada> listar();
    Resultado<TipoEntrada> actualizar(TipoEntrada model);
    Resultado<TipoEntrada> eliminar(int id);
}