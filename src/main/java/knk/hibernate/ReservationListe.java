package knk.hibernate;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class ReservationListe extends JFrame {
    private DefaultTableModel tableModel;
    private JTable table;
    private JButton btnSupprimer;
    private JButton btnRetour;

    public ReservationListe() {
        setTitle("Liste des Réservations");
        setSize(850, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 248, 252)); 

        
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(33, 150, 243));
        headerPanel.setPreferredSize(new Dimension(0, 60));
        JLabel titleLabel = new JLabel("Liste des Réservations");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

       
        String[] columnNames = {"Nom", "Vol", "Paiement", "Date", "Heure"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel) {
            
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(200, 230, 255));
        table.getTableHeader().setForeground(new Color(33, 150, 243));
        chargerReservationsDepuisFichier();

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 20));
        buttonPanel.setBackground(new Color(245, 248, 252));

        btnSupprimer = new JButton("Supprimer");
        styleButton(btnSupprimer, new Color(244, 67, 54));

        btnRetour = new JButton("Retour");
        styleButton(btnRetour, new Color(33, 150, 243));

        btnSupprimer.addActionListener(e -> supprimerReservation());
        btnRetour.addActionListener(e -> {
            dispose();
            JFrame frame = new JFrame("Réservation de Vol");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 450);
            frame.setLocationRelativeTo(null);
            frame.setContentPane(new ReservationForm());
            frame.setVisible(true);
        });

        buttonPanel.add(btnSupprimer);
        buttonPanel.add(btnRetour);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private void styleButton(JButton button, Color bgColor) {
        button.setFocusPainted(false);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setPreferredSize(new Dimension(140, 40));
        button.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        button.setBorderPainted(false);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
    }

    private void chargerReservationsDepuisFichier() {
        File fichier = new File("reservations.txt");
        if (!fichier.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(fichier))) {
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                
                String[] parts = ligne.split(",");
                if (parts.length >= 5) {
                    String nom = parts[0].replace("Réservation: ", "").trim();
                    String vol = parts[1].replace("Vol: ", "").trim();
                    String paiement = parts[2].replace("Paiement: ", "").trim();
                    String date = parts[3].trim();
                    String heure = parts[4].trim();
                    tableModel.addRow(new String[]{nom, vol, paiement, date, heure});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des réservations : " + e.getMessage());
        }
    }

    private void supprimerReservation() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner une réservation à supprimer.");
            return;
        }

        String nom = (String) tableModel.getValueAt(selectedRow, 0);
        String vol = (String) tableModel.getValueAt(selectedRow, 1);
        String paiement = (String) tableModel.getValueAt(selectedRow, 2);
        String date = (String) tableModel.getValueAt(selectedRow, 3);
        String heure = (String) tableModel.getValueAt(selectedRow, 4);

        int choix = JOptionPane.showConfirmDialog(this, "Voulez-vous vraiment supprimer cette réservation ?", "Confirmer la suppression", JOptionPane.YES_NO_OPTION);
        if (choix != JOptionPane.YES_OPTION) return;

        
        tableModel.removeRow(selectedRow);

        
        File fichier = new File("reservations.txt");
        if (!fichier.exists()) return;

        try {
            ArrayList<String> lignes = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new FileReader(fichier))) {
                String ligne;
                while ((ligne = reader.readLine()) != null) {
                    
                    if (!(ligne.contains(nom) && ligne.contains(vol) && ligne.contains(paiement) && ligne.contains(date) && ligne.contains(heure))) {
                        lignes.add(ligne);
                    }
                }
            }

            try (FileWriter writer = new FileWriter(fichier, false)) {
                for (String l : lignes) {
                    writer.write(l + "\n");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erreur lors de la suppression du fichier : " + e.getMessage());
        }
    }
}
