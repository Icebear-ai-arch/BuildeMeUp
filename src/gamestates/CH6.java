

package gamestates;

import build.me.up.group.project.Game;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import utilz.LoadSave;
import entities.Player;
import ui.NB_Button;


public class CH6 extends State implements Statemethods {

    private NB_Button next;
    private BufferedImage backgroundImg;
    private Player player;
    public CH6(Game game) {
        super(game);
        loadButton();
        loadBackgorund();
      
       
    }
    private void loadButton() {
      next = new NB_Button(100,580,1,Gamestate.CH6);
    }
    private void loadBackgorund() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.CHAP6);
     //   menuWidth = (int)(backgroundImg.getWidth()*Game.SCALE);
       // menuHeight = (int)(backgroundImg.getHeight()*Game.SCALE);
        //menuX = Game.GAME_WIDTH/2 - menuWidth/2;
        //menuY = (int)(45 * Game.SCALE);
    }
    private boolean isIn(NB_Button b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }
    @Override
    public void update() {
     next.update();
    
    }

    @Override
    public void draw(Graphics g) {
     // g.drawImage(backgroundImg, menuX, menuY, menuWidth, menuHeight,null);
     g.drawImage(backgroundImg, 0, 0,Game.GAME_WIDTH, Game.GAME_HEIGHT,null);
      //  g.setColor(Color.BLACK);
        //g.setFont(new Font("Arial", Font.BOLD, 24));
        //g.drawString("MENU", Game.GAME_WIDTH/2 - 50, 200);
        //g.drawString("PRESS ENTER TO PLAY!!", Game.GAME_WIDTH/2 - 150, 250);
       next.draw(g);
    
       
    }

    @Override
    public void mouseClicked(MouseEvent e) {
       
    }

    @Override
    public void mousePressed(MouseEvent e) {
      if (isIn(next, e)) 
            next.setMousePressed(true);
           
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (isIn(next, e)) {
        }  if (next.isMousePressed()) { 
                Gamestate.state = Gamestate.CH7;
            next.resetBools();
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
       next.setMouseOver(false);
        if (isIn(next, e))
            next.setMouseOver(true);
        else if(!isIn(next, e))
            next.setMouseOver(false);
    }

    @Override
    public void keyPressed(KeyEvent e) {
     if(e.getKeyCode()== KeyEvent.VK_ENTER)
         Gamestate.state = Gamestate.PLAYING;
    }

    @Override
    public void keyReleased(KeyEvent e) {
     
    }

    
         
  


}