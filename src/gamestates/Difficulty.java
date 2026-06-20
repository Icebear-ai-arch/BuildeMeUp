
package gamestates;

import audio.AudioPlayer;
import build.me.up.group.project.Game;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import utilz.LoadSave;
import entities.Player;
import ui.DifficultyButton;
import ui.UIbutton;


public class Difficulty extends State implements Statemethods {

    private DifficultyButton[] buttons = new DifficultyButton[3];
    private BufferedImage backgroundImg;
    private Player player;
    private UIbutton back;
    public Difficulty(Game game) {
        super(game);
        loadButtons();
        loadBackgorund();
        uiButtons();
      
       
    }
    private void loadButtons() {
      buttons[0] = new DifficultyButton(Game.GAME_WIDTH/2 - 300,(int) (200 * Game.SCALE),0,Gamestate.EASYLEVELS);
      buttons[1] = new DifficultyButton(Game.GAME_WIDTH/2,(int) (200 * Game.SCALE),1,Gamestate.CH1);
      buttons[2] = new DifficultyButton(Game.GAME_WIDTH/2 + 300,(int) (200 * Game.SCALE),2,Gamestate.CH3);
    }
    private void loadBackgorund() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.DF_BG);
     //   menuWidth = (int)(backgroundImg.getWidth()*Game.SCALE);
       // menuHeight = (int)(backgroundImg.getHeight()*Game.SCALE);
        //menuX = Game.GAME_WIDTH/2 - menuWidth/2;
        //menuY = (int)(45 * Game.SCALE);
    }
    private void uiButtons() {
        back = new UIbutton(100,580,2,Gamestate.LEADERBOARD);
    }
    @Override
    public void update() {
        back.update();
     for(DifficultyButton db : buttons)
         db.update();
    
    }
    private boolean isIn(UIbutton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }
    

    @Override
    public void draw(Graphics g) {
        
     // g.drawImage(backgroundImg, menuX, menuY, menuWidth, menuHeight,null);
     g.drawImage(backgroundImg, 0, 0,Game.GAME_WIDTH, Game.GAME_HEIGHT,null);
       back.draw(g);  
        //  g.setColor(Color.BLACK);
        //g.setFont(new Font("Arial", Font.BOLD, 24));
        //g.drawString("MENU", Game.GAME_WIDTH/2 - 50, 200);
        //g.drawString("PRESS ENTER TO PLAY!!", Game.GAME_WIDTH/2 - 150, 250);
       for(DifficultyButton db: buttons)
       db.draw(g);
       
       
    }

    @Override
    public void mouseClicked(MouseEvent e) {
       
    }

    @Override
    public void mousePressed(MouseEvent e) {
       for(DifficultyButton db : buttons){
           if(isIn(e,db)){
               db.setMousePressed(true);
               break;
           }
       }
         if (isIn(back, e)) 
            back.setMousePressed(true);  
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (isIn(back, e)) {
        }  if (back.isMousePressed()) { 
                Gamestate.state = Gamestate.MENU;
            back.resetBools();
            
        }
        for(DifficultyButton db : buttons){
           if(isIn(e,db)){
             if(buttons[0].isMousePressed()){
                 Playing.Easylevel = true;
                 Playing.Hardlevel = false;
                 db.applyGamestate();
                 game.getAudioPlayer().playSong(AudioPlayer.MENU_1);   
                 break;
             }if(buttons[1].isMousePressed()){
                 Playing.Hardlevel = true;
                 Playing.Easylevel = false;
                 db.applyGamestate();
                 game.getAudioPlayer().playSong(AudioPlayer.MENU_1);   
                 break;
             }if(buttons[2].isMousePressed()){
                 Playing.Expertlevel = true;
                 Playing.Hardlevel = false;
                 Playing.Easylevel = false;
                 db.applyGamestate();
                 game.getAudioPlayer().playSong(AudioPlayer.MENU_1);   
                 break;
             }
           }
       }
        resetButtons();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        for(DifficultyButton db : buttons)
     db.setMouseOver(false);
         for(DifficultyButton db : buttons)
           if(isIn(e,db)){
               db.setMouseOver(true);
               break;
           }
          back.setMouseOver(false);
        if (isIn(back, e))
            back.setMouseOver(true);
        else if(!isIn(back, e))
            back.setMouseOver(false);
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
         for(DifficultyButton db : buttons){
             db.resetBools();
    }
         
         }
  


}