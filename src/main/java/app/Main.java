package app;

import app.DAO.UnicornDAO;
import app.config.HibernateConfig;
import app.entities.Unicorn;
import jakarta.persistence.EntityManagerFactory;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();
        UnicornDAO unicornDAO = new UnicornDAO(emf);

        // Store Unicorn in db:
        Unicorn unicorn = Unicorn.builder()
                        .name("Sparkle")
                        .age(76)
                        .powerStrength(200)
                        .build();
        unicornDAO.save(unicorn);
        System.out.println("Unicorn saved: " + unicorn);

        // Update Unicorn in db:
        unicorn.setPowerStrength(250);
        unicorn.setName("Limber");
        unicornDAO.update(unicorn);
        System.out.println("Unicorn updated: " + unicorn);
        /*
        // Delete Unicorn in db:
        unicornDAO.delete(unicorn.getId());
        System.out.println("Unicorn deleted with id: " + unicorn.getId());
        */
        // Find Unicorn in db:
       Unicorn foundUnicorn = unicornDAO.findById(unicorn.getId());
        System.out.println("Unicorn found with id " + foundUnicorn.getId() + ": " + foundUnicorn.getName() + ", " + foundUnicorn.getPowerStrength() + ", " + foundUnicorn.getAge());




        emf.close();
    }
}