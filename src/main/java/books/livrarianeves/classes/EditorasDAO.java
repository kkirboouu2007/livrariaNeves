package books.livrarianeves.classes;

/**
 * Classe para manipulação
 * de dados pertinentes
 * às editoras.
 * @author gabriel
 */

import books.livrarianeves.persistencia.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;

public class EditorasDAO {
    
        public void cadastrar(Editoras e){
        String queryInsert = "INSERT INTO editoras(nome, telefone, "
                + "email) VALUES (:nome, :telefone, :email)";
        
        EntityManager em = JPAUtil.getEm();
        try{
            em.getTransaction().begin();
            Query insercao = em.createQuery(queryInsert);
            insercao.setParameter("nome", e.getNome());
            insercao.setParameter("telefone", e.getTelefone());
            insercao.setParameter("email", e.getEmail());
            em.persist(insercao);
            em.getTransaction().commit();
        } catch(Exception ex){
            em.getTransaction().rollback();
            throw ex;
        } finally{
            JPAUtil.closeEm();
        }
    }
    
    public static List<Editoras> listar(){
        EntityManager em = JPAUtil.getEm();
        List<Editoras> editoras = null;
        String querySelect = "Select e FROM Editoras e";
        
        try{
            Query consulta = em.createQuery(querySelect);
            editoras = consulta.getResultList();
        } finally{
            JPAUtil.closeEm();
        }
        return editoras;
    }
}
