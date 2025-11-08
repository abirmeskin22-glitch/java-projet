package knk.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class TestHibernate {
    public static void main(String[] args) {
        SessionFactory factory = HU.getSessionFactory();

        if (factory == null) {
            System.out.println("ERREUR : La SessionFactory est null !");
        } else {
            try (Session session = factory.openSession()) {
                System.out.println("✅ Connexion à la base via Hibernate réussie !");
            } catch (Exception ex) {
                System.out.println("❌ Erreur Hibernate : " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }
}
