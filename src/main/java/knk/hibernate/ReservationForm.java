package knk.hibernate;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ReservationForm extends JPanel {

    private JComboBox<String> departureBox;
    private JComboBox<String> arrivalBox;
    private JComboBox<String> airlineBox;
    private JTextField nameField;
    private JSpinner dateSpinner;
    private JSpinner timeSpinner;
    private JButton btnConfirmer;
    private JButton btnAnnuler;

    public ReservationForm() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 248, 255)); // Alice Blue

        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        headerPanel.setBackground(new Color(0, 102, 204));
        JLabel titleLabel = new JLabel("Réservation de Vol");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 15, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        formPanel.setBackground(new Color(240, 248, 255));

        nameField = new JTextField();
        addLabelAndFieldSideBySide(formPanel, "Votre nom:", nameField);

        departureBox = new JComboBox<>(new String[]{
                "Tunisie", "Casablanca", "Paris", "Berlin", "Rome", "Londres", "New York", "Tokyo", "Sydney",
                "Moscou", "Dubaï", "São Paulo", "Los Angeles", "Toronto", "Singapour", "Madrid", "Amsterdam",
                "Istanbul", "Bangkok", "Mexico City", "Cairo", "Buenos Aires", "Mumbai", "Seoul", "Lagos"
        });
        addLabelAndFieldSideBySide(formPanel, "Ville de départ:", departureBox);

        arrivalBox = new JComboBox<>(new String[]{
                "Cairo", "Madrid", "Dubai", "Berlin", "Amman", "Londres", "New York", "Tokyo", "Sydney",
                "Moscou", "Casablanca", "Paris", "Rome", "São Paulo", "Los Angeles", "Toronto", "Singapour",
                "Amsterdam", "Istanbul", "Bangkok", "Mexico City", "Tunisie", "Buenos Aires", "Mumbai", "Seoul"
        });
        addLabelAndFieldSideBySide(formPanel, "Ville d'arrivée:", arrivalBox);

        airlineBox = new JComboBox<>(new String[]{
                "Royal Air Maroc", "Air France", "Middle East Airlines", "Emirates", "Qatar Airways",
                "Lufthansa", "British Airways", "Delta Airlines", "American Airlines", "Air Canada",
                "Turkish Airlines", "KLM", "Singapore Airlines", "Etihad Airways", "Alitalia",
                "Air China", "ANA", "Japan Airlines", "Qantas", "South African Airways"
        });
        addLabelAndFieldSideBySide(formPanel, "Compagnie aérienne:", airlineBox);

        dateSpinner = new JSpinner(new SpinnerDateModel(new Date(), null, null, java.util.Calendar.DAY_OF_MONTH));
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "dd/MM/yyyy"));
        addLabelAndFieldSideBySide(formPanel, "Date de départ:", dateSpinner);

        timeSpinner = new JSpinner(new SpinnerDateModel(new Date(), null, null, java.util.Calendar.MINUTE));
        timeSpinner.setEditor(new JSpinner.DateEditor(timeSpinner, "HH:mm"));
        addLabelAndFieldSideBySide(formPanel, "Heure de départ:", timeSpinner);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 25));
        buttonPanel.setBackground(new Color(240, 248, 255));

        btnConfirmer = new JButton("Confirmer");
        styleButton(btnConfirmer, new Color(0, 123, 255), Color.WHITE);
        btnConfirmer.addActionListener(e -> confirmerReservation());

        btnAnnuler = new JButton("Annuler");
        styleButton(btnAnnuler, new Color(220, 220, 220), Color.BLACK);
        btnAnnuler.addActionListener(e -> {
            nameField.setText("");
            departureBox.setSelectedIndex(0);
            arrivalBox.setSelectedIndex(0);
            airlineBox.setSelectedIndex(0);
            dateSpinner.setValue(new Date());
            timeSpinner.setValue(new Date());
        });

        buttonPanel.add(btnConfirmer);
        buttonPanel.add(btnAnnuler);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addLabelAndFieldSideBySide(JPanel panel, String labelText, JComponent field) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setForeground(new Color(0, 51, 102));
        label.setHorizontalAlignment(SwingConstants.LEFT);

        field.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(192, 192, 192)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        field.setBackground(Color.WHITE);

        panel.add(label);
        panel.add(field);
    }

    private void styleButton(JButton button, Color backgroundColor, Color foregroundColor) {
        button.setBackground(backgroundColor);
        button.setForeground(foregroundColor);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setPreferredSize(new Dimension(100, 30));
    }

    protected void confirmerReservation() {
        String nom = nameField.getText().trim();
        String depart = (String) departureBox.getSelectedItem();
        String arrivee = (String) arrivalBox.getSelectedItem();
        String compagnie = (String) airlineBox.getSelectedItem();
        Date dateDepart = (Date) dateSpinner.getValue();
        Date heureDepart = (Date) timeSpinner.getValue();

        if (nom.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez entrer votre nom !");
            return;
        }

        if (depart.equals(arrivee)) {
            JOptionPane.showMessageDialog(this, "La ville de départ et d'arrivée doivent être différentes !");
            return;
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
        String formattedDate = dateFormat.format(dateDepart);
        String formattedTime = timeFormat.format(heureDepart);

        Reservationss reservation = new Reservationss(nom, depart, arrivee, compagnie);
        reservation.setMethodePaiement("Carte bancaire"); 

        try (FileWriter writer = new FileWriter("reservations.txt", true)) {
            writer.write(reservation.toString() + "," + formattedDate + "," + formattedTime + "\n");
            JOptionPane.showMessageDialog(this, "Réservation confirmée !");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la réservation : " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
