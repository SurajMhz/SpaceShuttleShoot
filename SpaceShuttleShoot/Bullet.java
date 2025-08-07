package SpaceShuttleShoot;

import java.awt.*;

public class Bullet {
   public int x, y, speed = 10;
   public boolean active = true;

    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
        y -= speed;
        if (y < 0) active = false;
    }

    public void draw(Graphics2D g2) {
        if (active) {
            g2.setColor(Color.RED);
            g2.fillRect(x, y, 5, 10);
        }
    }
}
