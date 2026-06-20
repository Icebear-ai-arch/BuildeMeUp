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
import ui.ExitButton;


public class ExitStart extends State implements Statemethods {

    private ExitButton[] buttons = new ExitButton[2];
    private BufferedImage backgroundImg;
    private Player player;
    public ExitStart(Game game) {
        super(game);
        loadButtons();
        loadBackgorund();
      
       
    }
    private void loadButtons() {
      buttons[0] = new ExitButton(Game.GAME_WIDTH/2 - 200,(int) (200 * Game.SCALE)-50,0,Gamestate.QUIT);
      buttons[1] = new ExitButton(Game.GAME_WIDTH/2+200,(int) (200 * Game.SCALE)-50,1,Gamestate.MENUSTART);
 
    }
    private void loadBackgorund() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.EXIT_START);
     //   menuWidth = (int)(backgroundImg.getWidth()*Game.SCALE);
       // menuHeight = (int)(backgroundImg.getHeight()*Game.SCALE);
        //menuX = Game.GAME_WIDTH/2 - menuWidth/2;
        //menuY = (int)(45 * Game.SCALE);
    }
    
    @Override
    public void update() {
     for(ExitButton db : buttons)
         db.update();
    
    }

    @Override
    public void draw(Graphics g) {
     // g.drawImage(backgroundImg, menuX, menuY, menuWidth, menuHeight,null);
     g.drawImage(backgroundImg, 0, 0,Game.GAME_WIDTH, Game.GAME_HEIGHT,null);
      //  g.setColor(Color.BLACK);
        //g.setFont(new Font("Arial", Font.BOLD, 24));
        //g.drawString("MENU", Game.GAME_WIDTH/2 - 50, 200);
        //g.drawString("PRESS ENTER TO PLAY!!", Game.GAME_WIDTH/2 - 150, 250);
       for(ExitButton db: buttons)
       db.draw(g);
    
       
    }

    @Override
    public void mouseClicked(MouseEvent e) {
       
    }

    @Override
    public void mousePressed(MouseEvent e) {
       for(ExitButton xb : buttons){
           if(isIn(e,xb)){
               xb.setMousePressed(true);
               break;
           }
       }
           
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        for(ExitButton xb : buttons){
           if(isIn(e,xb)){
             if(buttons[0].isMousePressed()){
                 xb.applyGamestate();
                 break;
             }if(buttons[1].isMousePressed()){
                 xb.applyGamestate();
                 break;
            
             }
           }
       }
        resetButtons();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        for(ExitButton xb : buttons)
     xb.setMouseOver(false);
         for(ExitButton xb : buttons)
           if(isIn(e,xb)){
               xb.setMouseOver(true);
               break;
           }
    }

    @Override
    public void keyPressed(KeyEvent e) {
     if(e.getKeyCode()== KeyEvent.VK_ENTER)
         Gamestate.state = Gamestate.PLAYING;
    }

    @Override
    public void keyReleased(KeyEvent e) {
     
    }

    private void resetButtons() {
         for(ExitButton db : buttons){
             db.resetBools();
    }
         
         }
  


}
