package SpaceShuttleShoot;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
import java.awt.Rectangle;
import java.io.IOException;
import java.awt.Image;
import javax.imageio.ImageIO;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Gamepanel extends JPanel implements Runnable {
    // Setting
    // Declaring the game screen size
    final int originalTileSize = 16;// tiles for all character like pixel
    // scale the size of character so that its big for high resolution device
    final int scale = 3;// times 3

    final JFrame frame;

    // its tileSize but i used titlesize!
    final int titleSize = originalTileSize * scale;
    final int maxScreenCol = 16;
    final int maxScreenRow = 12;
    final int screenWidth = titleSize * maxScreenCol;// 768 pixels
    public final int screenHeight = titleSize * maxScreenRow;// 576 pixels
    int FPS = 60;// FPS for game.. Frames per second
    boolean gameOver = false;

    // changing to New style using swing
    // making an aray bullets that holds all bullets
    ArrayList<Bullet> bullets = new ArrayList<>();
    // making an array that holds all enemies
    ArrayList<Enemy> enemies = new ArrayList<>();
    long lastShotTime = 0;
    int shootCooldown = 300;

    int score = 0;

    int bulletsFired = 0;

    Image backgroundImage;

    UserInput KeyH = new UserInput();
    Thread gameThread;// like a clock to start stop the project --like repeat game

    // defining the player using player.java

    Player player;
    // Making the reward on no enemies
    boolean bonusAwarded = false;
    long bonusShownTime = 0;
    boolean showBonus = false;

    public void Characterdefine() {
        // declaring player
        int startX = (screenWidth / 2) - (titleSize / 2);
        int startY = screenHeight - titleSize - 10;
        int ShuttleSize = 80;
        player = new Player(startX, startY, ShuttleSize, 4, GameSettings.selectedCharacterColor);

        // making enemies
        // for (int i = 0; i < 5; i++) {
        // enemies.add(new Enemy(50 + i * 60, 50)); // enemies lined up at y = 50
        // }

        // generating enemy randomly
        int[] possibleX = { 50, 150, 250, 350, 450, 550, 650 };
        Collections.shuffle(Arrays.asList(possibleX));
        for (int i = 0; i < 5; i++) {
            enemies.add(new Enemy(possibleX[i], 50));
        }

    }

    public Gamepanel(JFrame frame) {
        this.frame = frame;
        setLayout(null);
        Characterdefine();

        try

        {
            backgroundImage = ImageIO.read(getClass().getResource("/SpaceShuttleShoot/images/background.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // making the size of this class Jpanel
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);// for better rendering peformance
        this.addKeyListener(KeyH);// inserting user input to game
        this.setFocusable(true);// GamePanel will be focused to receive user key input

    }

    public void startGameThread() {
        // passing gamepanel class to this constructor

        gameThread = new Thread(this);
        gameThread.start();

    }

    @Override
    public void run() {
        double drawInterval = 1000000000.0 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while (gameThread != null) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                repaint();// calling repaint function
                delta--;
            }
        }
    }

    public void update() {
        if (gameOver) {
            if (KeyH.restartPressed) {
                restartGame();
            }
            return; // Skip rest of game logic
        }

        player.update(KeyH, screenWidth, screenHeight);
        long now = System.currentTimeMillis();
        if (KeyH.spacePressed) {

            if (now - lastShotTime > shootCooldown) {
                bullets.add(new Bullet(player.x + player.width / 2 - 2, player.y));
                lastShotTime = now;
                SoundPlayer shootSound = new SoundPlayer();
                shootSound.playSound("shoot.wav", false); // play once

                bulletsFired++; // increment bullet fired count

                // spawn new enemies every 5 bullets fired
                if (bulletsFired % 6 == 0) {
                    spawnEnemies(5);
                }
            }
        }
        // move bullet
        for (

                int i = 0; i < bullets.size(); i++) {
            Bullet b = bullets.get(i);
            b.update();

            if (!b.active)
                bullets.remove(i--);

            // decreasing life of enemy: Collison detection
            for (Enemy e : enemies) {
                if (e.life > 0 && new Rectangle(b.x, b.y, 5, 10).intersects(e.getBounds())) {
                    e.life -= 1;
                    b.active = false;
                    score += 100;
                    break;
                }
            }
        }
        // enemy bullet
        // Enemy bullets update
        for (Enemy e : enemies) {
            e.update(now);

            for (int j = 0; j < e.enemyBullets.size(); j++) {
                EnemyBullet eb = e.enemyBullets.get(j);
                if (eb.getBounds().intersects(player.getBounds())) {
                    player.takeDamage();
                    eb.active = false;
                }
            }
        }
        // After all bullets processed and enemies hit
        enemies.removeIf(e -> e.life <= 0);

        if (player.lives < 1) {
            gameOver = true;
            HighScoreManager.saveHighScore(score);
                JButton menuBtn = new JButton("Menu");
                menuBtn.setBounds(10, 10, 100, 30);
                menuBtn.setBackground(new Color(0, 0, 0, 180));
                menuBtn.setForeground(Color.WHITE);
                menuBtn.setFocusPainted(false);
                menuBtn.addActionListener(e -> {
                    gameThread = null;
                    MainMenu menu = new MainMenu(frame);
                    frame.setContentPane(menu);
                    frame.revalidate();
                    menu.requestFocusInWindow();
                });
                add(menuBtn);
        }

        // detect for no enemies on screen
        if (enemies.isEmpty() && !bonusAwarded) {
            score += 1000;
            showBonus = true;
            bonusShownTime = System.currentTimeMillis();
            bonusAwarded = true;
        }
        if (showBonus && System.currentTimeMillis() - bonusShownTime > 1000) {
            spawnEnemies(10); // spawn 10 new enemies
            showBonus = false;
            bonusAwarded = false;
        }

    }

    public void restartGame() {
        gameOver = false;
        KeyH.restartPressed = false;
        bullets.clear();
        enemies.clear();
        score = 0;
        lastShotTime = 0;
        bulletsFired = 0;

        Characterdefine();

    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Draw background
        if (backgroundImage != null) {
            g2.drawImage(backgroundImage, 0, 0, screenWidth, screenHeight, null);
        } else {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, screenWidth, screenHeight);
        }

        // Draw player, bullets, enemies
        player.draw(g2);
        for (Bullet b : bullets)
            b.draw(g2);
        for (Enemy e : enemies)
            e.draw(g2);

        // Draw HUD (score and lives)
        g2.setColor(Color.WHITE);
        g2.drawString("Score: " + score, screenWidth - 100, 20);
        if (player.lives > 0) {
            g2.drawString("life: " + player.lives, 0, 20);
        }

        // If game over, draw dark overlay + messages
        if (gameOver) {
            // Dark translucent overlay
            g2.setColor(new Color(0, 0, 0, 150)); // black with alpha 150/255
            g2.fillRect(0, 0, screenWidth, screenHeight);

            // Draw game over text
            g2.setColor(Color.RED);
            g2.setFont(new Font("Arial", Font.BOLD, 36));
            g2.drawString("GAME OVER", screenWidth / 2 - 100, screenHeight / 2 - 10);

            g2.setFont(new Font("Arial", Font.PLAIN, 24));
            g2.drawString("Press R to Restart", screenWidth / 2 - 90, screenHeight / 2 + 30);

            // No need to draw further after game over
            return;
        }

        // If bonus shown
        if (showBonus) {
            g2.setColor(Color.YELLOW);
            g2.setFont(new Font("Arial", Font.BOLD, 24));
            g2.drawString("BONUS +1000", screenWidth / 2 - 80, screenHeight / 2 - 50);
        }
    }

    private void spawnEnemies(int count) {
        Random rand = new Random();
        int[] possibleX = { 50, 130, 210, 290, 370, 450, 530, 610, 690 };
        int y = 50; // fixed Y position

        int attempts = 0;
        int spawned = 0;
        int maxAttempts = 30;

        while (spawned < count && attempts < maxAttempts) {
            int x = possibleX[rand.nextInt(possibleX.length)];
            Rectangle newEnemyRect = new Rectangle(x, y, 40, 40); // assuming 40x40 size

            boolean overlaps = false;
            for (Enemy e : enemies) {
                if (newEnemyRect.intersects(e.getBounds())) {
                    overlaps = true;
                    break;
                }
            }

            if (!overlaps) {
                enemies.add(new Enemy(x, y));
                spawned++;
            }

            attempts++;
        }
    }

}