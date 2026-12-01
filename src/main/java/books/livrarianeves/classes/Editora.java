package books.livrarianeves.classes;

/**
 * classe para registro
 * de informações pertinentes
 * às editoras.
 * 
 * @author gabriel
 */
public class Editora {
    // atributos
    private int id;
    private String nome;
    
    // construtores
    public Editora(){}
    
    public int getId(){
        return id;
    }
    
    public String getNome(){
        return nome;
    }
    
    public void setId(int id){
        this.id = id;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
}
