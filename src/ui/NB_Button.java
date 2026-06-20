
package ui;

import gamestates.Gamestate;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import static utilz.Constants.UI.NBButtons.*;
import utilz.LoadSave;


public class NB_Button {
    private int xPos, yPos, rowIndex, index;
    private Gamestate state;
    private int xOffsetCenter = NB_WIDTH/2;
    private BufferedImage[] imgs;
    private boolean mouseOver, mousePressed;
    private Rectangle bounds;
    
    public NB_Button(int xPos, int yPos, int rowIndex, Gamestate state){
    this.xPos = xPos;
    this.yPos = yPos;
    this.rowIndex = rowIndex;
    this.state = state;
    loadImgs();
    initBounds();
    }
    private void initBounds() {
     bounds = new Rectangle(xPos- xOffsetCenter, yPos, NB_WIDTH, NB_HEIGHT);  
    }
    private void loadImgs() {
      imgs = new BufferedImage[3];
      BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.NB_BUTTON);
      for (int i = 0; i < imgs.length; i++)
         imgs[i] = temp.getSubimage(i * NB_WIDTH_DEFAULT, rowIndex * NB_HEIGHT_DEFAULT, NB_WIDTH_DEFAULT , NB_HEIGHT_DEFAULT);
    }
    public void draw(Graphics g){
        g.drawImage(imgs[index],xPos - xOffsetCenter, yPos, NB_WIDTH-20 ,NB_HEIGHT-20, null);
        //  g.drawImage(imgs[index],xPos - xOffsetCenter, yPos, B_WIDTH +100,B_HEIGHT + 100, null);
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
