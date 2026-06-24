
package interfaces;

import modelos.Resultado;
import modelos.Cliente;

public interface ClienteInterface {
    Resultado<Cliente> registrar(Cliente model);
    Resultado<Cliente> listar();
    Resultado<Cliente> actualizar(Cliente model);
    Resultado<Cliente> eliminar(int id);
    Resultado<Cliente> buscarPorDocumento(String numeroDocumento);
}