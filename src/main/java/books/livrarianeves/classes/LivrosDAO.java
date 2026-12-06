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
        String queryInsert = "INSERT INTO livros(editoraId, nome, "
                + "autoria, genero, preco, isbn, estoque) VALUES "
                + "(:editoraId, :nome, :autoria, :genero, :preco, "
                + ":isbn, :estoque)";

        EntityManager em = JPAUtil.getEm();
        try {
            em.getTransaction().begin();
            Query insercao = em.createQuery(queryInsert);
            insercao.setParameter("editoraId", l.getEditoraId());
            insercao.setParameter("nome", l.getNome());
            insercao.setParameter("autoria", l.getAutoria());
            insercao.setParameter("genero", l.getGenero());
            insercao.setParameter("preco", l.getPreco());
            insercao.setParameter("isbn", l.getIsbn());
            insercao.setParameter("estoque", l.getEstoque());
            em.persist(insercao);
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
