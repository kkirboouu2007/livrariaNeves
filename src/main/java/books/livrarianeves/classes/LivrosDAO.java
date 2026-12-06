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

    public Livros pesquisar(int id) {
        EntityManager em = JPAUtil.getEm();
        try {
            return em.find(Livros.class, id);
        } finally {
            JPAUtil.closeEm();
        }
    }

    public void atualizar(Livros l) {
        EntityManager em = JPAUtil.getEm();
        try {
            em.getTransaction().begin();
            em.merge(l);
            em.getTransaction().commit();
        } catch(Exception e){
            em.getTransaction().rollback();
            throw e;
        } finally {
            JPAUtil.closeEm();
        }
    }

    public void excluir(int id) {
        EntityManager em = JPAUtil.getEm();
        try {
            Livros livro = em.find(Livros.class, id);
            em.getTransaction().begin();
            em.remove(livro);
            em.getTransaction().commit();
        } finally {
            JPAUtil.closeEm();
        }
    }
}
