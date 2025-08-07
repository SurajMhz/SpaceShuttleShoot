package SpaceShuttleShoot;

import java.awt.*;

public class EnemyBullet {
    public int x, y, speed = 6;
    public boolean active = true;

    public EnemyBullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
        y += speed;
        if (y > 600) active = false; // off screen
    }

    public void draw(Graphics2D g2) {
        if (active) {
            g2.setColor(Color.YELLOW);
            g2.fillRect(x, y, 5, 10);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 5, 10);
    }
}
