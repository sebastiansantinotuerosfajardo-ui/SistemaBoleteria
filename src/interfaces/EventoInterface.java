
package interfaces;

import modelos.Evento;
import modelos.Resultado;

public interface EventoInterface {
    Resultado<Evento> registrar(Evento model);
    Resultado<Evento> listar();
    Resultado<Evento> actualizar(Evento model);
    Resultado<Evento> eliminar(int id);
    Resultado<Evento> actualizarEstado(int id, String estado);
    Resultado<Evento> listarPorNombre(String nombre);
    Resultado<Evento> buscarPorId(int id);
}
