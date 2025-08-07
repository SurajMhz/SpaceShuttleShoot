package SpaceShuttleShoot;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Player {
    int x, y;
    int width=60, height=60;
    int speed;
    int lives = 3;
    Image playerImage;

    public Player(int x, int y, int size, int speed,String color) {
        this.x = x;
        this.y = y;
        this.width = size;
        this.height = size;
        this.speed = speed;
        try {
        if (color.equals("blue")) {
            playerImage = ImageIO.read(getClass().getResource("/SpaceShuttleShoot/images/playerBlue.png"));
        } else {
            playerImage = ImageIO.read(getClass().getResource("/SpaceShuttleShoot/images/playerRed.png"));
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}
    

    public void update(UserInput input, int screenWidth, int screenHeight) {
        if (input.leftPressed)
            x -= speed;
        if (input.rightPressed)
            x += speed;

        if (x < 0)
            x = 0;
        if (x > screenWidth - width)
            x = screenWidth - width;
    }

    public void draw(Graphics2D g2) {
        if (playerImage != null) {
            g2.drawImage(playerImage, x, y, width, width, null);
        } else {
        g2.setColor(Color.WHITE);
        g2.fillRect(x, y, width, height);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public boolean isAlive() {
        return lives > 0;
    }

    public void takeDamage() {
        lives--;
    }
}
