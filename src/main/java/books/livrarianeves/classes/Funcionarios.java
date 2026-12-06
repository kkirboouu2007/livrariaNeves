package books.livrarianeves.classes;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * classe para o registro
 * de funcionarios
 * (usuários do sistema).
 * 
 * @author gabriel
 */

@Entity
public class Funcionarios {
    
    // atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nome;
    private String cargo;
    private String username;
    
    // construtores
    
    public int getId(){
        return id;
    }
    public String getNome(){
        return nome;
    }
    
    public String getCargo(){
        return cargo;
    }
    
    public String getUsername(){
        return username;
    }
    
    public void setId(int id){
        this.id = id;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setCargo(String cargo){
        this.cargo = cargo;
    }
    
    public void setUsername(String username){
        this.username = username;
    }
    
    //TODO
    public void cadastrarCliente(Clientes cliente){
        cliente.getNome();
        cliente.getTelefone();
        cliente.getEmail();
    }
    
    public void registrarVenda(Vendas venda){
        //...
    }
}
