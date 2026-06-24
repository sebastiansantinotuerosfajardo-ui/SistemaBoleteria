
package controladores;

import interfaces.TipoEntradaInterface;
import dao.TipoEntradaDAO;
import modelos.TipoEntrada;
import modelos.Resultado;

public class TipoEntradaController {

    private final TipoEntradaInterface dao = new TipoEntradaDAO();

    public Resultado<TipoEntrada> registrar(TipoEntrada model) {
        return dao.registrar(model);
    }

    public Resultado<TipoEntrada> listar() {
        return dao.listar();
    }
    
    public Resultado<TipoEntrada> actualizar(TipoEntrada model) {
        return dao.actualizar(model);
    }

    public Resultado<TipoEntrada> eliminar(int id) {
        return dao.eliminar(id);
    }
}
