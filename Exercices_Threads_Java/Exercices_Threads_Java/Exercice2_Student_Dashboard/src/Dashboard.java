
import javax.swing.*;
import java.awt.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Dashboard extends JFrame {

    private JTextArea profileArea;
    private JTextArea gradesArea;
    private JTextArea scheduleArea;

    private StudentService service = new StudentService();

    private ExecutorService executor =
            Executors.newFixedThreadPool(3);

    private JButton loadButton;

    public Dashboard() {

        setTitle("Student Dashboard");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // Header
        JLabel title = new JLabel(
                "Student Dashboard",
                SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel subtitle = new JLabel(
                "Multithreading & CompletableFuture",
                SwingConstants.CENTER
        );

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.add(title);
        header.add(subtitle);

        // Text areas
        profileArea = createTextArea();
        gradesArea = createTextArea();
        scheduleArea = createTextArea();

        // Cards
        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 15));

        cards.add(createCard("PROFIL ETUDIANT", profileArea));
        cards.add(createCard("NOTES", gradesArea));
        cards.add(createCard("EMPLOI DU TEMPS", scheduleArea));

        // Button
        loadButton = new JButton("Charger le tableau de bord");
        loadButton.setFont(new Font("Arial", Font.BOLD, 16));

        loadButton.addActionListener(e -> chargerDonnees());

        JPanel bottom = new JPanel();
        bottom.add(loadButton);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(cards, BorderLayout.CENTER);
        mainPanel.add(bottom, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }

    private JTextArea createTextArea() {

        JTextArea area = new JTextArea("En attente...");
        area.setEditable(false);
        area.setFont(new Font("Arial", Font.PLAIN, 14));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        return area;
    }

    private JPanel createCard(String title, JTextArea area) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBorder(
                BorderFactory.createTitledBorder(title)
        );

        panel.add(new JScrollPane(area), BorderLayout.CENTER);

        return panel;
    }

    private void chargerDonnees() {

        loadButton.setEnabled(false);

        profileArea.setText("Chargement...");
        gradesArea.setText("Chargement...");
        scheduleArea.setText("Chargement...");

        executor.submit(() -> {
            String resultat = service.chargerProfil();

            SwingUtilities.invokeLater(() ->
                    profileArea.setText(resultat)
            );
        });

        executor.submit(() -> {
            String resultat = service.chargerNotes();

            SwingUtilities.invokeLater(() ->
                    gradesArea.setText(resultat)
            );
        });

        executor.submit(() -> {
            String resultat = service.chargerPlanning();

            SwingUtilities.invokeLater(() -> {
                scheduleArea.setText(resultat);
                loadButton.setEnabled(true);
            });
        });
    }
}


