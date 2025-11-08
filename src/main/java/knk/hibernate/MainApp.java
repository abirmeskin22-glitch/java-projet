package knk.hibernate;

import javax.swing.*;
import org.hibernate.SessionFactory;

public class MainApp {
    public static void main(String[] args) {
        
        SessionFactory factory = HU.getSessionFactory();

        
        SwingUtilities.invokeLater(() -> new Login(factory));
    }
}