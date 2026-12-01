package books.livrarianeves.classes;

import java.time.LocalDate;

/**
 * classe para registro
 * de informações pertinentes
 * aos livros ofertados.
 * 
 * @author gabriel
 */
public class Livros {
    // atributos
    private int id;
    private String nome;
    private String autoria;
    private String editora;
    private String genero;
    private double preco;
    private int isbn;
    private int estoque;
    
    // construtores
    public int getId(){
        return id;
    }
    
    public String getNome(){
        return nome;
    }
    
    public String getAutoria(){
        return autoria;
    }
    
    public String getEditora(){
        return editora;
    }
    
    public String getGenero(){
        return genero;
    }
    
    public double getPreco(){
        return preco;
    }
    
    public int getIsbn(){
        return isbn;
    }
    
    public int getEstoque(){
        return estoque;
    }
    
    public void setId(int id){
        this.id = id;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setAutoria(String autoria){
        this.autoria = autoria;
    }
    
    public void setEditora(String editora){
        this.editora = editora;
    }
    
    public void setGenero(String genero){
        this.genero = genero;
    }
    
    public void setPreco(double preco){
        this.preco = preco;
    }
    
    public void setIsbn(int isbn){
        this.isbn = isbn;
    }
    
    public void setEstoque(int estoque){
        this.estoque = estoque;
    }
}
