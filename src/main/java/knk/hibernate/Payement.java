
package knk.hibernate;

import javax.swing.*;
import java.awt.*;

public class Payement extends JFrame {
    private Reservationss reservation;
    public Payement(Reservationss reservation) {
        this.reservation = reservation;

        setTitle("Confirmation de Réservation");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Réservation confirmée", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(titleLabel, BorderLayout.NORTH);

        JLabel confirmationLabel = new JLabel("Cliquez pour effectuer le paiement", JLabel.CENTER);
        confirmationLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        add(confirmationLabel, BorderLayout.CENTER);

        JButton payButton = new JButton("Procéder au Paiement");
        payButton.setBackground(new Color(33, 150, 243));
        payButton.setForeground(Color.WHITE);
        payButton.setFont(new Font("Arial", Font.BOLD, 16));
        payButton.setFocusPainted(false);
        add(payButton, BorderLayout.SOUTH);

        payButton.addActionListener(e -> {
            new PaymentForm(reservation);
            dispose();
            
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
