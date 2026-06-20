
package ui;


import build.me.up.group.project.LOGIN;
import build.me.up.group.project.SIGNUP;
import gamestates.Gamestate;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import static utilz.Constants.UI.MSButtons.*;
import utilz.LoadSave;
import gamestates.Login;

public class MenuStartBT {
    private int xPos, yPos, rowIndex, index;
    private Gamestate state;
    private int xOffsetCenter = B_WIDTH/2;
    private BufferedImage[] imgs;
    private boolean mouseOver, mousePressed;
    private Rectangle bounds;
    
    public MenuStartBT(int xPos, int yPos, int rowIndex, Gamestate state){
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
      imgs = new BufferedImage[4];
      BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.MUNUSTART_BT);
      for (int i = 0; i < imgs.length; i++)
         imgs[i] = temp.getSubimage(i * B_WIDTH_DEFAULT, rowIndex * B_HEIGHT_DEFAULT, B_WIDTH_DEFAULT, B_HEIGHT_DEFAULT);
    }
    public void draw(Graphics g){
        g.drawImage(imgs[index],xPos - xOffsetCenter, yPos, B_WIDTH+20,B_HEIGHT+20, null);
    }
    public void update(){
        index = 0;
        if(mouseOver)
            index = 2;
        if(mousePressed)
            index = 3;
    }
    public void applyGamestate(){
    if (state == Gamestate.LOGIN){
        new LOGIN();
    }else if(state == Gamestate.SIGNUP){
        new SIGNUP();
    }else {
        Gamestate.state = state;
    }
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
    /*public void applyGamestate(){
        Gamestate.state = state;
    }*/
    public void resetBools(){
        mouseOver = false;
        mousePressed = false;
    }
    
}
