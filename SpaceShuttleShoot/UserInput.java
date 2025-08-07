package SpaceShuttleShoot;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class UserInput implements KeyListener{


    public boolean leftPressed,rightPressed,spacePressed;
     public boolean restartPressed = false;

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code=e.getKeyCode();
        if(code==KeyEvent.VK_A || code == KeyEvent.VK_LEFT){
            leftPressed=true;
        }
        if(code==KeyEvent.VK_D || code == KeyEvent.VK_RIGHT){
            rightPressed=true;
        }
        if(code==KeyEvent.VK_SPACE){
            spacePressed=true;
        }
        if (code == KeyEvent.VK_R){
            restartPressed = true;
        } 
        
    
    }

    @Override
public void keyReleased(KeyEvent e) {
    int code = e.getKeyCode();

    if(code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT){
        leftPressed = false;
    }
    if(code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT){
        rightPressed = false;
    }
    if(code == KeyEvent.VK_SPACE){
        spacePressed = false;
    }
    if(code == KeyEvent.VK_R){
        restartPressed = false;
    }
}

   
    
}
