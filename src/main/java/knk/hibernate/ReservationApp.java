package knk.hibernate;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;

public class ReservationApp extends JFrame {

    private JPanel contentPanel;

    public ReservationApp() {
        setTitle("SkyBooking");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel navbar = createNavigationBar();
        add(navbar, BorderLayout.NORTH);

        contentPanel = new BackgroundPanel("/images/img.jpg"); 
        contentPanel.setLayout(new BorderLayout());
        add(contentPanel, BorderLayout.CENTER);

        showHeroSection();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createNavigationBar() {
        JPanel navbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 30, 12));
        navbar.setBackground(new Color(20, 110, 230));

        JLabel logo = new JLabel("AéroVoyage");
        logo.setFont(new Font("Segoe UI Black", Font.BOLD, 28));
        logo.setForeground(Color.WHITE);
        logo.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 40));
        navbar.add(logo);
        String[] navItems = {"Accueil", "Réserver", "Mes Réservations", "Paiement", "Inscription", "Connexion", "Contact"};
        for (String item : navItems) {
            JButton navButton = new JButton(item);
            styleNavigationBarButton(navButton);
            navButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            navButton.addActionListener(this::handleNavigationAction);
            navbar.add(navButton);
        }

        return navbar;
    }

    private void styleNavigationBarButton(JButton button) {
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(33, 150, 243));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setOpaque(true);
        button.setContentAreaFilled(true);

        button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color bgColor = button.getBackground();
                if (button.getModel().isRollover()) {
                    bgColor = bgColor.brighter();
                }
                g2.setColor(bgColor);
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 25, 25);

                FontMetrics fm = g2.getFontMetrics();
                Rectangle r = new Rectangle(0, 0, c.getWidth(), c.getHeight());
                String text = button.getText();
                int x = (r.width - fm.stringWidth(text)) / 2;
                int y = (r.height + fm.getAscent()) / 2 - 2;

                g2.setColor(button.getForeground());
                g2.setFont(button.getFont());
                g2.drawString(text, x, y);
                g2.dispose();
            }
        });

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(30, 136, 229));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(33, 150, 243));
            }
        });
    }
    private void showHeroSection() {
        contentPanel.removeAll();

        JPanel heroPanel = new JPanel(new BorderLayout());
        heroPanel.setOpaque(false);

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        textPanel.setBorder(BorderFactory.createEmptyBorder(100, 50, 0, 0));

        JLabel mainText = new JLabel("Le ciel vous attend");
        mainText.setFont(new Font("Arial", Font.BOLD, 48));
        mainText.setForeground(new Color(25, 25, 112));
        textPanel.add(mainText);

        JLabel subText = new JLabel("<html>Avec Cheapflights, vous pouvez facilement réserver tous les billets dont vous avez besoin pour voyager en toute sécurité<br>grâce à notre système détaillé de recherche et de réservation de billets d'avion.</html>");
        subText.setFont(new Font("Arial", Font.PLAIN, 18));
        subText.setForeground(new Color(70, 70, 70));
        subText.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        textPanel.add(subText);

        JButton readMoreButton = new JButton("EN SAVOIR PLUS");
        styleReadMoreButton(readMoreButton);
        readMoreButton.addActionListener(e -> new ReadMoreContent().setVisible(true));
        textPanel.add(readMoreButton);

        JLabel backgroundLabel = new JLabel();
        backgroundLabel.setLayout(new BorderLayout());
        backgroundLabel.add(textPanel, BorderLayout.WEST);

        heroPanel.add(backgroundLabel, BorderLayout.CENTER);
        heroPanel.setPreferredSize(new Dimension(1200, 450));

        contentPanel.add(heroPanel, BorderLayout.NORTH);
        contentPanel.add(createFeaturesPanel(), BorderLayout.CENTER);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void styleReadMoreButton(JButton button) {
        button.setBackground(new Color(30, 144, 255));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        button.setOpaque(true);
        button.setContentAreaFilled(true);

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(65, 105, 225));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(30, 144, 255));
            }
        });
    }

    private JPanel createFeaturesPanel() {
        JPanel featuresPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        featuresPanel.setOpaque(false);
        featuresPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        featuresPanel.setBackground(new Color(245, 247, 250));

        featuresPanel.add(createFeatureItem("Moteur de Recherche", "Trouvez votre vol idéal et sélectionnez la destination et le prix souhaités.", null));
        featuresPanel.add(createFeatureItem("Billets d'Avion Pas Chers", "Nous proposons des billets abordables pour presque toutes les compagnies aériennes existantes.", null));
        featuresPanel.add(createFeatureItem("Support 24/7", "Nos opérateurs support sont toujours prêts à vous aider.", null));
        featuresPanel.add(createFeatureItem("Méthodes de Paiement Sécurisées", "Plusieurs moyens sûrs pour payer en ligne.", null));

        return featuresPanel;
    }

    private JPanel createFeatureItem(String title, String description, ImageIcon icon) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setPreferredSize(new Dimension(280, 180));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.setOpaque(true);
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        if (icon != null) {
            JLabel iconLabel = new JLabel(icon);
            iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(iconLabel);
            panel.add(Box.createVerticalStrut(15));
        }

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI Semibold", Font.BOLD, 18));
        titleLabel.setForeground(new Color(25, 25, 112));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(8));

        JLabel descriptionLabel = new JLabel("<html><div style='text-align: center; color:#555555;'>" + description + "</div></html>");
        descriptionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descriptionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(descriptionLabel);

        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                panel.setBackground(new Color(230, 240, 255));
                panel.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                panel.setBackground(Color.WHITE);
                panel.setCursor(Cursor.getDefaultCursor());
            }
        });

        return panel;
    }
    private void handleNavigationAction(ActionEvent e) {
        if (!(e.getSource() instanceof JButton)) return;

        String action = ((JButton) e.getSource()).getText().toUpperCase();
        contentPanel.removeAll();  
        switch (action) {
            case "RÉSERVER":
                contentPanel.add(new ReservationForm(), BorderLayout.CENTER);
                break;
            case "MES RÉSERVATIONS":
                contentPanel.add(new ReservationListe(), BorderLayout.CENTER);
                break;
            case "PAIEMENT":
                contentPanel.add(new PaymentForm(null), BorderLayout.CENTER);
                break;
            case "INSCRIPTION":
                contentPanel.add(new UtilisateurForm(null), BorderLayout.CENTER);
                break;
            case "CONNEXION":
                contentPanel.add(new Login(null), BorderLayout.CENTER);
                break;
            case "CONTACT":
                contentPanel.add(new ContactForm(), BorderLayout.CENTER);
                break;
            case "ACCUEIL":
                showHeroSection();
                break;
            default:
                JLabel label = new JLabel("Page \"" + action + "\" en construction...", JLabel.CENTER);
                label.setFont(new Font("Arial", Font.ITALIC, 20));
                contentPanel.add(label, BorderLayout.CENTER);
                break;
        }
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(ReservationApp::new);
    }

    class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        public BackgroundPanel(String imagePath) {
            URL imageURL = getClass().getResource(imagePath);
            if (imageURL != null) {
                backgroundImage = new ImageIcon(imageURL).getImage();
            } else {
                System.out.println("Erreur : image introuvable : " + imagePath);
            }
            setLayout(new BorderLayout());
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                Graphics2D g2d = (Graphics2D) g.create();
                float alpha = 0.3f;
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
                g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                g2d.dispose();
            }
        }
    }
}
