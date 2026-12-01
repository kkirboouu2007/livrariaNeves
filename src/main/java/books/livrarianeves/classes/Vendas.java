package books.livrarianeves.classes;

import java.sql.Date;

/**
 * classe para o registro
 * de informações sobre vendas.
 * 
 * @author gabriel
 */
public class Vendas {
   // atributos
   private int id;
   private String comprador;
   private String vendedor;
   private Date data;
   private double valorTotal;
   
   // construtores
   public int getId(){
       return id;
   }
   
   public String getComprador(){
       return comprador;
   }
   
   public String getVendedor(){
       return vendedor;
   }
   
   public Date getData(){
       return data;
   }
   
   public double getValorTotal(){
       return valorTotal;
   }
   
   public void setId(int id){
       this.id = id;
   }
   
   public void setComprador(String comprador){
       this.comprador = comprador;
   }
   
   public void setVendedor(String vendedor){
       this.vendedor = vendedor;
   }

   public void setData(Date data){
       this.data = data;
   }
   
   public void setValorTotal(double valorTotal){
       this.valorTotal = valorTotal;
   }
   
   // TODO
   public double calcularTotal(){
       return 0;
       // ...
   }
}
