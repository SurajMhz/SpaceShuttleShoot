package SpaceShuttleShoot;

import java.io.*;

public class HighScoreManager {
    private static final String FILE_PATH = "highscore.txt";

    public static int loadHighScore() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            return Integer.parseInt(reader.readLine());
        } catch (IOException | NumberFormatException e) {
            return 0; // default if no file or error
        }
    }

    public static void saveHighScore(int score) {
        int currentHigh = loadHighScore();
        if (score > currentHigh) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
                writer.write(String.valueOf(score));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
