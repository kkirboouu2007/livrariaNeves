package books.livrarianeves.classes;

import books.livrarianeves.persistencia.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;

/**
 * classe para manipulação de registros sobre as vendas
 * @author gabriel
 */
public class VendasDAO {
    
    public void cadastrar(Vendas v){
        String queryInsert = "INSERT INTO vendas(compradorId, vendedorId, "
                + "data, valorTotal) VALUES (:compradorId, :vendedorId, "
                + ":data, :valorTotal)";
        
        EntityManager em = JPAUtil.getEm();
        try{
            em.getTransaction().begin();
            Query insercao = em.createQuery(queryInsert);
            insercao.setParameter("compradorId", v.getCompradorId());
            insercao.setParameter("vendedorId", v.getVendedorId());
            insercao.setParameter("data", v.getData());
            insercao.setParameter("valorTotal", v.getValorTotal());
            em.persist(insercao);
            em.getTransaction().commit();
        } catch(Exception e){
            em.getTransaction().rollback();
            throw e;
        }
        finally{
            JPAUtil.closeEm();
        }
    }
    
    public static List<Vendas> listar(){
        EntityManager em = JPAUtil.getEm();
        List<Vendas> vendas = null;
        String querySelect = "SELECT v FROM Vendas v";
        
        try{
            Query consulta = em.createQuery(querySelect);
            vendas = consulta.getResultList();
        } finally{
            JPAUtil.closeEm();
        }
        return vendas;
    }
}
