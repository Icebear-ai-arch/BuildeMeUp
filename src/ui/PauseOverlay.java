
package ui;

import audio.AudioPlayer;
import build.me.up.group.project.Game;
import gamestates.Gamestate;
import gamestates.Playing;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.HashSet;
import utilz.LoadSave;
import static utilz.Constants.UI.PauseButtons.*;
import static utilz.Constants.UI.URMButton.*;
import static utilz.Constants.UI.VolumeButtons.*;
public class PauseOverlay {
    private Playing playing;
    private BufferedImage backgroundImg;
    private int bgX, bgY, bgW, bgH;
    private AudioOptions audioOptions;
  //  private SoundButton musicButton,sfxButton;
    private UrmButton menuB, replayB, unpauseB;
  //  private VolumeButton volumeButton;
    
    public PauseOverlay(Playing playing){
    this.playing = playing;
    loadBackground();
    audioOptions = playing.getGame().getAudioOptions();

    createUrmButton();

}
   
    private void createUrmButton() {
     int menuX = (int)(313 * Game.SCALE);
     int replayX = (int)(387 * Game.SCALE);
     int unpauseX = (int)(462 * Game.SCALE);
     int bY = (int)(325 * Game.SCALE);
     
     menuB = new UrmButton(menuX,bY,URM_SIZE,URM_SIZE,2);
      replayB = new UrmButton(replayX,bY,URM_SIZE,URM_SIZE,1);
      unpauseB = new UrmButton(unpauseX,bY,URM_SIZE,URM_SIZE,0);
      
    }
   
     private void loadBackground() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.PAUSE_BACKGROUND);
        bgW = (int)(backgroundImg.getWidth() * Game.SCALE);
        bgH = (int)(backgroundImg.getHeight() * Game.SCALE);
        bgX = Game.GAME_WIDTH/2 - bgW/2;
        bgY = (int)(25 * Game.SCALE);
    }
    public void update(){
    //    musicButton.update();
    //    sfxButton.update();
        
        menuB.update();
        replayB.update();
        unpauseB.update();
        
        audioOptions.update();
    //    volumeButton.update();
    }
    public void draw(Graphics g){
        //BACKGROUND
        g.drawImage(backgroundImg, bgX, bgY, bgW,bgH,null);
        //SOUND BUTTONS
    //    musicButton.draw(g);
    //    sfxButton.draw(g);
        //URMBUTTONS
         menuB.draw(g);
        replayB.draw(g);
        unpauseB.draw(g);
        audioOptions.draw(g);
        //VOLUME SLIDER
    //    volumeButton.draw(g);
    }
    public void mouseDragged(MouseEvent e) {
       audioOptions.mouseDragged(e);
    }
    public void mousePressed(MouseEvent e) {

        if (isIn(e,menuB))
            menuB.setMousePressed(true);
        else if (isIn(e,replayB))
            replayB.setMousePressed(true);
        else if (isIn(e,unpauseB))
            unpauseB.setMousePressed(true);
         else 
            audioOptions.mousePressed(e);
    }
   public void mouseReleased(MouseEvent e) {
    if (isIn(e, menuB)) {
        if (menuB.isMousePressed()) {
            playing.resetAll(); 
            System.out.println("yes na reset ");// Reset the game state
            playing.getGame().getAudioPlayer().playSong(AudioPlayer.BACKGROUNDSOUND );
            Gamestate.state = Gamestate.MENU; // Switch to the menu state
        }
    } else if (isIn(e, replayB)) {
        if (replayB.isMousePressed()) {
             playing.resetSome();
             playing.restart();
            Gamestate.state = Gamestate.PLAYING;
            System.out.println("BOOM REPLAY ");
        }
    } else if (isIn(e, unpauseB)) {
        if (unpauseB.isMousePressed()) {
            playing.unpauseGame();
        }
    } else
        audioOptions.mouseReleased(e);

    menuB.resetBools();
    replayB.resetBools();
    unpauseB.resetBools();

}
    public void mouseMoved(MouseEvent e) {
      menuB.setMouseOver(false);
      replayB.setMouseOver(false);
      unpauseB.setMouseOver(false);

        if(isIn(e,menuB))
            menuB.setMouseOver(true);
        else if(isIn(e,replayB))
            replayB.setMouseOver(true);
        else if(isIn(e,unpauseB))
            unpauseB.setMouseOver(true);
        else
            audioOptions.mouseMoved(e);
    }
private boolean isIn(MouseEvent e, PauseButton b){
   return b.getBounds().contains(e.getX(),e.getY()); 
} 

   
    /*public void keyPressed(KeyEvent e) {
       switch(e.getKeyCode()){
         
           case KeyEvent.VK_A:    
               case KeyEvent.VK_LEFT:
                          player.setLeft(true);
               break;
       //    case KeyEvent.VK_S:
         //                 player.setDown(true);
           //    break;
           case KeyEvent.VK_D:
               case KeyEvent.VK_RIGHT:
                          player.setRight(true);
              
                          break;
                          
           case KeyEvent.VK_ESCAPE:
               case KeyEvent.VK_BACK_SPACE:
               Gamestate.state = Gamestate.MENU;
                          break;
         
       }
    }


    public void keyReleased(KeyEvent e) {
       switch(e.getKeyCode()){
        //   case KeyEvent.VK_W:
          //                gamePanel.getGame().getPlayer().setUp(false);
            //   break;
           case KeyEvent.VK_A:    
               case KeyEvent.VK_LEFT:
                          player.setLeft(false);
               break;
          // case KeyEvent.VK_S:
            //              player.setDown(false);
              // break;
           case KeyEvent.VK_D:
               case KeyEvent.VK_RIGHT:
                          player.setRight(false);
               break;
    }
       }*/

    

    
       

   
    }

