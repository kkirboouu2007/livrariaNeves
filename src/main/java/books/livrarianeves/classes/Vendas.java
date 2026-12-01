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
   private int compradorId;
   private int vendedorId;
   private Date data;
   private double valorTotal;
   
   // construtores
   public int getId(){
       return id;
   }
   
   public int getCompradorId(){
       return compradorId;
   }
   
   public int getVendedorId(){
       return vendedorId;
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
   
   public void setCompradorId(int compradorId){
       this.compradorId = compradorId;
   }
   
   public void setVendedorId(int vendedorId){
       this.vendedorId = vendedorId;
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
