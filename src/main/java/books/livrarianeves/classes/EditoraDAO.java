package books.livrarianeves.classes;

/**
 * Classe para manipulação
 * de dados pertinentes
 * às editoras.
 * @author gabriel
 */

import java.util.ArrayList;
import java.util.List;

public class EditoraDAO {
    private static final List<Editora> listaEditoras = new ArrayList<>();
    
    public static List<Editora> Listar(){
        return listaEditoras;
    }
    
    public static void Adicionar(Editora editora) {
        listaEditoras.add(editora);
    }
}
