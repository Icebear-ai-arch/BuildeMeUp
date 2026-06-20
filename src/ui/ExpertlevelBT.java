
package ui;

import gamestates.Gamestate;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import static utilz.Constants.UI.XPButtons.*;
import utilz.LoadSave;


public class ExpertlevelBT {
    private int xPos, yPos, rowIndex, index;
    private Gamestate state;
    private int xOffsetCenter = B_WIDTH/2;
    private BufferedImage[] imgs;
    private boolean mouseOver, mousePressed;
    private Rectangle bounds;
    
    public ExpertlevelBT(int xPos, int yPos, int rowIndex, Gamestate state){
    this.xPos = xPos;
    this.yPos = yPos;
    this.rowIndex = rowIndex;
    this.state = state;
    loadImgs();
    initBounds();
    }
    private void initBounds() {
     bounds = new Rectangle(xPos- xOffsetCenter, yPos, B_WIDTH, B_HEIGHT);  
    }
    private void loadImgs() {
      imgs = new BufferedImage[10];
      BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.EXPERT_BT);
      for (int i = 0; i < imgs.length; i++)
         imgs[i] = temp.getSubimage((int)(i * B_WIDTH_DEFAULT), rowIndex * B_HEIGHT_DEFAULT, (int)B_WIDTH_DEFAULT, B_HEIGHT_DEFAULT);
    }
    public void draw(Graphics g){
        g.drawImage(imgs[index],xPos - xOffsetCenter, yPos, B_WIDTH ,B_HEIGHT, null);
        //  g.drawImage(imgs[index],xPos - xOffsetCenter, yPos, B_WIDTH +100,B_HEIGHT + 100, null);
    }
    public void update(){
        
         index = 0;
        if(index == 0){
            if(mouseOver)
            index = 1;
           else if(mousePressed)
            index = 2;
        }
       
       /* index = 3;
        if(index == 3 && rowIndex == 0){
            if(mouseOver)
            index = 1;
           else if(mousePressed)
            index = 2;
        }
        else{
            index = 3;
        }*/
        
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
