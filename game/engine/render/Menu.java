package render;

import events.EventHandler;
import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Menu class to handle the game's starting menu.
 */
public class Menu extends JPanel {
    public boolean active = true;  // Controls when the menu is active
    public Button startButton;
    public Button instructionButton;
    public Button exitButton;
    @SuppressWarnings("rawtypes")
    public JComboBox comboBox;
    public String[] levels;
    private int numberOfLevels = 5;
    EventHandler eventHandler;
    public JPanel instructionsPanel;

    /**
     * The constructor of the menu.
     */
    public Menu(EventHandler eventHandler) {
        this.eventHandler = eventHandler;

        setFocusable(true);
        setBackground(new Color(34, 139, 34));  // Jungle green background
        setVisible(true);
        

        startButton = new Button("Start Game");
        this.add(startButton);

        instructionButton = new Button("Instructions");
        this.add(instructionButton);

        exitButton = new Button("Exit Game");
        this.add(exitButton);


        levels = generateLevelOptions(numberOfLevels);
        comboBox = new JComboBox<>(levels);
        this.add(comboBox);
        
        layoutMenuComponents();
        initializeInstructionsPanel();
        //updateButtonLabels();
    }

    private void initializeInstructionsPanel() {
        instructionsPanel = new JPanel();
        instructionsPanel.setBackground(new Color(255, 255, 240));
        instructionsPanel.setBounds(450, 150, 500, 300);
        instructionsPanel.setLayout(null);
        instructionsPanel.setVisible(false);  // Start hidden

        JLabel instructionsText = new JLabel("<html><body style='width: 350px;'>"
                + "<h3>Game Instructions</h3>"
                + "<p>Use A/left key and D/right key to move left and right, "
                + "W/up key/Space bar to jump and S/down key to fall faster.</p>"
                + "<p>Press 'Start game' to begin your adventure and navigate the jungle!."
                + "Select your level, "
                + "and enjoy the game!</p>"
                + "</body></html>");
        instructionsText.setFont(new Font("Arial", Font.PLAIN, 14));
        instructionsText.setBounds(20, 20, 500, 260);
        instructionsPanel.add(instructionsText);
        
        // Optional border for the panel
        instructionsPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        
        this.add(instructionsPanel);
    }

    /**
     * I do not really get why this does not work.
     * I left it here just in case.
     */
    public void updateButtonLabels() {
        // Set button labels depending on whether the game has started or not
        if (eventHandler.gameStarted) {
            startButton.setLabel("Resume");
            exitButton.setLabel("Quit Level");
        } else {
            startButton.setLabel("Start Game");
            exitButton.setLabel("Exit Game");
        }
    }

    private String[] generateLevelOptions(int numberOfLevels) {
        String[] levelOptions = new String[numberOfLevels + 1];  // +1 for the "Levels" label
        levelOptions[0] = "Levels";  // First option is always "Levels"
        for (int i = 1; i <= numberOfLevels; i++) {
            levelOptions[i] = "Level " + i;  // Generate "Level 1", "Level 2", etc.
        }
        return levelOptions;
    }

    // Method to set layout for the buttons and combo box
    private void layoutMenuComponents() {
        setLayout(null);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Jungle-themed colors
        Color jungleYellow = new Color(255, 223, 0);

        // Set the title font and draw it
        g.setFont(new Font("Papyrus", Font.BOLD, 70));  // Jungle-like font
        g.setColor(jungleYellow);
        g.drawString("Jungle Javelin", getWidth() / 2 - 250, 150);  // Title centered at the top

        startButton.setBounds(getWidth() / 4 - 150, 250, 300, 75);
        comboBox.setBounds(getWidth() * 3 / 4 - 150, 250, 300, 75);
        instructionButton.setBounds(getWidth() / 4 - 150, 500, 300, 75);
        exitButton.setBounds(getWidth() * 3 / 4 - 150, 500, 300, 75);
    }

    public boolean isActive() {
        return active;
    }
}
