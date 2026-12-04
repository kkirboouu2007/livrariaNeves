package books.livrarianeves.classes;

import java.util.ArrayList;
import java.util.List;

/**
 * classe para manipulação
 * de dados relacionados aos funcionarios
 * (usuários do sistema).
 * @author gabriel
 */
public class FuncionariosDAO {
    private static final List<Funcionarios> listaFuncionarios = new ArrayList<>();
    
    public static List<Funcionarios> Listar(){
        return listaFuncionarios;
    }
    
    public static void Adicionar(Funcionarios funcionario) {
        listaFuncionarios.add(funcionario);
    }
}
