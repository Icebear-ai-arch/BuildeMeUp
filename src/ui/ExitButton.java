
package ui;

import gamestates.Gamestate;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import static utilz.Constants.UI.ExitButton.*;
import utilz.LoadSave;


public class ExitButton {
    private int xPos, yPos, rowIndex, index;
    private Gamestate state;
    private int xOffsetCenter = EXIT_WIDTH/2;
    private BufferedImage[] imgs;
    private boolean mouseOver, mousePressed;
    private Rectangle bounds;
    
    public ExitButton(int xPos, int yPos, int rowIndex, Gamestate state){
    this.xPos = xPos;
    this.yPos = yPos;
    this.rowIndex = rowIndex;
    this.state = state;
    loadImgs();
    initBounds();
    }
    private void initBounds() {
     bounds = new Rectangle(xPos- xOffsetCenter, yPos, EXIT_WIDTH, EXIT_HEIGHT);  
    }
   
  private void loadImgs() {
      BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.EXIT_BUTTONS);
      imgs = new BufferedImage[3];
      for(int i =0; i < imgs.length; i++)
          imgs[i] = temp.getSubimage(i*EXIT_DEFAULT_WIDTH, rowIndex * EXIT_DEFAULT_HEIGHT, EXIT_DEFAULT_WIDTH,EXIT_DEFAULT_HEIGHT);
    }
    public void draw(Graphics g){
        g.drawImage(imgs[index],xPos - xOffsetCenter, yPos, EXIT_WIDTH,EXIT_HEIGHT, null);
    }
    public void update(){
        index = 0;
        if(mouseOver)
            index = 1;
        if(mousePressed)
            index = 2;
    }
    public boolean isMouseOver(){
        return mouseOver;
    }
    public void setMouseOver(boolean mouseOver){
        this.mouseOver = mouseOver;
    }
    public boolean isMousePressed(){
        return mousePressed;
    }
    public void setMousePressed(boolean mousePressed){
        this.mousePressed = mousePressed;
    }
    public Rectangle getBounds(){
        return bounds;
    }  
    public void applyGamestate(){
        Gamestate.state = state;
    }
    public void resetBools(){
        mouseOver = false;
        mousePressed = false;
    }
    
}


  