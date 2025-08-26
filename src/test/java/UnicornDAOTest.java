import app.DAO.UnicornDAO;
import app.config.HibernateConfig;
import app.entities.Unicorn;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class UnicornDAOTest {
    private EntityManagerFactory emf;
    private UnicornDAO unicornDAO;

    @BeforeAll
    void setup() {
        emf = HibernateConfig.getEntityManagerFactory();
        unicornDAO = new UnicornDAO(emf);
    }
    @AfterAll
    void tearDown() {
        if (emf != null) {
            emf.close();
        }
    }
    @BeforeEach
    void cleanDatabase(){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.createQuery("DELETE FROM Unicorn").executeUpdate();
        em.getTransaction().commit();
        em.close();
    }
    @Test
    void testStorePoints(){
        //Arrange: Store 10 points
        unicornDAO.storePoints(10);
        //Act: count them
        long count = unicornDAO.countPoints();
        //Assert: should equal 10
        assertEquals(10,count,"Should have stored 10 points in the database");
    }
    @Test
    void testCountPoints(){
        //Arrange: Store 10 points
        unicornDAO.storePoints(10);
        //Act: count them
        long count = unicornDAO.countPoints();
        //Assert: should equal 10
        assertEquals(10,count,"Should have stored 10 points in the database");
    }
    @Test
    void testAverageX(){
        //Arrange: Store 4 points (0.0, 1.1, 2,2, 3,3)
        unicornDAO.storePoints(4);
        //Act: Find the average (0+1+2+3 = 6, so the math becomes 6/4 = 1.5)
        double averageX = unicornDAO.averageX();
        //Assert: Should average out to 1.5 and we allow a delta of 0.001
        assertEquals(1.5,averageX,0.001,"Average X should be 1.5");

    }
    @Test
    void testGetAllPoints(){
        //Arrange: Store 10 unicorns
        unicornDAO.storePoints(10);
        //Act: add all 10 unicorns to the list by using getAllPoints.
        List<Unicorn> unicorns = unicornDAO.getAllPoints();
        //Assert: Should be 10 unicorns in the list and database, and the first index of the list should hold x=0 and y=0
        assertEquals(10, unicorns.size(),"Should have stored 10 unicorns in the database");
        assertEquals(0, unicorns.get(0).getX());
        assertEquals(0, unicorns.get(0).getY());
    }
}
