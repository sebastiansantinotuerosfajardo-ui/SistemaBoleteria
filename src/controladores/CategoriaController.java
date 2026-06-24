package controladores;

import dao.CategoriaDAO;
import interfaces.CategoriaInterface;
import modelos.Categoria;
import modelos.Resultado;

public class CategoriaController {
    private final CategoriaInterface dao = new CategoriaDAO();
    
    public Resultado<Categoria> registrar(Categoria model) {
        return dao.registrar(model);
    }
    
    public Resultado<Categoria> listar(){
        return dao.listar();
    }
    
    public Resultado<Categoria> actualizar(Categoria model) {
        return dao.actualizar(model);
    }
    
    public Resultado<Categoria> eliminar(int id) {
        return dao.eliminar(id);
    }
}