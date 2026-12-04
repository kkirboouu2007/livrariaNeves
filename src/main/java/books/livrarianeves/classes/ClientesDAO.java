package books.livrarianeves.classes;

import java.util.ArrayList;
import java.util.List;

/**
 * classe para manipulação
 * dos dados dos clientes.
 * @author gabriel
 */
public class ClientesDAO {
    private static final List<Clientes> listaClientes = new ArrayList<>();
    
    public static List<Clientes> Listar(){
        return listaClientes;
    }
    
    public static void Adicionar(Clientes cliente) {
        listaClientes.add(cliente);
    }
}
