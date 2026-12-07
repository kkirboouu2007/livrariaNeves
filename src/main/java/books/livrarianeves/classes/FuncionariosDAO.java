package books.livrarianeves.classes;

import books.livrarianeves.persistencia.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;

/**
 * classe para manipulação de dados relacionados aos funcionarios (usuários do
 * sistema).
 *
 * @author gabriel
 */
public class FuncionariosDAO {

    public void cadastrar(Funcionarios f) {
        EntityManager em = JPAUtil.getEm();
        try {
            em.getTransaction().begin();
            em.persist(f);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        } finally {
            JPAUtil.closeEm();
        }
    }

    public Funcionarios pesquisar(int id) {
        EntityManager em = JPAUtil.getEm();
        try {
            return em.find(Funcionarios.class, id);
        } finally {
            JPAUtil.closeEm();
        }
    }

    public void atualizar(Funcionarios f) {
        EntityManager em = JPAUtil.getEm();
        try {
            em.getTransaction().begin();
            em.merge(f);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            JPAUtil.closeEm();
        }
    }

    public static List<Funcionarios> listar() {
        EntityManager em = JPAUtil.getEm();
        List<Funcionarios> funcionarios = null;
        String querySelect = "SELECT f FROM Funcionarios f";

        try {
            Query consulta = em.createQuery(querySelect);
            funcionarios = consulta.getResultList();
        } finally {
            JPAUtil.closeEm();
        }
        return funcionarios;
    }

    public static List<Funcionarios> listarUsername() {
        EntityManager em = JPAUtil.getEm();
        List<Funcionarios> usernames = null;
        String querySelect = "SELECT username FROM Funcionarios f";

        try {
            Query consulta = em.createQuery(querySelect);
            usernames = consulta.getResultList();
        } finally {
            JPAUtil.closeEm();
        }
        return usernames;
    }

    public void excluir(int id) {
        EntityManager em = JPAUtil.getEm();
        try {
            Funcionarios funcionario = em.find(Funcionarios.class, id);
            em.getTransaction().begin();
            em.remove(funcionario);
            em.getTransaction().commit();
        } finally {
            JPAUtil.closeEm();
        }
    }
}
