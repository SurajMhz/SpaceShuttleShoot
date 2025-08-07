package SpaceShuttleShoot;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class CharacterSelectMenu extends JPanel {
     final JFrame frame;
    private String selectedColor = GameSettings.selectedCharacterColor;

    private JLabel redLabel;
    private JLabel blueLabel;

    public CharacterSelectMenu(JFrame frame) {
        this.frame = frame;
        setPreferredSize(new Dimension(768, 576));
        setLayout(null);
        setBackground(Color.BLACK);

        // --- Thumbnail dimensions ---
        int thumbW = 150, thumbH = 150;

        // --- Load and scale red image ---
        BufferedImage redBuf = null;
        BufferedImage blueBuf = null;
        try {
            redBuf = ImageIO.read(getClass().getResource("/SpaceShuttleShoot/images/playerRed.png"));
            blueBuf = ImageIO.read(getClass().getResource("/SpaceShuttleShoot/images/playerBlue.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        Image redScaled = redBuf.getScaledInstance(thumbW, thumbH, Image.SCALE_SMOOTH);
        Image blueScaled = blueBuf.getScaledInstance(thumbW, thumbH, Image.SCALE_SMOOTH);
        ImageIcon redIcon = new ImageIcon(redScaled);
        ImageIcon blueIcon = new ImageIcon(blueScaled);

        // --- Create labels ---
        redLabel = new JLabel(redIcon);
        redLabel.setBounds(200, 150, thumbW, thumbH);
        redLabel.setBorder(BorderFactory.createLineBorder(
            selectedColor.equals("red") ? Color.YELLOW : Color.GRAY, 3));

        blueLabel = new JLabel(blueIcon);
        blueLabel.setBounds(400, 150, thumbW, thumbH);
        blueLabel.setBorder(BorderFactory.createLineBorder(
            selectedColor.equals("blue") ? Color.YELLOW : Color.GRAY, 3));

        add(redLabel);
        add(blueLabel);

        // --- Click listeners to choose ---
        redLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectedColor = "red";
                updateBorders();
            }
        });
        blueLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectedColor = "blue";
                updateBorders();
            }
        });

        // --- Confirm and Back buttons ---
        JButton confirmBtn = new JButton("Confirm");
        confirmBtn.setBounds(300, 330, 150, 40);
        confirmBtn.addActionListener( e-> {
            GameSettings.selectedCharacterColor = selectedColor;
            JOptionPane.showMessageDialog(this,
                "Character selected: " + selectedColor);
        });

        JButton backBtn = new JButton("Back to Menu");
        backBtn.setBounds(300, 390, 150, 40);
        backBtn.addActionListener(e -> {
            MainMenu menu = new MainMenu(frame);
            frame.setContentPane(menu);
            frame.revalidate();
            menu.requestFocusInWindow();
        });

        add(confirmBtn);
        add(backBtn);
    }

    private void updateBorders() {
        redLabel.setBorder(BorderFactory.createLineBorder(
            selectedColor.equals("red") ? Color.YELLOW : Color.GRAY, 3));
        blueLabel.setBorder(BorderFactory.createLineBorder(
            selectedColor.equals("blue") ? Color.YELLOW : Color.GRAY, 3));
        repaint();
    }
}
