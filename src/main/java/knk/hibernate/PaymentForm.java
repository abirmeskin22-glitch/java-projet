package knk.hibernate;

import java.awt.*;
import java.io.*;
import javax.swing.*;

public class PaymentForm extends JFrame {

    private Reservationss reservation;
    private JTextField cardNumberField;
    private JTextField cvvField;
    private JButton btnPayer;
    private JButton btnAnnuler;

    public PaymentForm(Reservationss reservation) {
        this.reservation = reservation;

        setTitle("Le Paiement");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255)); // Alice Blue

        // En-tête
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(0, 50));
        JLabel titleLabel = new JLabel("Détails de Paiement");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Formulaire
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 15, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        formPanel.setBackground(new Color(240, 248, 255));

        addLabelAndField(formPanel, "Numéro de carte:", cardNumberField = new JTextField());
        addLabelAndField(formPanel, "Code de sécurité:", cvvField = new JTextField());

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 25));
        buttonPanel.setBackground(new Color(240, 248, 255));

        btnPayer = new JButton("Payer");
        styleButton(btnPayer, new Color(0, 123, 255), Color.WHITE);
        btnPayer.addActionListener(e -> traiterPaiement());

        btnAnnuler = new JButton("Annuler");
        styleButton(btnAnnuler, new Color(220, 220, 220), Color.BLACK);
        btnAnnuler.addActionListener(e -> {
            dispose();
            new ReservationListe(); // Redirection après annulation
        });

        buttonPanel.add(btnPayer);
        buttonPanel.add(btnAnnuler);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private void addLabelAndField(JPanel panel, String labelText, JTextField field) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setForeground(new Color(0, 51, 102));
        panel.add(label);

        field.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        panel.add(field);
    }

    private void styleButton(JButton button, Color bg, Color fg) {
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setPreferredSize(new Dimension(100, 30));
    }
    private void traiterPaiement() {
        String cardNumber = cardNumberField.getText().trim();
        String cvv = cvvField.getText().trim();

        if (cardNumber.isEmpty() || cvv.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tous les champs doivent être remplis !");
            return;
        }
        try {
            
            File ticketFile = new File("C:\\Users\\clien\\Desktop\\Angulars\\reservations.txt");
            try (PrintWriter writer = new PrintWriter(new FileWriter(ticketFile))) {
                writer.println(" Ticket de Réservation");
                writer.println("Détails de la réservation :");
                writer.println(reservation);
                writer.println("Paiement effectué avec la carte : " + cardNumber);
                writer.println("Merci pour votre réservation !");
            }

            JOptionPane.showMessageDialog(this, "Paiement réussi !");
            dispose();
            openPrintDialog(ticketFile);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors du traitement du paiement : " + ex.getMessage());
        }
    }

    private void openPrintDialog(File ticketFile) {
        try {
            if (ticketFile.exists()) {
                Desktop.getDesktop().open(ticketFile);
                JOptionPane.showMessageDialog(this, "Le ticket a été généré avec succès.");
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de l'ouverture du ticket.");
        }
    }

    public static void main(String[] args) {
        Reservationss reservation = new Reservationss("Nom Exemple", "Départ Exemple", "Arrivée Exemple", "Compagnie Exemple");
        new PaymentForm(reservation);
    }
}
