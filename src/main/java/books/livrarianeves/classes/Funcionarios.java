package books.livrarianeves.classes;

/**
 * classe para o registro
 * de funcionarios
 * (usuários do sistema).
 * 
 * @author gabriel
 */
public class Funcionarios {
    // atributos
    private int id;
    private String nome;
    private String cargo;
    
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
    
    public void setId(int id){
        this.id = id;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setCargo(String cargo){
        this.cargo = cargo;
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
