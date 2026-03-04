import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateTest {
    public static void main(String[] args) {
        try {
            // Load configuration and build SessionFactory
            SessionFactory factory = new Configuration()
                    .configure("hibernate.cfg.xml") // looks for hibernate.cfg.xml in classpath
                    .buildSessionFactory();

            // Open a session
            Session session = factory.openSession();
            System.out.println("Hibernate connection successful!");

            // Close resources
            session.close();
            factory.close();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Hibernate connection failed!");
        }
    }
}