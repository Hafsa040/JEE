package ma.formations.jdbc.dao;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;
import ma.formations.jdbc.service.model.User;


public class DaoImplJDBC implements IDao {

    
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestion_stock_pu");

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    @Override
    public List<User> findAllUsers() {
        EntityManager em = getEntityManager();
        try {
            
            return em.createQuery("SELECT u FROM User u", User.class).getResultList();
        } finally {
            em.close(); 
        }
    }

    @Override
    public User getUserByUsername(String username) {
        EntityManager em = getEntityManager();
        try {
           
            return em.createQuery("SELECT u FROM User u WHERE u.username = :user", User.class)
                     .setParameter("user", username)
                     .getSingleResult(); 
        } catch (NoResultException e) {
           
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }
}