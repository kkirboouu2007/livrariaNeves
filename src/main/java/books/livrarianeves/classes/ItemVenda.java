package books.livrarianeves.classes;

/**
 * Classe para repasse
 * de informações referentes
 * ao livros vendidos em
 * uma dada venda
 * 
 * @author gabriel
 */
public class ItemVenda {
    private int livroId;
    private int quantidade;
    private double precoUnitario;
    
    //construtores
    public ItemVenda(){}
    
    public int getIdLivro(){
        return livroId;
    }
    
    public int getQuantidade(){
        return quantidade;
    }
    
    public double getPrecoUnitario(){
        return precoUnitario;
    }
    
    public void setIdLivro(int livroId){
        this.livroId = livroId;
    }
    
    public void setQuantidade(int quantidade){
        this.quantidade = quantidade;
    }
    
    public void setPrecoUnitario(double precoUnitario){
        this.precoUnitario = precoUnitario;
    }
    
    //TODO
    public double calcularSubtotal(){
        return 0;
        //...
    }
}
