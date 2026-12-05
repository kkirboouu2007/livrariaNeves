package books.livrarianeves.persistencia;

/**
 * Classe implementação
 * de EntityManager, necessária
 * para persistência de dados
 * com o database.
 * @author gabriel
 */

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {
    private static final String PERSISTENCE_UNIT = "Neves-PU";
    
    private static EntityManager em;
    private static EntityManagerFactory fac;
    
    public static EntityManager getEm(){
        if(fac == null || !fac.isOpen())
            fac = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        if(em == null || !em.isOpen())
            em = fac.createEntityManager();
        return em;
    }
    
    public static void closeEm(){
        if(em.isOpen() && em != null){
            em.close();
            fac.close();
        }
    }
}
