
package controladores;

import interfaces.EmpresaInterface;
import dao.EmpresaDAO;
import modelos.Empresa;
import modelos.Resultado;

public class EmpresaController {
    
    private final EmpresaInterface dao = new EmpresaDAO();

    public Resultado<Empresa> registrar(Empresa model) {
        return dao.registrar(model);
    }

    public Resultado<Empresa> listar() {
        return dao.listar();
    }
    
    public Resultado<Empresa> actualizar(Empresa model) {
        return dao.actualizar(model);
    }
    
    public Resultado<Empresa> eliminar(int id) {
        return dao.eliminar(id);
    }
    
    public Resultado<Empresa> buscarPorRUC(String ruc) {
        return dao.buscarPorRUC(ruc);
    }
    
    public Resultado<Empresa> buscarPorRazonSocial(String razonSocial) {
        return dao.buscarPorRazonSocial(razonSocial);
    }
}
