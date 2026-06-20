
package gamestates;

import build.me.up.group.project.Game;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import ui.MenuStartBT;
import utilz.LoadSave;
import entities.Player;

public class MenuStart extends State implements Statemethods {

    private MenuStartBT[] buttons = new MenuStartBT[4];
    private BufferedImage backgroundImg;
    private int menuX, menuY, menuWidth, menuHeight;
    private Player player;
    private boolean isLoading = true;
    private float loadingProgress = 0;
    private final float loadingSpeed = 0.1f; // Adjust this value to change the loading speed

    public MenuStart(Game game) {
        super(game);
        loadBackground();
        loadButtons();
    }

    private void loadButtons() {
        buttons[0] = new MenuStartBT(Game.GAME_WIDTH / 2, (int) (150 * Game.SCALE) + 20, 0, Gamestate.SIGNUP);
        buttons[1] = new MenuStartBT(Game.GAME_WIDTH / 2, (int) (220 * Game.SCALE) - 20, 1, Gamestate.LOGIN);
        buttons[2] = new MenuStartBT(Game.GAME_WIDTH / 2, (int) (290 * Game.SCALE) - 60, 2, Gamestate.HELPSTART);
        buttons[3] = new MenuStartBT(Game.GAME_WIDTH / 2, (int) (360 * Game.SCALE) - 100, 3, Gamestate.EXITSTART);
    }

    private void loadBackground() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.MENU_START);
    }

    @Override
    public void update() {
        if (isLoading) {
            loadingProgress += loadingSpeed;
            if (loadingProgress >= 100) {
                isLoading = false;
                loadingProgress = 100;
                loadButtons(); // Load buttons only after loading is complete
            }
        } else {
            for (MenuStartBT msb : buttons) {
                msb.update();
            }
        }
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(backgroundImg, 0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT, null);

        if (isLoading) {
            drawLoadingBar(g);
        } else {
            for (MenuStartBT msb : buttons) {
                msb.draw(g);
            }
        }
    }

    private void drawLoadingBar(Graphics g) {
    int barWidth = 600; // Increased the width of the loading bar
    int barHeight = 30;
    int barX = (Game.GAME_WIDTH - barWidth) / 2;
    int barY = (Game.GAME_HEIGHT - barHeight) / 2;

    // Draw the inside of the loading bar (brown portion)
    g.setColor(new Color(150, 75, 0));
    g.fillRect(barX + 1, barY + 1, (int) ((barWidth - 2) * (loadingProgress / 100.0)), barHeight - 2);

    // Draw the border of the loading bar (black portion)
    g.setColor(Color.BLACK);
    g.drawRect(barX, barY, barWidth, barHeight);

    // Draw the loading text
    g.setColor(Color.WHITE);
    g.setFont(new Font("Arial", Font.BOLD, 24));
    g.drawString("Loading... " + (int)loadingProgress + "%", barX + barWidth / 2 - 75, barY + 22);
}


    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mousePressed(MouseEvent e) {
        if (!isLoading) {
            for (MenuStartBT msb : buttons) {
                if (isIn(e, msb)) {
                    msb.setMousePressed(true);
                    break;
                }
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (!isLoading) {
            for (MenuStartBT msb : buttons) {
                if (isIn(e, msb)) {
                    if (msb.isMousePressed()) {
                        msb.applyGamestate();
                    }
                    break;
                }
            }
            resetButtons();
        }
    }

    @Override
   public void mouseMoved(MouseEvent e) {
        for(MenuStartBT msb : buttons)
     msb.setMouseOver(false);
         for(MenuStartBT msb : buttons)
           if(isIn(e,msb)){
               msb.setMouseOver(true);
               break;
           }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (!isLoading && e.getKeyCode() == KeyEvent.VK_ENTER) {
            Gamestate.state = Gamestate.PLAYING;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    private void resetButtons() {
        for (MenuStartBT msb : buttons) {
            msb.resetBools();
        }
    }
}
/*package gamestates;
    
import build.me.up.group.project.Game;
import build.me.up.group.project.LOGIN;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.*;
import ui.MenuStartBT;
import utilz.LoadSave;
import entities.Player;


public class MenuStart extends State implements Statemethods {

    private MenuStartBT[] buttons = new MenuStartBT[4];
    private BufferedImage backgroundImg;
    private int menuX, menuY, menuWidth, menuHeight;
    private Player player;
    public MenuStart(Game game) {
        super(game);
        loadButtons();
        loadBackgorund();
        System.out.println("1");

    }
    private void loadButtons() {
      buttons[0] = new MenuStartBT(Game.GAME_WIDTH/2,(int) (150 * Game.SCALE)+20,0,Gamestate.SIGNUP);
      buttons[1] = new MenuStartBT(Game.GAME_WIDTH/2,(int) (220 * Game.SCALE)-20,1,Gamestate.LOGIN);
      buttons[2] = new MenuStartBT(Game.GAME_WIDTH/2,(int) (290 * Game.SCALE)-60,2,Gamestate.HELPSTART);
      buttons[3] = new MenuStartBT(Game.GAME_WIDTH/2,(int) (360 * Game.SCALE)-100,3,Gamestate.EXITSTART);
    }
    private void loadBackgorund() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.MENU_START);
     //   menuWidth = (int)(backgroundImg.getWidth()*Game.SCALE);
       // menuHeight = (int)(backgroundImg.getHeight()*Game.SCALE);
        //menuX = Game.GAME_WIDTH/2 - menuWidth/2;
        //menuY = (int)(45 * Game.SCALE);
    }
    
    @Override
    public void update() {
     for(MenuStartBT msb : buttons)
         msb.update();
    
    }

    @Override
    public void draw(Graphics g) {
     // g.drawImage(backgroundImg, menuX, menuY, menuWidth, menuHeight,null);
     g.drawImage(backgroundImg, 0, 0,Game.GAME_WIDTH, Game.GAME_HEIGHT,null);
      //  g.setColor(Color.BLACK);
        //g.setFont(new Font("Arial", Font.BOLD, 24));
        //g.drawString("MENU", Game.GAME_WIDTH/2 - 50, 200);
        //g.drawString("PRESS ENTER TO PLAY!!", Game.GAME_WIDTH/2 - 150, 250);
       for(MenuStartBT msb : buttons)
       msb.draw(g);
    
       
    }

    @Override
    public void mouseClicked(MouseEvent e) {
       
    }

    @Override
    public void mousePressed(MouseEvent e) {
       for(MenuStartBT msb : buttons){
           if(isIn(e,msb)){
               msb.setMousePressed(true);
               break;
           }
       }
           
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        for(MenuStartBT msb : buttons){
           if(isIn(e,msb)){
               if(msb.isMousePressed())
                   msb.applyGamestate();
               break;
           }
       }
        resetButtons();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        for(MenuStartBT msb : buttons)
     msb.setMouseOver(false);
         for(MenuStartBT msb : buttons)
           if(isIn(e,msb)){
               msb.setMouseOver(true);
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
         for(MenuStartBT msb : buttons){
             msb.resetBools();
    }
         
         }
  


}*/


