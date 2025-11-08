package knk.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class UtilisateurDAO {
    private SessionFactory sessionFactory = HU.getSessionFactory();

    public UtilisateurDAO(SessionFactory factory) {
	}

	public void save(Utilisateur user) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.save(user);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
