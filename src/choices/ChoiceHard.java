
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

public class ChoiceHard {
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
    //Level 1 IPT            2       0      1
    String[]choices1 = {"PHYTON","JAVA","HTML"};//0
    String[]choices2 = {"METADATA","DATA","META"};//2
    String[]choices3 = {"DATE","AGE","PASSWORD"};//1
    String[]choices4 = {"  16  ","  8  ","  4  "};//0
    //Level 2 IPT
    String[]choices5 = {"API","IP","PORT NUMBER"};//1
    String[]choices6 = {"  ;  ","  .  ","  #  "};//2
    String[]choices7 = {"LINEAR","STAR","VERTICAL"};//0
    String[]choices8 = {"IP ADDRESS","FIREWALL","   API "};//2
    //Level 3 IPT
    String[]choices9 = {"  #  ","  *  ","  . "};//2
    String[]choices10 = {"WSDL"," UDDI","SOAP"};//1
    String[]choices11 = {"APO","WSDL","UDDI"};//0
    String[]choices12= {"RMI","DCOM","CORBA"};//2
    //Level 4 IPT
    String[]choices13 = {"  #  ","  //  ","  -- "};//0
    String[]choices14 = {" {} ","  <> ","  ()  "};//0
    String[]choices15 = {"JAVASC","PHP","PYTHON"};//2
    String[]choices16= {"SMTP","HTTP","SIP"};//1
    //Level 5 DSA
    String[]choices17 = {"FIFO","LIFO","FSCS"};//2
    String[]choices18 = {"FIFO","FSCS","LIFO"};//1
    String[]choices19 = {"COLON","TILDE","BRACES"};//0
    String[]choices20= {"DATA MEMBER","PRIVATE","PUBLIC"};//2
    //Level 6 DSA
    String[]choices21 = {"ALGORITHMS","PROCESS","CODE"};//2
    String[]choices22 = {"STATIC","PUBLIC","PRIVATE"};//1
    String[]choices23 = {"PRIVATE","STATIC","PUBLIC"};//1
    String[]choices24= {"LIST","INT","CHAR"};//2
    //Level 7 DSA
    String[]choices25 = {"STACKS","TREES","LIST"};//0
    String[]choices26 = {"TREES","LIST","STACKS"};//0
    String[]choices27 = {"DECREMENT","STAY","INCREMENT"};//2
    String[]choices28= {"DECREMENT","STAY","INCREMENT"};//1
    
