package SpaceShuttleShoot;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import javax.imageio.ImageIO;

public class Enemy {
    int x, y, width = 40, height = 30;
    int life = 1;
    Image enemyImage;
    long nextShootTime;
    int shootInterval;

    public ArrayList<EnemyBullet> enemyBullets = new ArrayList<>();

    long lastShotTime = 0;
    int shootCooldown = 2000;
    Random rand = new Random();
    int speed = 2;
    int zigzagAngle = 0; // For zigzag movement

    public Enemy(int x, int y) {
        this.x = x;
        this.y = y;

        // Add these inside the constructor
        Random rand = new Random();
        shootInterval = 1000 + rand.nextInt(2000); // 1–3 seconds
        nextShootTime = System.currentTimeMillis() + rand.nextInt(shootInterval);

        try {
            enemyImage = ImageIO.read(getClass().getResource("/SpaceShuttleShoot/images/emenyGreen.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void update(long currentTime) {
        if (life > 0) {
            // Zig-zag horizontal movement only
            x += (int) (Math.sin(Math.toRadians(zigzagAngle)) * speed);
            // y remains fixed — no vertical movement

            zigzagAngle += 10;

            // Optional: keep enemy within screen horizontally
            if (x < 0)
                x = 0;
            if (x > 768 - width)
                x = 768 - width; // replace 768 with your screenWidth if accessible

            // Shooting logic
            if (currentTime >= nextShootTime) {
                int bulletX = x + width / 2 - 2;
                int bulletY = y + height;
                enemyBullets.add(new EnemyBullet(bulletX, bulletY));
                nextShootTime = currentTime + shootInterval; // schedule next random shot
            }

        }

        // Update bullets
        for (int i = 0; i < enemyBullets.size(); i++) {
            enemyBullets.get(i).update();
            if (!enemyBullets.get(i).active)
                enemyBullets.remove(i--);
        }
    }

    public void draw(Graphics2D g2) {
        if (life > 0) {
            if (enemyImage != null) {
                g2.drawImage(enemyImage, x, y, width, height, null);
            } else {
                g2.setColor(Color.RED);
                g2.fillRect(x, y, width, height);
            }
            for (EnemyBullet eb : enemyBullets)
                eb.draw(g2);
        }
    }

    public void drawBullets(Graphics2D g2) {
        for (EnemyBullet b : enemyBullets)
            b.draw(g2);
    }

    public ArrayList<EnemyBullet> getEnemyBullets() {
        return enemyBullets;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}
