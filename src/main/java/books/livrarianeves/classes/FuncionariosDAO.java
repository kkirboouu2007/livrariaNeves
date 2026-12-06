package books.livrarianeves.classes;

import books.livrarianeves.persistencia.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.ArrayList;
import java.util.List;

/**
 * classe para manipulação
 * de dados relacionados aos funcionarios
 * (usuários do sistema).
 * @author gabriel
 */
public class FuncionariosDAO {

            public void cadastrar(Funcionarios f){
        String queryInsert = "INSERT INTO funcionarios(nome, cargo, "
                + "username) VALUES (:nome, :cargo, :username)";
        
        EntityManager em = JPAUtil.getEm();
        try{
            em.getTransaction().begin();
            Query insercao = em.createQuery(queryInsert);
            insercao.setParameter("nome", f.getNome());
            insercao.setParameter("cargo", f.getCargo());
            insercao.setParameter("username", f.getUsername());
            em.persist(insercao);
            em.getTransaction().commit();
        } catch(Exception ex){
            em.getTransaction().rollback();
            throw ex;
        } finally{
            JPAUtil.closeEm();
        }
    }
    
    public static List<Funcionarios> listar(){
        EntityManager em = JPAUtil.getEm();
        List<Funcionarios> funcionarios = null;
        String querySelect = "Select f FROM Funcionarios f";
        
        try{
            Query consulta = em.createQuery(querySelect);
            funcionarios = consulta.getResultList();
        } finally{
            JPAUtil.closeEm();
        }
        return funcionarios;
    }
}
