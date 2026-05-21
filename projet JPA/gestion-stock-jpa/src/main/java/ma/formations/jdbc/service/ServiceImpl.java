package ma.formations.jdbc.service;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import ma.formations.jdbc.service.model.Article;
import ma.formations.jdbc.service.model.Commande;
import ma.formations.jdbc.service.model.User;

public class ServiceImpl implements IService {

    
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestion_stock_jpa");

    
    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    @Override
    public Boolean checkAccount(String username, String password) {
        User u = getUserByUsername(username);
        if (u == null) {
            return false;
        }
        return password.equals(u.getPassword());
    }

    @Override
    public User getUserByUsername(String username) {
        EntityManager em = getEntityManager();
        try {
            
            return em.createQuery("SELECT u FROM User u WHERE u.username = :user", User.class)
                     .setParameter("user", username)
                     .getSingleResult();
        } catch (Exception e) {
            
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Article> getAllArticle() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT a FROM Article a", Article.class).getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public void addArticle(Article a) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(a); 
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public void updateArticle(Article a) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(a); 
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public void removeArticle(Long id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Article a = em.find(Article.class, id);
            if (a != null) {
                em.remove(a); 
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public Article getArticleById(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Article.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Article> searchArticles(String keyword) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT a FROM Article a WHERE a.description LIKE :key", Article.class)
                     .setParameter("key", "%" + keyword + "%")
                     .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public void addCommande(Commande c) {
        if (c.getLignes() == null || c.getLignes().isEmpty()) {
            throw new RuntimeException("Une commande doit contenir au moins un article");
        }
        
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            
           
            c.getLignes().forEach(ligne -> ligne.setCommande(c));
            
            em.persist(c); 
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Commande> getAllCommandes() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT c FROM Commande c", Commande.class).getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public Commande getCommandeById(Long id) {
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
    public void deleteCommande(Long id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Commande c = em.find(Commande.class, id);
            if (c != null) {
                em.remove(c); 
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}