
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
import ui.NB_Button;


public class CH1 extends State implements Statemethods {

    private NB_Button[] buttons = new NB_Button[3];
    private BufferedImage backgroundImg;
    private Player player;
    public CH1(Game game) {
        super(game);
        loadButtons();
        loadBackgorund();
      
       
    }
    private void loadButtons() {
      buttons[0] = new NB_Button(Game.GAME_WIDTH/2 - 300,(int) (200 * Game.SCALE)+300,0,Gamestate.DIFFICULTY);
      buttons[1] = new NB_Button(Game.GAME_WIDTH/2,(int) (200 * Game.SCALE)+300,1,Gamestate.CH2);
      buttons[2] = new NB_Button(Game.GAME_WIDTH/2 + 300,(int) (200 * Game.SCALE)+300,2,Gamestate.HARDLEVELS);
    }
    private void loadBackgorund() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.CHAP1);
     //   menuWidth = (int)(backgroundImg.getWidth()*Game.SCALE);
       // menuHeight = (int)(backgroundImg.getHeight()*Game.SCALE);
        //menuX = Game.GAME_WIDTH/2 - menuWidth/2;
        //menuY = (int)(45 * Game.SCALE);
    }
    
    @Override
    public void update() {
     for(NB_Button nb : buttons)
         nb.update();
    
    }

    @Override
    public void draw(Graphics g) {
     // g.drawImage(backgroundImg, menuX, menuY, menuWidth, menuHeight,null);
     g.drawImage(backgroundImg, 0, 0,Game.GAME_WIDTH, Game.GAME_HEIGHT,null);
      //  g.setColor(Color.BLACK);
        //g.setFont(new Font("Arial", Font.BOLD, 24));
        //g.drawString("MENU", Game.GAME_WIDTH/2 - 50, 200);
        //g.drawString("PRESS ENTER TO PLAY!!", Game.GAME_WIDTH/2 - 150, 250);
       for(NB_Button nb: buttons)
       nb.draw(g);
    
       
    }

    @Override
    public void mouseClicked(MouseEvent e) {
       
    }

    @Override
    public void mousePressed(MouseEvent e) {
       for(NB_Button nb : buttons){
           if(isIn(e,nb)){
               nb.setMousePressed(true);
               break;
           }
       }
           
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        for(NB_Button nb : buttons){
           if(isIn(e,nb)){
               if(isIn(e,nb)){
               if(buttons[0].isMousePressed()){
            Playing.Easylevel = false;
            Playing.Hardlevel = false;
            Playing.Expertlevel = false;
                   game.getAudioPlayer().playSong(AudioPlayer.BACKGROUNDSOUND );
                   nb.applyGamestate();}
               else if(buttons[1].isMousePressed()){nb.applyGamestate();}
               else if(buttons[2].isMousePressed()){nb.applyGamestate();}
               break;
           }
           }
       }
        resetButtons();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        for(NB_Button nb : buttons)
     nb.setMouseOver(false);
         for(NB_Button nb : buttons)
           if(isIn(e,nb)){
               nb.setMouseOver(true);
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
         for(NB_Button nb : buttons){
             nb.resetBools();
    }
         
         }
  


}