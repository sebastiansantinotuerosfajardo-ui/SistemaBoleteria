
package controladores;

import interfaces.EntradaInterface;
import dao.EntradaDAO;
import modelos.Entrada;
import modelos.Resultado;

public class EntradaController {
    private final EntradaInterface dao = new EntradaDAO();

    public Resultado<Entrada> registrar(Entrada model) {
        return dao.registrar(model);
    }

    public Resultado<Entrada> listar() {
        return dao.listar();
    }
}
