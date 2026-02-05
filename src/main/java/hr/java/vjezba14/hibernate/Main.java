package hr.java.vjezba14.hibernate;

import hr.java.vjezba14.hibernate.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Main {
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("examplePU");

    public static void main(String[] args) {
        // Transient state
        User user = new User("JohnDoe", "john@example.com");

        // Persistent state
        persistUser(user);

        // Detached state
        detachUser(user);

        // Persistent state after reattachment
        reattachUser(user);

        // Deleted state
        deleteUser(user);

        // Zatvaranje EntityManagerFactory
        emf.close();
    }

    private static void persistUser(User user) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            // Spremanje entiteta u bazu
            em.persist(user);
            transaction.commit();
            System.out.println("User persisted successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    private static void detachUser(User user) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            // Odvajanje entiteta od EntityManagera
            em.detach(user);
            transaction.commit();
            System.out.println("User detached successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    private static void reattachUser(User user) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            // Ponovno povezivanje odvojenog entiteta s EntityManagerom
            em.merge(user);
            transaction.commit();
            System.out.println("User reattached successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    private static void deleteUser(User user) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            // Brisanje entiteta iz baze
            em.remove(em.contains(user) ? user : em.merge(user));
            transaction.commit();
            System.out.println("User deleted successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
