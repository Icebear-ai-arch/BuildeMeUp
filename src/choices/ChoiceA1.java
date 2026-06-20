
package choices;

   
import build.me.up.group.project.Game;
import gamestates.Gamestate;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import static utilz.Constants.UI.Buttons.*;
import utilz.LoadSave;
import gamestates.Playing;
import java.awt.Color;
import java.awt.Font;
import java.awt.geom.Rectangle2D;
import ui.Countdown;
import ui.LevelCompletedOverlay;

public class ChoiceA1 {
    private int xPosLeft, xPosRight,xPos, yPos, rowIndex, index;
    private Gamestate state;
    public static final int B_W = (int)(100 * Game.SCALE);
    public static final int B_H = (int)(150 * Game.SCALE);
    private int xOffsetCenter = B_W/2;
    private BufferedImage[] imgs;
    private boolean mouseOver, mousePressed;
    private Rectangle boundsLeft, boundsRight;
    private Rectangle bounds;
    private Countdown countdown;
    private LevelCompletedOverlay levelCompletedOverlay;
    private boolean levelComplete = false;
    private Playing playing;
    //LEVEL 1              1         0
    String[]choices1 = {"STATE","OBJECT"};//0
    String[]choices1_2 = {"EXTENDS","EXTEND"};//1
    String[]choices1_3 = {"FUNCTION","METHOD"};//0
    
    //LEVEL 2
    String[]choices2 = {"JPANEL","JLABEL"}; // 0
    String[]choices2_2 = {"JFRAME","JPANEL"}; //1
    String[]choices2_3 = {"setText()","JLABEL"};//1
    
    //LEVEL 3
    String[]choices3 = {"   JBUTTON","JCLICK"};//1
    String[]choices3_2 = {"   REPLACE","REUSE"};//0
    String[]choices3_3 = {"  GUI"," CLI"};//1
    
    //LEVEL 4
    String[]choices4 = {"   14  ","  13  "};//0
    String[]choices4_2 = {"   40  ","  35  "};//1
    String[]choices4_3 = {"  0.625 ","   0   "};//0
    
    //LEVEL 5
    String[]choices5 = {"   2  ","  0  "};//1
    String[]choices5_2 = {"   1  ","  0  "};//0
    String[]choices5_3 = {"   6  ","  6.5  "};//1
    
