
package ui;

import gamestates.Gamestate;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import static utilz.Constants.UI.LButton.*;
import utilz.LoadSave;


public class Lbutton {
    private int xPos, yPos, rowIndex, index;
    private Gamestate state;
    private int xOffsetCenter = L_WIDTH/2;
    private BufferedImage[] imgs;
    private boolean mouseOver, mousePressed;
    private Rectangle bounds;
    
    public Lbutton(int xPos, int yPos, int rowIndex, Gamestate state){
    this.xPos = xPos;
    this.yPos = yPos;
    this.rowIndex = rowIndex;
    this.state = state;
    loadImgs();
    initBounds();
    }
    private void initBounds() {
     bounds = new Rectangle(xPos- xOffsetCenter, yPos, L_WIDTH, L_HEIGHT);  
    }
   
  private void loadImgs() {
      imgs = new BufferedImage[3];
      BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.L_BUTTONS);
      for (int i = 0; i < imgs.length; i++)
         imgs[i] = temp.getSubimage(i * L_DEFAULT_WIDTH, rowIndex * L_DEFAULT_HEIGHT, L_DEFAULT_WIDTH, L_DEFAULT_HEIGHT);
    }
    public void draw(Graphics g){
        g.drawImage(imgs[index],xPos - xOffsetCenter, yPos, L_WIDTH-100,L_HEIGHT-100, null);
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

