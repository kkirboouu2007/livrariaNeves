package books.livrarianeves.classes;

import books.livrarianeves.persistencia.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;

/**
 * classe para manipulação de registros sobre as vendas
 *
 * @author gabriel
 */
public class VendasDAO {

    public void cadastrar(Vendas v) {
        EntityManager em = JPAUtil.getEm();
        try {
            em.getTransaction().begin();
            em.persist(v);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            JPAUtil.closeEm();
        }
    }

    public Vendas pesquisar(int id) {
        EntityManager em = JPAUtil.getEm();
        try {
            return em.find(Vendas.class, id);
        } finally {
            JPAUtil.closeEm();
        }
    }

    public void atualizar(Vendas v) {
        EntityManager em = JPAUtil.getEm();
        try {
            em.getTransaction().begin();
            em.merge(v);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            JPAUtil.closeEm();
        }
    }

    public static List<Vendas> listar() {
        EntityManager em = JPAUtil.getEm();
        List<Vendas> vendas = null;
        String querySelect = "SELECT v FROM Vendas v";

        try {
            Query consulta = em.createQuery(querySelect);
            vendas = consulta.getResultList();
        } finally {
            JPAUtil.closeEm();
        }
        return vendas;
    }

    public void excluir(int id) {
        EntityManager em = JPAUtil.getEm();
        try {
            Vendas venda = em.find(Vendas.class, id);
            em.getTransaction().begin();
            em.remove(venda);
            em.getTransaction().commit();
        } finally {
            JPAUtil.closeEm();
        }
    }
}
