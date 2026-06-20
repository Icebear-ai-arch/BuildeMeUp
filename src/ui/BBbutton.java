
package ui;

import gamestates.Gamestate;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import static utilz.Constants.UI.BBButton.*;
import utilz.LoadSave;


public class BBbutton {
    private int xPos, yPos, rowIndex, index;
    private Gamestate state;
    private int xOffsetCenter = BB_WIDTH/2;
    private BufferedImage[] imgs;
    private boolean mouseOver, mousePressed;
    private Rectangle bounds;
    
    public BBbutton(int xPos, int yPos, int rowIndex, Gamestate state){
    this.xPos = xPos;
    this.yPos = yPos;
    this.rowIndex = rowIndex;
    this.state = state;
    loadImgs();
    initBounds();
    }
    private void initBounds() {
     bounds = new Rectangle(xPos- xOffsetCenter, yPos, BB_WIDTH, BB_HEIGHT);  
    }
   
  private void loadImgs() {
      imgs = new BufferedImage[3];
      BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.BB_BUTTONS);
      for (int i = 0; i < imgs.length; i++)
         imgs[i] = temp.getSubimage(i * BB_DEFAULT_WIDTH, rowIndex * BB_DEFAULT_HEIGHT, BB_DEFAULT_WIDTH, BB_DEFAULT_HEIGHT);
    }
    public void draw(Graphics g){
        g.drawImage(imgs[index],xPos - xOffsetCenter, yPos, BB_WIDTH-100,BB_HEIGHT-100, null);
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

