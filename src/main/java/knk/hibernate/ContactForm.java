package knk.hibernate;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ContactForm extends JPanel {

    public ContactForm() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JLabel titre = new JLabel("Contactez-nous", JLabel.CENTER);
        titre.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titre.setForeground(new Color(25, 118, 210));
        add(titre, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nomLabel = new JLabel("Nom complet:");
        JTextField nomField = new JTextField(20);

        JLabel emailLabel = new JLabel("Adresse email:");
        JTextField emailField = new JTextField(20);

        JLabel messageLabel = new JLabel("Message:");
        JTextArea messageArea = new JTextArea(5, 20);
        JScrollPane messageScroll = new JScrollPane(messageArea);

        JButton envoyerBtn = new JButton("Envoyer");
        styliserBouton(envoyerBtn);
        envoyerBtn.addActionListener((ActionEvent e) -> {
            String nom = nomField.getText();
            String email = emailField.getText();
            String message = messageArea.getText();

            if (nom.isEmpty() || email.isEmpty() || message.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.", "Erreur", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Message envoyé avec succès !", "Confirmation", JOptionPane.INFORMATION_MESSAGE);
                nomField.setText("");
                emailField.setText("");
                messageArea.setText("");
            }
        });
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(nomLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(nomField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(emailLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(emailField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(messageLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(messageScroll, gbc);
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(envoyerBtn, gbc);

        add(formPanel, BorderLayout.CENTER);
    }
    private void styliserBouton(JButton btn) {
        btn.setBackground(new Color(33, 150, 243));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(120, 40));
    }
}