    public ChoiceHard(int xPos, int yPos, int rowIndex, Gamestate state){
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
        BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.HARD_C);
        for (int i = 0; i < imgs.length; i++)        
        imgs[i] = temp.getSubimage((int) (i * 166), (int) (rowIndex * 216), 166, 216);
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
if(Playing.hlevel1 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[0]) / 2;
g.drawString(choices1[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices1[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[1]) / 2;
g.drawString(choices1[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices1[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[2]) / 2;
g.drawString(choices1[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices1[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices1[0], x1 - 470, 310);
g.drawString(choices1[1], x2 + 500, 310);
g.drawString(choices1[2], x3 -70, 310);
}
else if(Playing.h2level1 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices2[0]) / 2;
g.drawString(choices2[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices2[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices2[1]) / 2;
g.drawString(choices2[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices2[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices2[2]) / 2;
g.drawString(choices2[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices2[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices2[0], x1 - 470, 310);
g.drawString(choices2[1], x2 + 500, 310);
g.drawString(choices2[2], x3 -70, 310);
}
else if(Playing.h3level1 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices3[0]) / 2;
g.drawString(choices3[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices3[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices3[1]) / 2;
g.drawString(choices3[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices3[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices3[2]) / 2;
g.drawString(choices3[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices3[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices3[0], x1 - 470, 310);
g.drawString(choices3[1], x2 + 500, 310);
g.drawString(choices3[2], x3 -70, 310);
}
else if(Playing.h4level1 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices4[0]) / 2;
g.drawString(choices4[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices4[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices4[1]) / 2;
g.drawString(choices4[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices4[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices4[2]) / 2;
g.drawString(choices4[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices4[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices4[0], x1 - 470, 310);
g.drawString(choices4[1], x2 + 500, 310);
g.drawString(choices4[2], x3 -70, 310);
}

g.setFont(originalFont);

//LEVEL 2
if(Playing.hlevel2 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices5[0]) / 2;
g.drawString(choices5[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices5[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices5[1]) / 2;
g.drawString(choices5[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices5[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices5[2]) / 2;
g.drawString(choices5[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices5[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices5[0], x1 - 470, 310);
g.drawString(choices5[1], x2 + 500, 310);
g.drawString(choices5[2], x3 -70, 310);
}
else if(Playing.h2level2 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices6[0]) / 2;
g.drawString(choices6[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices6[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices6[1]) / 2;
g.drawString(choices6[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices6[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices6[2]) / 2;
g.drawString(choices6[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices6[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices6[0], x1 - 470, 310);
g.drawString(choices6[1], x2 + 500, 310);
g.drawString(choices6[2], x3 -70, 310);
}
else if(Playing.h3level2 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices7[0]) / 2;
g.drawString(choices7[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices7[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices7[1]) / 2;
g.drawString(choices7[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices7[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices7[2]) / 2;
g.drawString(choices7[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices7[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices7[0], x1 - 470, 310);
g.drawString(choices7[1], x2 + 500, 310);
g.drawString(choices7[2], x3 -70, 310);
}
else if(Playing.h4level2 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices8[0]) / 2;
g.drawString(choices8[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices8[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices8[1]) / 2;
g.drawString(choices8[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices8[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices8[2]) / 2;
g.drawString(choices8[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices8[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices8[0], x1 - 470, 310);
g.drawString(choices8[1], x2 + 500, 310);
g.drawString(choices8[2], x3 -70, 310);
}

g.setFont(originalFont);

//LEVEL 3

if(Playing.hlevel3 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices9[0]) / 2;
g.drawString(choices9[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices9[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices9[1]) / 2;
g.drawString(choices9[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices9[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices9[2]) / 2;
g.drawString(choices9[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices9[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices9[0], x1 - 470, 310);
g.drawString(choices9[1], x2 + 500, 310);
g.drawString(choices9[2], x3 -70, 310);
}
else if(Playing.h2level3 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices10[0]) / 2;
g.drawString(choices10[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices10[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices10[1]) / 2;
g.drawString(choices10[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices10[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices10[2]) / 2;
g.drawString(choices10[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices10[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices10[0], x1 - 470, 310);
g.drawString(choices10[1], x2 + 500, 310);
g.drawString(choices10[2], x3 -70, 310);
}
else if(Playing.h3level3 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices11[0]) / 2;
g.drawString(choices11[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices11[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices11[1]) / 2;
g.drawString(choices11[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices11[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices11[2]) / 2;
g.drawString(choices11[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices11[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices11[0], x1 - 470, 310);
g.drawString(choices11[1], x2 + 500, 310);
g.drawString(choices11[2], x3 -70, 310);
}
else if(Playing.h4level3 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices12[0]) / 2;
g.drawString(choices12[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices12[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices12[1]) / 2;
g.drawString(choices12[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices12[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices12[2]) / 2;
g.drawString(choices12[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices12[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices12[0], x1 - 470, 310);
g.drawString(choices12[1], x2 + 500, 310);
g.drawString(choices12[2], x3 -70, 310);
}

g.setFont(originalFont);

//LEVEL 4

if(Playing.hlevel4== true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices13[0]) / 2;
g.drawString(choices13[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices13[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices13[1]) / 2;
g.drawString(choices13[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices13[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices13[2]) / 2;
g.drawString(choices13[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices13[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices13[0], x1 - 470, 310);
g.drawString(choices13[1], x2 + 500, 310);
g.drawString(choices13[2], x3 -70, 310);
}
else if(Playing.h2level4 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices14[0]) / 2;
g.drawString(choices14[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices14[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices10[1]) / 2;
g.drawString(choices14[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices14[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices14[2]) / 2;
g.drawString(choices14[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices14[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices14[0], x1 - 470, 310);
g.drawString(choices14[1], x2 + 500, 310);
g.drawString(choices14[2], x3 -70, 310);
}
else if(Playing.h3level4 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices15[0]) / 2;
g.drawString(choices15[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices15[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices15[1]) / 2;
g.drawString(choices15[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices15[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices15[2]) / 2;
g.drawString(choices15[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices15[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices15[0], x1 - 470, 310);
g.drawString(choices15[1], x2 + 500, 310);
g.drawString(choices15[2], x3 -70, 310);
}
else if(Playing.h4level4 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices16[0]) / 2;
g.drawString(choices16[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices16[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices16[1]) / 2;
g.drawString(choices16[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices16[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices16[2]) / 2;
g.drawString(choices16[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices16[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices16[0], x1 - 470, 310);
g.drawString(choices16[1], x2 + 500, 310);
g.drawString(choices16[2], x3 -70, 310);
}

g.setFont(originalFont);

//LEVEL 5

if(Playing.hlevel5 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices17[0]) / 2;
g.drawString(choices17[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices17[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices17[1]) / 2;
g.drawString(choices17[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices17[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices17[2]) / 2;
g.drawString(choices17[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices17[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices17[0], x1 - 470, 310);
g.drawString(choices17[1], x2 + 500, 310);
g.drawString(choices17[2], x3 -70, 310);
}
else if(Playing.h2level5 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices18[0]) / 2;
g.drawString(choices18[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices18[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices18[1]) / 2;
g.drawString(choices18[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices18[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices18[2]) / 2;
g.drawString(choices18[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices18[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices18[0], x1 - 470, 310);
g.drawString(choices18[1], x2 + 500, 310);
g.drawString(choices18[2], x3 -70, 310);
}
else if(Playing.h3level5 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices19[0]) / 2;
g.drawString(choices19[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices19[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices19[1]) / 2;
g.drawString(choices19[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices19[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices19[2]) / 2;
g.drawString(choices19[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices19[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices19[0], x1 - 470, 310);
g.drawString(choices19[1], x2 + 500, 310);
g.drawString(choices19[2], x3 -70, 310);
}
else if(Playing.h4level5 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices20[0]) / 2;
g.drawString(choices20[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices20[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices20[1]) / 2;
g.drawString(choices20[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices20[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices20[2]) / 2;
g.drawString(choices20[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices20[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices20[0], x1 - 470, 310);
g.drawString(choices20[1], x2 + 500, 310);
g.drawString(choices20[2], x3 -70, 310);
}

g.setFont(originalFont);

//LEVEL 6

if(Playing.hlevel6 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices21[0]) / 2;
g.drawString(choices21[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices21[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices21[1]) / 2;
g.drawString(choices21[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices21[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices21[2]) / 2;
g.drawString(choices21[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices21[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices21[0], x1 - 470, 310);
g.drawString(choices21[1], x2 + 500, 310);
g.drawString(choices21[2], x3 -70, 310);
}
else if(Playing.h2level6 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices22[0]) / 2;
g.drawString(choices22[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices22[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices22[1]) / 2;
g.drawString(choices22[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices22[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices22[2]) / 2;
g.drawString(choices22[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices22[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices22[0], x1 - 470, 310);
g.drawString(choices22[1], x2 + 500, 310);
g.drawString(choices22[2], x3 -70, 310);
}
else if(Playing.h3level6 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices23[0]) / 2;
g.drawString(choices23[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices23[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices23[1]) / 2;
g.drawString(choices23[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices23[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices23[2]) / 2;
g.drawString(choices23[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices23[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices23[0], x1 - 470, 310);
g.drawString(choices23[1], x2 + 500, 310);
g.drawString(choices23[2], x3 -70, 310);
}
else if(Playing.h4level6 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices24[0]) / 2;
g.drawString(choices24[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices24[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices24[1]) / 2;
g.drawString(choices24[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices24[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices24[2]) / 2;
g.drawString(choices24[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices24[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices24[0], x1 - 470, 310);
g.drawString(choices24[1], x2 + 500, 310);
g.drawString(choices24[2], x3 -70, 310);
}

g.setFont(originalFont);

//LEVEL 7

if(Playing.hlevel7 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices25[0]) / 2;
g.drawString(choices25[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices25[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices25[1]) / 2;
g.drawString(choices25[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices25[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices25[2]) / 2;
g.drawString(choices25[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices25[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices25[0], x1 - 470, 310);
g.drawString(choices25[1], x2 + 500, 310);
g.drawString(choices25[2], x3 -70, 310);
}
else if(Playing.h2level7 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices26[0]) / 2;
g.drawString(choices26[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices26[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices26[1]) / 2;
g.drawString(choices26[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices26[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices26[2]) / 2;
g.drawString(choices26[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices26[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices26[0], x1 - 470, 310);
g.drawString(choices26[1], x2 + 500, 310);
g.drawString(choices26[2], x3 -70, 310);
}
else if(Playing.h3level7 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices27[0]) / 2;
g.drawString(choices27[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices27[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices27[1]) / 2;
g.drawString(choices27[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices27[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices27[2]) / 2;
g.drawString(choices27[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices27[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices27[0], x1 - 470, 310);
g.drawString(choices27[1], x2 + 500, 310);
g.drawString(choices27[2], x3 -70, 310);
}
else if(Playing.h4level7 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices28[0]) / 2;
g.drawString(choices28[0], x1 - 470, 310); // Adjust the position fr the black border
g.drawString(choices28[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices28[1]) / 2;
g.drawString(choices28[1], x2 + 500, 310); // Adjust the position for the black border
g.drawString(choices28[1], x2 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices28[2]) / 2;
g.drawString(choices28[2], x3-70 , 310); // Adjust the position for the black border
g.drawString(choices28[2], x3 -70 + 2, 310 + 2);
g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices28[0], x1 - 470, 310);
g.drawString(choices28[1], x2 + 500, 310);
g.drawString(choices28[2], x3 -70, 310);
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



