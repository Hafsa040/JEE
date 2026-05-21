package ma.formations.jdbc.dao.commande;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import ma.formations.jdbc.service.model.Commande;
import ma.formations.jdbc.service.model.LigneCommande;


public class CommandeDaoImplJDBC implements ICommandeDao {

    
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestion_stock_pu");

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    @Override
    public void save(Commande c) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();

            
            if (c.getLignes() != null) {
                for (LigneCommande ligne : c.getLignes()) {
                    ligne.setCommande(c);
                }
            }

           
            em.persist(c);

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Commande> findAll() {
        EntityManager em = getEntityManager();
        try {
            
            return em.createQuery("SELECT c FROM Commande c", Commande.class).getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public Commande findById(Long id) {
        EntityManager em = getEntityManager();
        try {
            Commande commande = em.find(Commande.class, id);
            if (commande != null) {
                
                commande.getLignes().size();
            }
            return commande;
        } finally {
            em.close();
        }
    }

    @Override
    public void delete(Long id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            
            Commande c = em.find(Commande.class, id);
            if (c != null) {
               
                em.remove(c);
            }
            
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public List<LigneCommande> findLignesByCommandeId(Long commandeId) {
        EntityManager em = getEntityManager();
        try {
            
            return em.createQuery("SELECT l FROM LigneCommande l WHERE l.commande.id = :cmdId", LigneCommande.class)
                     .setParameter("cmdId", commandeId)
                     .getResultList();
        } finally {
            em.close();
        }
    }
}