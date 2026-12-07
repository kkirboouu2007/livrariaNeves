package books.livrarianeves.classes;

import books.livrarianeves.persistencia.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;

/**
 * classe para manipulação
 * dos dados dos clientes.
 * @author gabriel
 */
public class ClientesDAO {
    
    public void cadastrar(Clientes c){
        EntityManager em = JPAUtil.getEm();
        try{
            em.getTransaction().begin();
            em.persist(c);
            em.getTransaction().commit();
        } catch(Exception e){
            em.getTransaction().rollback();
            throw e;
        } finally{
            JPAUtil.closeEm();
        }
    }
    
    public Clientes pesquisar(int id) {
        EntityManager em = JPAUtil.getEm();
        try {
            return em.find(Clientes.class, id);
        } finally {
            JPAUtil.closeEm();
        }
    }
    
    public void atualizar(Clientes c){
        EntityManager em = JPAUtil.getEm();
        try{
            em.getTransaction().begin();
            em.merge(c);
            em.getTransaction().commit();
        } catch(Exception e){
            em.getTransaction().rollback();
            throw e;
        } finally{
            JPAUtil.closeEm();
        }
    }
    
    public static List<Clientes> listar(){
        EntityManager em = JPAUtil.getEm();
        List<Clientes> clientes = null;
        String querySelect = "Select c FROM Clientes c";
        
        try{
            Query consulta = em.createQuery(querySelect);
            clientes = consulta.getResultList();
        } finally{
            JPAUtil.closeEm();
        }
        return clientes;
    }
    
        public void excluir(int id) {
        EntityManager em = JPAUtil.getEm();
        try {
            Clientes cliente = em.find(Clientes.class, id);
            em.getTransaction().begin();
            em.remove(cliente);
            em.getTransaction().commit();
        } finally {
            JPAUtil.closeEm();
        }
    }
}
