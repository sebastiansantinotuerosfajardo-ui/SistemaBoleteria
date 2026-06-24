
package interfaces;

import modelos.Genero;
import modelos.Resultado;

public interface GeneroInterface {
    Resultado<Genero> registrar(Genero model);
    Resultado<Genero> listar();
    Resultado<Genero> actualizar(Genero model);
    Resultado<Genero> eliminar(int id);
    Resultado<Genero> listarPorCategoria(int categoriaId);
}