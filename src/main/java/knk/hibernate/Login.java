package knk.hibernate;

import javax.swing.*;
import java.awt.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class Login extends JFrame {

    private JTextField idField;
    private JPasswordField passField;
    private final SessionFactory factory;

    public Login(SessionFactory factory) {
        this.factory = factory;

        setTitle("Connexion");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("CONNEXION", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setBackground(new Color(33, 150, 243));
        title.setOpaque(true);
        title.setPreferredSize(new Dimension(0, 60));
        add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        formPanel.setBackground(new Color(245, 245, 245));

        JLabel idLabel = new JLabel("ID :");
        idLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        idField = new JTextField();
        idField.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel passLabel = new JLabel("Mot de passe :");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        passField = new JPasswordField();
        passField.setFont(new Font("Arial", Font.PLAIN, 16));

        formPanel.add(idLabel);
        formPanel.add(idField);
        formPanel.add(passLabel);
        formPanel.add(passField);

        add(formPanel, BorderLayout.CENTER);

        JButton btnLogin = new JButton("Se connecter");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 16));
        btnLogin.setBackground(new Color(33, 150, 243));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnLogin.addActionListener(e -> verifierConnexion());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.add(btnLogin);
        add(buttonPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void verifierConnexion() {
        String idText = idField.getText().trim();
        String inputPass = new String(passField.getPassword()).trim();

        if (idText.isEmpty() || inputPass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int inputId;
        try {
            inputId = Integer.parseInt(idText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Veuillez entrer un ID numérique valide.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Session session = factory.openSession()) {
            Utilisateur user = session.get(Utilisateur.class, inputId);

            if (user != null) {
                if (inputPass.equals(user.getMotDePasse())) {
                    JOptionPane.showMessageDialog(this, "Connexion réussie !", "Succès", JOptionPane.INFORMATION_MESSAGE);
                    dispose();

               
                    SwingUtilities.invokeLater(() -> new ReservationForm());
                } else {
                    JOptionPane.showMessageDialog(this, "Mot de passe incorrect.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "ID utilisateur introuvable.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erreur lors de la connexion : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    public static void main(String[] args) {
        SessionFactory factory = HU.getSessionFactory();
        SwingUtilities.invokeLater(() -> new Login(factory));
    }
}
