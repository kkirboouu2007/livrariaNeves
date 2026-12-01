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
    private String telefone;
    private String email;
    
    // construtores
    public Editora(){}
    
    public int getId(){
        return id;
    }
    
    public String getNome(){
        return nome;
    }
    
    public String getTelefone(){
        return telefone;
    }
    
    public String getEmail(){
        return email;
    }
    
    public void setId(int id){
        this.id = id;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setTelefone(String telefone){
        this.telefone = telefone;
    }
    
    public void setEmail(String email){
        this.email = email;
    }
}
