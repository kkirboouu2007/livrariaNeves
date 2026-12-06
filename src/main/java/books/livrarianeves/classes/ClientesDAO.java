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
        String queryInsert = "INSERT INTO clientes(nome, endereco, telefone, "
                + "email) VALUES (:nome, :endereco, :telefone, :email)";
        
        EntityManager em = JPAUtil.getEm();
        try{
            em.getTransaction().begin();
            Query insercao = em.createQuery(queryInsert);
            insercao.setParameter("nome", c.getNome());
            insercao.setParameter("endereco", c.getEndereco());
            insercao.setParameter("telefone", c.getTelefone());
            insercao.setParameter("email", c.getEmail());
            em.persist(insercao);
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
}
