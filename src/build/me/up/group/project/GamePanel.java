
package build.me.up.group.project;

import inputs.KeyboardInputs;
import inputs.MouseInputs;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import static build.me.up.group.project.Game.GAME_HEIGHT;
import static build.me.up.group.project.Game.GAME_WIDTH;
import static utilz.Constants.PlayerConstants.*;
import static utilz.Constants.Directions.*;

public class GamePanel extends JPanel{
    
    private MouseInputs mouseInputs;
    private Game game;
    
public GamePanel(Game game){
    
    mouseInputs = new MouseInputs(this);
    this.game = game;
    setPanelSize();
    addKeyListener(new KeyboardInputs(this));
    addMouseListener(mouseInputs);
    addMouseMotionListener(mouseInputs);
    }
    
    private void setPanelSize() {
        Dimension size = new Dimension(GAME_WIDTH, GAME_HEIGHT);
        setPreferredSize(size);
        System.out.println("size: " + GAME_WIDTH + " : " + GAME_HEIGHT);
    }

    public void updateGame(){

    }
    public void paintComponent(Graphics g){
         super.paintComponent(g); 
         
         game.render(g);
    }

public Game getGame(){
    return game;
}
   




    
}
