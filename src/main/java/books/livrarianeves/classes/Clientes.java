package books.livrarianeves.classes;

/**
 * classe para o registro
 * das informações dos clientes.
 * 
 * @author gabriel
 */
public class Clientes {
    // atributos
    private int id;
    private String nome;
    private String endereco;
    private String telefone;
    private String email;
    
    // construtores
    public Clientes(){}
    
    public int getId(){
        return id;
    }
    
    public String getNome(){
        return nome;
    }
    
    public String getEndereco(){
        return endereco;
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

    public void setEndereco(String endereco){
        this.endereco = endereco;
    }
    
    public void setTelefone(String telefone){
        this.telefone = telefone;
    }
    
    public void setEmail(String email){
        this.email = email;
    }
}
