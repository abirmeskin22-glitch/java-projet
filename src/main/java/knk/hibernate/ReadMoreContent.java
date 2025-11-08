package knk.hibernate;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ReadMoreContent extends JFrame {

	 public ReadMoreContent() {
	        setTitle("Article de Magazine - Lire Plus");
	        setSize(700, 550);
	        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	        setLocationRelativeTo(null);

	        // Panel principal personnalisé avec image de fond
	        BackgroundPanel mainPanel = new BackgroundPanel("/images/téléchargement.jpeg");

	        JPanel mainPanel1 = new JPanel(); // JPanel standard

	        mainPanel1.setLayout(new BorderLayout(15, 15));
	        mainPanel1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
	        mainPanel1.setBackground(new Color(240, 240, 240)); // Définir la couleur de fond
	        mainPanel1.setBackground(new Color(200, 220, 255));
	        mainPanel.setLayout(new BorderLayout(15, 15));
	        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
	        mainPanel.setBackground(new Color(240, 240, 240)); // Définir la couleur de fond
	        mainPanel.setBackground(new Color(200, 220, 255));
    
	        // Titre
	        JLabel titleLabel = new JLabel("Découvrez le Futur du Voyage");
	        titleLabel.setFont(new Font("Serif", Font.BOLD, 28));
	        titleLabel.setForeground(new Color(0, 102, 204));
	        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
	        titleLabel.setOpaque(false);  // transparent pour voir background
	        mainPanel1.add(titleLabel, BorderLayout.NORTH);
        // Texte long avec scroll - JEditorPane pour HTML
        String articleText = "<html><body style='font-family:Serif; font-size:14px; color:#000000;'>" +
                "Dans cette édition, nous explorons les dernières innovations de l'industrie du voyage, " +
                "des systèmes de réservation alimentés par l'IA aux vols écologiques qui visent à réduire l'empreinte carbone. " +
                "Voyager n'a jamais été aussi facile ou durable. Rejoignez-nous alors que nous plongeons au cœur des tendances " +
                "qui façonnent la façon dont nous nous déplacerons à travers le monde au cours de la prochaine décennie.<br><br>" +
                "Les experts prédisent que les taxis volants autonomes deviendront une réalité, " +
                "tandis que les applications de réalité augmentée transformeront la façon dont les touristes explorent de nouvelles villes. " +
                "Restez à l'écoute pour des entretiens exclusifs avec les leaders de l'industrie et une analyse approfondie.<br><br>" +
                "Prêt à vivre le futur ? Continuez à lire et laissez-vous inspirer !" +
                "</body></html>";

        JEditorPane editorPane = new JEditorPane("text/html", articleText);
        editorPane.setEditable(false);
        editorPane.setOpaque(false); // pour que le background soit visible
        editorPane.setCaretPosition(0);

        JScrollPane scrollPane = new JScrollPane(editorPane);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setPreferredSize(new Dimension(650, 180));
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setOpaque(false);
        bottomPanel.add(scrollPane, BorderLayout.CENTER);

        
        JButton closeButton = new JButton("Fermer");
        closeButton.setPreferredSize(new Dimension(100, 35));
       
        closeButton.addActionListener((ActionEvent e) -> dispose());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(closeButton);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel1.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel1);
        setVisible(true);
    }

   
    static class BackgroundPanel extends JPanel {
        private final Image backgroundImage;

        public BackgroundPanel(String resourcePath) {
            java.net.URL imgURL = getClass().getResource(resourcePath);
            if (imgURL != null) {
                backgroundImage = new ImageIcon(imgURL).getImage();
            } else {
                System.err.println("Image introuvable : " + resourcePath);
                backgroundImage = null;
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                
                int panelWidth = getWidth();
                int panelHeight = getHeight();

                
                int imgWidth = backgroundImage.getWidth(this);
                int imgHeight = backgroundImage.getHeight(this);

                
                int x = (panelWidth - imgWidth) / 2;

                
                int y = 70; 

                
                g.drawImage(backgroundImage, x, y, imgWidth, imgHeight, this);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ReadMoreContent::new);
    }
}
