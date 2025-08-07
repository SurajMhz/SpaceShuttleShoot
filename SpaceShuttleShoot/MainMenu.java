package SpaceShuttleShoot;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.imageio.ImageIO;
import java.io.IOException;

public class MainMenu extends JPanel {
    Image backgroundImage;

    public MainMenu(JFrame frame) {
        setPreferredSize(new Dimension(768, 576));
        setLayout(null);

        // Load background image
        try {
            backgroundImage = ImageIO.read(getClass().getResource("/SpaceShuttleShoot/images/back1.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Create buttons
        JButton playButton = new JButton("Play Game");
        JButton characterButton = new JButton("Change Character");
        JButton highScoreButton = new JButton("HighScore");
        JButton quitButton = new JButton("Quit");

        // Set bounds BEFORE adding to panel
        playButton.setBounds(280, 180, 200, 40);
        characterButton.setBounds(280, 240, 200, 40);
        highScoreButton.setBounds(280, 300, 200, 40);
        quitButton.setBounds(280, 360, 200, 40);

        JButton[] buttons = { playButton, characterButton, highScoreButton, quitButton };
        for (JButton btn : buttons) {
            btn.setBorderPainted(false);
            btn.setContentAreaFilled(true);
            btn.setOpaque(true);
            btn.setMargin(new Insets(0, 0, 0, 0));
            add(btn);
        }

        // Button actions
        playButton.addActionListener(e -> {
            Gamepanel gp = new Gamepanel(frame);
            frame.setContentPane(gp);
            frame.revalidate();
            gp.startGameThread();
            gp.requestFocusInWindow();
        });

        characterButton.addActionListener(e -> {
            CharacterSelectMenu charMenu = new CharacterSelectMenu(frame);
            frame.setContentPane(charMenu);
            frame.revalidate();
            charMenu.requestFocusInWindow();
        });

        highScoreButton.addActionListener(e -> {
            int high = HighScoreManager.loadHighScore();
            JOptionPane.showMessageDialog(this, "High Score: " + high, "High Score", JOptionPane.INFORMATION_MESSAGE);
        });

        quitButton.addActionListener(e -> System.exit(0));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