    public ChoiceA1(int xPos, int yPos, int rowIndex, Gamestate state){
    this.xPos = xPos;
    this.yPos = yPos;
    this.rowIndex = rowIndex;
    this.state = state;
    loadImgs();
    initBounds();
    }
    private void initBounds() {
      bounds = new Rectangle(xPos- xOffsetCenter, yPos, B_W, B_H);  
    }
    private void loadImgs() {

        imgs = new BufferedImage[2];
        BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.Q1_C);
        for (int i = 0; i < imgs.length; i++)        
        imgs[i] = temp.getSubimage((int) (i * 251.5), (int) (rowIndex * 327.5), (int) 251.5, (int) 327.5);
    }
    public void draw(Graphics g){
      //  g.setColor(Color.RED); // Set the color for the bounds
    //g.drawRect((int) bounds.getX(), (int) bounds.getY(), (int) bounds.getWidth(), (int) bounds.getHeight());
    
g.drawImage(imgs[index], xPos - xOffsetCenter, yPos-10, B_W, B_H, null);
Font originalFont = g.getFont();
Font biggerFont = originalFont.deriveFont(Font.BOLD, 30); // Change 40 to the desired font size
g.setFont(biggerFont);

g.setColor(Color.black); // Set the border color

// Draw the first choice with a black border
//LEVEL 1
if(Playing.level1 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[0]) / 2;
g.drawString(choices1[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices1[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[1]) / 2;
g.drawString(choices1[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices1[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices1[0], x1 - 470, 310);
g.drawString(choices1[1], x2 + 500, 310);
}
//LEVEL 1_2
else if(Playing.nextlevel1 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1_2[0]) / 2;
g.drawString(choices1_2[0], x1 - 472, 310); // Adjust the position for the black border
g.drawString(choices1_2[0], x1 - 472 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1_2[1]) / 2;
g.drawString(choices1_2[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices1_2[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices1_2[0], x1 - 472, 310);
g.drawString(choices1_2[1], x2 + 500, 310);
}

//LEVEL 1_3
else if(Playing.nextlevel1_2 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1_3[0]) / 2;
g.drawString(choices1_3[0], x1 - 472, 310); // Adjust the position for the black border
g.drawString(choices1_3[0], x1 - 472 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1_3[1]) / 2;
g.drawString(choices1_3[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices1_3[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices1_3[0], x1 - 472, 310);
g.drawString(choices1_3[1], x2 + 500, 310);
}


//LEVEL 2
else if(Playing.level2 == true){
    int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[0]) / 2;
g.drawString(choices2[0], x1 - 490, 310); // Adjust the position for the black border
g.drawString(choices2[0], x1 - 490 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[1]) / 2;
g.drawString(choices2[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices2[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices2[0], x1 - 490, 310);
g.drawString(choices2[1], x2 + 500, 310);
}

//LEVEL 2_2
else if(Playing.nextlevel2 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices2_2[0]) / 2;
g.drawString(choices2_2[0], x1 - 472, 310); // Adjust the position for the black border
g.drawString(choices2_2[0], x1 - 472 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices2_2[1]) / 2;
g.drawString(choices2_2[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices2_2[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices2_2[0], x1 - 472, 310);
g.drawString(choices2_2[1], x2 + 500, 310);
}

//LEVEL 2_3
else if(Playing.nextlevel2_2 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices2_3[0]) / 2;
g.drawString(choices2_3[0], x1 - 472, 310); // Adjust the position for the black border
g.drawString(choices2_3[0], x1 - 472 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices2_3[1]) / 2;
g.drawString(choices2_3[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices2_3[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices2_3[0], x1 - 472, 310);
g.drawString(choices2_3[1], x2 + 500, 310);
}


//Level 3
else if(Playing.level3 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices3_2[0]) / 2;
g.drawString(choices3[0], x1 - 490, 310); // Adjust the position for the black border
g.drawString(choices3[0], x1 - 490 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices3_2[1]) / 2;
g.drawString(choices3[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices3[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices3[0], x1 - 490, 310);
g.drawString(choices3[1], x2 + 500, 310);

}else if(Playing.nextlevel3 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices3_2[0]) / 2;
g.drawString(choices3_2[0], x1 - 490, 310); // Adjust the position for the black border
g.drawString(choices3_2[0], x1 - 490 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices3_2[1]) / 2;
g.drawString(choices3_2[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices3_2[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices3_2[0], x1 - 490, 310);
g.drawString(choices3_2[1], x2 + 500, 310);

}else if(Playing.nextlevel3_2== true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices3_3[0]) / 2;
g.drawString(choices3_3[0], x1 - 490, 310); // Adjust the position for the black border
g.drawString(choices3_3[0], x1 - 490 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices3_3[1]) / 2;
g.drawString(choices3_3[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices3_3[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices3_3[0], x1 - 490, 310);
g.drawString(choices3_3[1], x2 + 500, 310);

//LEVEL 4
}else if(Playing.level4 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[0]) / 2;
g.drawString(choices4[0], x1 - 490, 310); // Adjust the position for the black border
g.drawString(choices4[0], x1 - 490 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[1]) / 2;
g.drawString(choices4[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices4[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices4[0], x1 - 490, 310);
g.drawString(choices4[1], x2 + 500, 310);

}else if(Playing.nextlevel4 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices4_2[0]) / 2;
g.drawString(choices4_2[0], x1 - 490, 310); // Adjust the position for the black border
g.drawString(choices4_2[0], x1 - 490 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices4_2[1]) / 2;
g.drawString(choices4_2[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices4_2[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices4_2[0], x1 - 490, 310);
g.drawString(choices4_2[1], x2 + 500, 310);

}else if(Playing.nextlevel4_2== true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices4_3[0]) / 2;
g.drawString(choices4_3[0], x1 - 490, 310); // Adjust the position for the black border
g.drawString(choices4_3[0], x1 - 490 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices4_3[1]) / 2;
g.drawString(choices4_3[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices4_3[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices4_3[0], x1 - 490, 310);
g.drawString(choices4_3[1], x2 + 500, 310);



// LEVEL 5
}else if(Playing.level5 == true){
    int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[0]) / 2;
g.drawString(choices5[0], x1 - 490, 310); // Adjust the position for the black border
g.drawString(choices5[0], x1 - 490 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[1]) / 2;
g.drawString(choices5[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices5[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices5[0], x1 - 490, 310);
g.drawString(choices5[1], x2 + 500, 310);

//NEXT LEVEL 5
}else if(Playing.nextlevel5 == true){
    int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices5_2[0]) / 2;
g.drawString(choices5_2[0], x1 - 490, 310); // Adjust the position for the black border
g.drawString(choices5_2[0], x1 - 490 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices5_2[1]) / 2;
g.drawString(choices5_2[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices5_2[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices5_2[0], x1 - 490, 310);
g.drawString(choices5_2[1], x2 + 500, 310);

//NEXT LEVEL 5_2
}else if(Playing.nextlevel5_2 == true){
    int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices5_3[0]) / 2;
g.drawString(choices5_3[0], x1 - 490, 310); // Adjust the position for the black border
g.drawString(choices5_3[0], x1 - 490 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices5_3[1]) / 2;
g.drawString(choices5_3[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices5_3[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices5_3[0], x1 - 490, 310);
g.drawString(choices5_3[1], x2 + 500, 310);
}
g.setFont(originalFont);
    }
    public void update(Rectangle2D.Float playerBounds){
    if (playerBounds.intersects(bounds)) {
        index = 1; 
    } else {
        index = 0; 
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

    public void applyGamestate(){
        Gamestate.state = state;
    }
    public void resetBools(){
        mouseOver = false;
       
    }

    public boolean isPlayerInside(Rectangle2D.Float playerBounds) {
    return bounds.intersects(playerBounds);
}
    
}


