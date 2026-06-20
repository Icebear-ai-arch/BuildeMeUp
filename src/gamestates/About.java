package gamestates;
import build.me.up.group.project.Game;
import build.me.up.group.project.GamePanel;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import static utilz.Constants.UI.UIButton.*;
import ui.MenuButton;
import utilz.LoadSave;
import entities.Player;
import gamestates.Playing;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.ScrollBarUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import ui.BBbutton;
import ui.UIbutton;

public class About extends State implements Statemethods {

    private MenuButton[] buttons = new MenuButton[3];
    private UIbutton back;
    private BufferedImage backgroundImg;
    private Player player;
    

    public About (Game game) {
        super(game);
        loadBackground();
        uiButtons();
    }

    private void uiButtons() {
        back = new UIbutton(100,580,2,Gamestate.HELPSTART);
    }
   
    private void loadBackground() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.ABOUT);
    }


    private boolean isIn(UIbutton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }
   
    
    @Override
    public void update() {
        back.update();
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(backgroundImg, 0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT, null);
        back.draw(g); 
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (isIn(back, e)) 
            back.setMousePressed(true);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (isIn(back, e)) {      
        }
            if (back.isMousePressed()) { 
                Gamestate.state = Gamestate.HELPSTART;      
            back.resetBools();
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        back.setMouseOver(false);
        if (isIn(back, e))
            back.setMouseOver(true);
        else if(!isIn(back, e))
            back.setMouseOver(false);
        
    }

    @Override
    public void keyPressed(KeyEvent e) {
       
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

  
    }

