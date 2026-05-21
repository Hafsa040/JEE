package ma.formations.jdbc.dao.article;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import ma.formations.jdbc.service.model.Article;


public class ArticleDaoImplJDBC implements IArticleDao {

    
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestion_stock_pu");

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    @Override
    public List<Article> findAll() {
        EntityManager em = getEntityManager();
        try {
            
            return em.createQuery("SELECT a FROM Article a", Article.class).getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public void save(Article a) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(a); 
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
    public void update(Article a) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(a); 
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
    public void delete(Long id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Article a = em.find(Article.class, id);
            if (a != null) {
                em.remove(a); 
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
    public Article findById(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Article.class, id); 
        } finally {
            em.close();
        }
    }

    @Override
    public List<Article> search(String keyword) {
        EntityManager em = getEntityManager();
        try {
           
            return em.createQuery("SELECT a FROM Article a WHERE a.description LIKE :key", Article.class)
                     .setParameter("key", "%" + keyword + "%")
                     .getResultList();
        } finally {
            em.close();
        }
    }
}