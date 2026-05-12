import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class GoogleUI extends JFrame {

    public GoogleUI() {
        setTitle("Google");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 550);
        setLocationRelativeTo(null);
        setBackground(Color.WHITE);

        JPanel main = new JPanel();
        main.setBackground(Color.WHITE);
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));

    

        // ── Spacer ───────────────────────────────────────────────
        main.add(Box.createVerticalStrut(60));

        // ── Google Logo ──────────────────────────────────────────
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        logoPanel.setBackground(Color.WHITE);
        logoPanel.add(new GoogleLogoLabel());
        main.add(logoPanel);

        main.add(Box.createVerticalStrut(28));

        // ── Search bar ───────────────────────────────────────────
        JPanel searchWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        searchWrapper.setBackground(Color.WHITE);

        JPanel searchBar = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(232, 234, 237));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 30, 30);
            }
        };
        searchBar.setBackground(Color.WHITE);
        searchBar.setOpaque(true);
        searchBar.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
        searchBar.setPreferredSize(new Dimension(580, 46));

       
      
        // Text field
        JTextField searchField = new JTextField("Search Google or type a URL");
        searchField.setFont(new Font("Arial", Font.PLAIN, 15));
        searchField.setForeground(new Color(154, 160, 166));
        searchField.setBorder(null);
        searchField.setBackground(Color.WHITE);
        searchField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (searchField.getText().equals("Search Google or type a URL")) {
                    searchField.setText("");
                    searchField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (searchField.getText().isEmpty()) {
                    searchField.setText("Search Google or type a URL");
                    searchField.setForeground(new Color(154, 160, 166));
                }
            }
        });
        searchBar.add(searchField, BorderLayout.CENTER);
      
        

        searchWrapper.add(searchBar);
        main.add(searchWrapper);

        main.add(Box.createVerticalStrut(36));

        // ── Shortcut icons ───────────────────────────────────────
        JPanel shortcuts = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        shortcuts.setBackground(Color.WHITE);

        shortcuts.add(makeShortcut("ChatGPT", new Color(212, 236, 212), "c"));
        shortcuts.add(makeShortcut("Web Store", new Color(212, 236, 212), "w"));
        shortcuts.add(makeShortcut("Add shortcut", new Color(230, 240, 230), "+"));

        main.add(shortcuts);

        add(main);
        setVisible(true);
    }

    // ── Google Logo ──────────────────────────────────────────────
    static class GoogleLogoLabel extends JComponent {
        private static final String LETTERS  = "Google";
        private static final Color[] COLORS  = {
            new Color(66, 133, 244),   // G - blue
            new Color(234, 67, 53),    // o - red
            new Color(251, 188, 5),    // o - yellow
            new Color(52, 168, 83),    // g - green
            new Color(234, 67, 53),    // l - red
            new Color(66, 133, 244),   // e - blue
        };
        GoogleLogoLabel() { setPreferredSize(new Dimension(270, 80)); }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setFont(new Font("Arial", Font.BOLD, 68));
            FontMetrics fm = g2.getFontMetrics();
            int x = 0;
            for (int i = 0; i < LETTERS.length(); i++) {
                g2.setColor(COLORS[i]);
                String ch = String.valueOf(LETTERS.charAt(i));
                g2.drawString(ch, x, 65);
                x += fm.stringWidth(ch);
            }
        }
    }

    // ── Shortcut tile ────────────────────────────────────────────
    static JPanel makeShortcut(String name, Color bg, String icon) {
        JPanel tile = new JPanel();
        tile.setLayout(new BoxLayout(tile, BoxLayout.Y_AXIS));
        tile.setBackground(Color.WHITE);

        JPanel circle = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(bg);
                g2.fillOval(0, 0, getWidth(), getHeight());
            }
        };
        circle.setPreferredSize(new Dimension(60, 60));
        circle.setMaximumSize(new Dimension(60, 60));
        circle.setOpaque(false);
        circle.setLayout(new GridBagLayout());

        JLabel ic = new JLabel(icon);
        ic.setFont(new Font("Arial", Font.BOLD, 22));
        ic.setForeground(new Color(60, 120, 60));
        circle.add(ic);

        JPanel circleWrap = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        circleWrap.setBackground(Color.WHITE);
        circleWrap.add(circle);
        tile.add(circleWrap);
        tile.add(Box.createVerticalStrut(6));

        JLabel lbl = new JLabel(name, SwingConstants.CENTER);
        lbl.setFont(new Font("Arial", Font.PLAIN, 12));
        lbl.setForeground(new Color(60, 60, 60));
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        tile.add(lbl);

        return tile;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GoogleUI::new);
    }
}