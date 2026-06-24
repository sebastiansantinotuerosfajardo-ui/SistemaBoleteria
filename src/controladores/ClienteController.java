
package controladores;

import dao.ClienteDAO;
import interfaces.ClienteInterface;
import modelos.Cliente;
import modelos.Resultado;

public class ClienteController {
    
    private final ClienteInterface dao = new ClienteDAO();

    public Resultado<Cliente> registrar(Cliente model) {
        return dao.registrar(model);
    }

    public Resultado<Cliente> listar() {
        return dao.listar();
    }
    
    public Resultado<Cliente> actualizar(Cliente model) {
        return dao.actualizar(model);
    }
    
    public Resultado<Cliente> eliminar(int id) {
        return dao.eliminar(id);
    }
    
    public Resultado<Cliente> buscarPorDocumento(String numeroDocumento) {
        return dao.buscarPorDocumento(numeroDocumento);
    }
}
