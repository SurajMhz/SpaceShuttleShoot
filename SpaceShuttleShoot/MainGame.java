package SpaceShuttleShoot;

import javax.swing.JFrame;
// import javax.swing.JLabel;

public class MainGame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("SpaceShuttleShoot");
        // mainmenu
        MainMenu menu = new MainMenu(frame);
        frame.setContentPane(menu);

        // // JLabel Score =new JLabel("YOUR SCORE HERE");
        // Gamepanel gamepanel=new Gamepanel();
        // gamepanel.startGameThread();
        // // frame.add(Score);
        // frame.add(gamepanel);

        frame.pack();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        // // Ensures key input works reliably
        // gamepanel.requestFocusInWindow();
    }
}
