package app.DAO;

import app.entities.Unicorn;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class UnicornDAO {
    private EntityManagerFactory emf;

    public UnicornDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    // Store Unicorn in db:
    public void save(Unicorn unicorn) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(unicorn);
            em.getTransaction().commit();
        }finally {
            em.close();
        }
    }

    // Update Unicorn in db:
    public void update(Unicorn unicorn) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(unicorn);
            em.getTransaction().commit();
        }finally {
            em.close();
        }
    }

    // Delete Unicorn in db:
    public void delete(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            Unicorn unicorn = em.find(Unicorn.class, id);
            if (unicorn != null) {
                em.getTransaction().begin();
                em.remove(unicorn);
                em.getTransaction().commit();
            }
        }finally {
            em.close();
        }

    }

    // Find Unicorn in db:
    public Unicorn findById(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Unicorn.class, id);
        }finally {
            em.close();
        }
    }
}
