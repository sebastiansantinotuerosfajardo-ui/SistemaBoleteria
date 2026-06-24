
package controladores;

import interfaces.GeneroInterface;
import dao.GeneroDAO;
import modelos.Genero;
import modelos.Resultado;

public class GeneroController {
    
    private final GeneroInterface dao = new GeneroDAO();

    public Resultado<Genero> registrar(Genero model) {
        return dao.registrar(model);
    }

    public Resultado<Genero> listar() {
        return dao.listar();
    }
    
    public Resultado<Genero> actualizar(Genero model) {
        return dao.actualizar(model);
    }
    
    public Resultado<Genero> eliminar(int id) {
        return dao.eliminar(id);
    }
    
    public Resultado<Genero> listarPorCategoria(int categoriaId) {
        return dao.listarPorCategoria(categoriaId);
    }
}