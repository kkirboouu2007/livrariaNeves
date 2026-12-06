package books.livrarianeves.classes;

import books.livrarianeves.persistencia.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;

/**
 * Classe destinada à manipulação de dados relacionados ao livros
 *
 * @author gabriel
 */
public class LivrosDAO {

    public void cadastrar(Livros l) {
        EntityManager em = JPAUtil.getEm();
        try {
            em.getTransaction().begin();
            em.persist(l);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        } finally {
            JPAUtil.closeEm();
        }
    }

    public static List<Livros> listar() {
        EntityManager em = JPAUtil.getEm();
        List<Livros> livros = null;
        String querySelect = "Select l FROM Livros l";

        try {
            Query consulta = em.createQuery(querySelect);
            livros = consulta.getResultList();
        } finally {
            JPAUtil.closeEm();
        }
        return livros;
    }
}
