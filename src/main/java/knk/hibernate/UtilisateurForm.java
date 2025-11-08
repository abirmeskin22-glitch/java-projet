package knk.hibernate;

import javax.swing.*;
import java.awt.*;
import org.hibernate.SessionFactory;

public class UtilisateurForm extends JFrame {
    private UtilisateurDAO dao;
    private JTextField idField, nomField, prenomField, emailField, telField;
    private JPasswordField pwdField;
    private SessionFactory factory;

    public UtilisateurForm(SessionFactory factory) {
        super("Créer un compte utilisateur");
        this.factory = factory;
        this.dao = new UtilisateurDAO(factory);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255));
        setContentPane(mainPanel);

        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(0, 70));
        JLabel titleLabel = new JLabel("CRÉER UN COMPTE UTILISATEUR");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 15, 20));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        formPanel.setBackground(new Color(240, 248, 255));
        mainPanel.add(formPanel, BorderLayout.CENTER);

        idField = new JTextField();
        idField.setEditable(true);
        addLabelAndField(formPanel, "ID (auto) :", idField);
        addLabelAndField(formPanel, "Mot de passe :", pwdField = new JPasswordField());
        addLabelAndField(formPanel, "Nom  :", nomField = new JTextField());
        addLabelAndField(formPanel, "Prénom :", prenomField = new JTextField());
        addLabelAndField(formPanel, "Email :", emailField = new JTextField());
        addLabelAndField(formPanel, "Téléphone :", telField = new JTextField());
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 25));
        buttonPanel.setBackground(new Color(240, 248, 255));
        JButton btnSave = new JButton("Inscription");
        styleButton(btnSave, new Color(0, 137, 255), Color.WHITE);
        btnSave.addActionListener(e -> enregistrerUtilisateur());
        buttonPanel.add(btnSave);

        JButton btnCancel = new JButton("Annuler");
        styleButton(btnCancel, new Color(200, 0, 0), Color.WHITE);
        btnCancel.addActionListener(e -> dispose());
        buttonPanel.add(btnCancel);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setPreferredSize(new Dimension(800, 600));
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addLabelAndField(JPanel panel, String labelText, JComponent field) {
        JLabel label = new JLabel(labelText);
        styleLabel(label);
        panel.add(label);
        styleField(field);
        panel.add(field);
    }

    private void styleLabel(JLabel label) {
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(Color.BLACK);
    }

    private void styleField(JComponent field) {
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
    }
    private void styleButton(JButton button, Color backgroundColor, Color foregroundColor) {
        button.setBackground(backgroundColor);
        button.setForeground(foregroundColor);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        button.setOpaque(true);
        button.setContentAreaFilled(true);
    }
    private void enregistrerUtilisateur() {
        String pwd = new String(pwdField.getPassword()).trim();
        String nom = nomField.getText().trim();
        String prenom = prenomField.getText().trim();
        String email = emailField.getText().trim();
        String tel = telField.getText().trim();

        if (pwd.isEmpty() || nom.isEmpty() || prenom.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Les champs Mot de passe, Nom et Prénom sont obligatoires.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!email.isEmpty() && !email.matches("@")) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez saisir un email valide.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!tel.isEmpty() && !tel.matches("")) {
            JOptionPane.showMessageDialog(this,
                    "Numéro de téléphone invalide.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Utilisateur user = new Utilisateur();
        user.setMotDePasse(pwd);
        user.setNom(nom);
        user.setPrenom(prenom);
        user.setEmail(email);
        user.setTelephone(tel);

        try {
            dao.save(user);
            idField.setText(String.valueOf(user.getId()));
            JOptionPane.showMessageDialog(this,
                    "Utilisateur créé avec succès. ID = " + user.getId(),
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new Login(factory);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Erreur lors de l'enregistrement : " + ex.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

   
    public static void main(String[] args) {
        SessionFactory factory = HU.getSessionFactory();
        SwingUtilities.invokeLater(() -> new UtilisateurForm(factory));
    }
}
