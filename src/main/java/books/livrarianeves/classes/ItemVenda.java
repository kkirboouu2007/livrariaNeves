package books.livrarianeves.classes;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Classe para repasse
 * de informações referentes
 * ao livros vendidos em
 * uma dada venda
 * 
 * @author gabriel
 */

@Entity
public class ItemVenda {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int livroId;
    private int quantidade;
    private double precoUnitario;
    
    //construtores
    public ItemVenda(){}
    
    public int getId(){
        return id;
    }
    
    public int getIdLivro(){
        return livroId;
    }
    
    public int getQuantidade(){
        return quantidade;
    }
    
    public double getPrecoUnitario(){
        return precoUnitario;
    }
    
    public void setId(int id){
        this.id = id;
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
