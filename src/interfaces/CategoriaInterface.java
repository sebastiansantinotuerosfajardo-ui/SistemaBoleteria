package interfaces;

import modelos.Resultado;
import modelos.Categoria;

public interface CategoriaInterface {
    Resultado<Categoria> registrar(Categoria model);
    Resultado<Categoria> listar();
    Resultado<Categoria> actualizar(Categoria model);
    Resultado<Categoria> eliminar(int id);
}