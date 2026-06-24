
package interfaces;

import modelos.Empresa;
import modelos.Resultado;

public interface EmpresaInterface {
    Resultado<Empresa> registrar(Empresa model);
    Resultado<Empresa> listar();
    Resultado<Empresa> actualizar(Empresa model);
    Resultado<Empresa> eliminar(int id);
    Resultado<Empresa> buscarPorRUC(String ruc);
    Resultado<Empresa> buscarPorRazonSocial(String razonSocial);
}