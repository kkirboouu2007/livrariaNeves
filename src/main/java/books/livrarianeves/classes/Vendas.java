package books.livrarianeves.classes;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

/**
 * classe para o registro de informações sobre vendas.
 *
 * @author gabriel
 */
@Entity
public class Vendas {

    // atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int compradorId;
    private int vendedorId;
    private int livrosVendidos;
    private LocalDate dataCompra;
    private double valorTotal;

    // construtores
    public int getId() {
        return id;
    }

    public int getCompradorId() {
        return compradorId;
    }

    public int getVendedorId() {
        return vendedorId;
    }
    
    public int getLivrosVendidos() {
        return livrosVendidos;
    }

    public LocalDate getDataCompra() {
        return dataCompra;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCompradorId(int compradorId) {
        this.compradorId = compradorId;
    }

    public void setVendedorId(int vendedorId) {
        this.vendedorId = vendedorId;
    }

    public void setLivrosVendidos(int livrosVendidos){
        this.livrosVendidos = livrosVendidos;
    }
    
    public void setDataCompra(LocalDate dataCompra) {
        this.dataCompra = dataCompra;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    // TODO
    public void calcularTotal() {
        //...
    }
}
