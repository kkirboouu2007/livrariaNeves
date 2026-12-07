package books.livrarianeves.classes;

/**
 * Classe para manipulação de dados pertinentes às editoras.
 *
 * @author gabriel
 */
import books.livrarianeves.persistencia.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;

public class EditorasDAO {

    public void cadastrar(Editoras e) {
        EntityManager em = JPAUtil.getEm();
        try {
            em.getTransaction().begin();
            em.persist(e);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        } finally {
            JPAUtil.closeEm();
        }
    }

    public Editoras pesquisar(int id) {
        EntityManager em = JPAUtil.getEm();
        try {
            return em.find(Editoras.class, id);
        } finally {
            JPAUtil.closeEm();
        }
    }

    public void atualizar(Editoras e) {
        EntityManager em = JPAUtil.getEm();
        try {
            em.getTransaction().begin();
            em.merge(e);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        } finally {
            JPAUtil.closeEm();
        }
    }

    public static List<Editoras> listar() {
        EntityManager em = JPAUtil.getEm();
        List<Editoras> editoras = null;
        String querySelect = "Select e FROM Editoras e";

        try {
            Query consulta = em.createQuery(querySelect);
            editoras = consulta.getResultList();
        } finally {
            JPAUtil.closeEm();
        }
        return editoras;
    }

    public void excluir(int id) {
        EntityManager em = JPAUtil.getEm();
        try {
            Editoras editora = em.find(Editoras.class, id);
            em.getTransaction().begin();
            em.remove(editora);
            em.getTransaction().commit();
        } finally {
            JPAUtil.closeEm();
        }
    }
}
