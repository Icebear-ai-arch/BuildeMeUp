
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

public class ExpertChoices {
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
    //EXPERT CHOICES
    //LEVEL 1            3         2        1      0
    String[]choices1 = {"CEIL()","SUM()","MIN()","MAX()"};//0
    String[]choices2 = {"LITERALS","MAX","CEIL","FLOOR"}; //3
    String[]choices3 = {"CEIL","MAX","FLOOR","MIN"};//1
    String[]choices4 = {"LENGTH()","CONCAT()","TRIM()","SIZE()"};//3
    String[]choices5 = {"COMPUTER","EXECUTE","CONVERTER","COMPILER"};//0
    
    //LEVEL 2
    String[]c2hoices1 = {"APPLET","KIOSK","WEBSITE","APP"};//3
    String[]c2hoices2 = {"COMPUTER","COMPILER","WEBSITE","JVM"}; //0
    String[]c2hoices3 = {"STOP","BREAK","DISPOSE","RESUME"};//2
    String[]c2hoices4 = {"SUPERCLASS","MAINCLASS","CLASS","SUBCLASS"};//0
    String[]c2hoices5 = {"SUPERCLASS","MAINCLASS","CLASS","SUBCLASS"};//3
    
    //LEVEL 3
    String[]c3hoices1 = {" NONE ","ONLY ONE"," TWO ","MULTIPLE"};//2
    String[]c3hoices2 = {"VARIABLES","STATE","METHODS","DATA"}; //1
    String[]c3hoices3 = {"SQL","C++","PHYTON","DERBY"};//3
    String[]c3hoices4 = {"FETCH","OBTAIN","RETRIEVE","SELECT"};//0
    String[]c3hoices5 = {"DROP","REMOVE","ERASE","DELETE"};//0
    
    //LEVEL 4
    String[]c4hoices1 = {"CLUSTER","BATCH","GROUP","SET"};//0
    String[]c4hoices2 = {"COLLECT","CREATE","CONCLUDE","COMPUTE"}; //2
    String[]c4hoices3 = {"REVOKE","RETRIEVE","READ","REMOVE"};//1
    String[]c4hoices4 = {"U(UPTAKE)","U(UNDO)","U(UPDATE)","U(UPLOAD)"};//1
    String[]c4hoices5 = {"DEDUCT","DROP","DISABLE","DELETE"};//0
    
    //LEVEL 5
    String[]c5hoices1 = {"false"," 10 ","true"," 5 "};//1
    String[]c5hoices2 = {"true","Hello","World","false"}; //3
    String[]c5hoices3 = {"roar","Roar","Lion","Error"};//2
    String[]c5hoices4 = {" 10 "," 0 ","Error","10.00"};//0
    String[]c5hoices5 = {" Hi ","Error","Hi Hello","Hello"};//3
    
    //LEVEL 6
    String[]c6hoices1 = {"Hello","Neither","world","Hello/world"};//0
    String[]c6hoices2 = {"apple","false","true","banana"}; //2
    String[]c6hoices3 = {"boolean","int","String","double"};//2
    String[]c6hoices4 = {"a / b","a - b","a + b","a * b"};//1
    String[]c6hoices5 = {"str2","concat()","result","\"World\""};//3
    
    //LEVEL 7
    String[]c7hoices1 = {"Burger","Pizza","dish1","dish2"};//0
    String[]c7hoices2 = {"Hi World","HiWorld","Hi","World"}; //3
    String[]c7hoices3 = {"5 + 5","5 * 5","10","25"};//1
    String[]c7hoices4 = {"20","age: 20","\"age 20\"","20: age"};//2
    String[]c7hoices5 = {"true"," 15 "," 7 ","false"};//3
    
    //LEVEL 8
    String[]c8hoices1 = {"Hello","true","false","He and lo"};//2
    String[]c8hoices2 = {"true"," 8 "," 3 ","false"}; //3
    String[]c8hoices3 = {"Cat","true","false","Dog"};//1
    String[]c8hoices4 = {"false"," 10 "," 5 ","true"};//0
    String[]c8hoices5 = {"true","20","15","false"};//0
    
    //LEVEL 9
    String[]c9hoices1 = {"hello","false","true","he"};//1
    String[]c9hoices2 = {"12","false","true","8"}; //1
    String[]c9hoices3 = {"apple","false","true","banana"};//1
    String[]c9hoices4 = {"false"," 10 "," 20 ","true"};//3
    String[]c9hoices5 = {"Error"," 5 "," 3 "," 8 "};//0
    
    //LEVEL 10
    String[]c10hoices1 = {"HELLO","hello","Hello","hElLo"};//3
    String[]c10hoices2 = {"true","Hello","World","false"}; //0
    String[]c10hoices3 = {" 5 "," 2.4 "," 2 "," 12 "};//2
    String[]c10hoices4 = {"he","ello","ll","lo"};//1
    String[]c10hoices5 = {"false"," 25 "," 10 ","true"};//3
    
    
    public ExpertChoices(int xPos, int yPos, int rowIndex, Gamestate state){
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
        BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.EXPERT_C);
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
if(Playing.elevel1 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[0]) / 2;
g.drawString(choices1[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices1[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[1]) / 2;
g.drawString(choices1[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(choices1[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[2]) / 2;
g.drawString(choices1[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(choices1[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices1[3]) / 2;
g.drawString(choices1[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(choices1[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices1[0], x1 - 470, 310);
g.drawString(choices1[1], x2 - 270, 310);
g.drawString(choices1[2], x3 + 300, 310);
g.drawString(choices1[3], x4 + 500, 310);
}

//LEVEL 1_2
else if(Playing.e2level1 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices2[0]) / 2;
g.drawString(choices2[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices2[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices2[1]) / 2;
g.drawString(choices2[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(choices2[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices2[2]) / 2;
g.drawString(choices2[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(choices2[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices2[3]) / 2;
g.drawString(choices2[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(choices2[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices2[0], x1 - 470, 310);
g.drawString(choices2[1], x2 - 270, 310);
g.drawString(choices2[2], x3 + 300, 310);
g.drawString(choices2[3], x4 + 500, 310);
}

//LEVEL 1_3
else if(Playing.e3level1 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices3[0]) / 2;
g.drawString(choices3[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices3[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices3[1]) / 2;
g.drawString(choices3[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(choices3[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices3[2]) / 2;
g.drawString(choices3[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(choices3[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices3[3]) / 2;
g.drawString(choices3[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(choices3[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices3[0], x1 - 470, 310);
g.drawString(choices3[1], x2 - 270, 310);
g.drawString(choices3[2], x3 + 300, 310);
g.drawString(choices3[3], x4 + 500, 310);
}

//LEVEL 1_4
else if(Playing.e4level1 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices4[0]) / 2;
g.drawString(choices4[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices4[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices4[1]) / 2;
g.drawString(choices4[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(choices4[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices4[2]) / 2;
g.drawString(choices4[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(choices4[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices4[3]) / 2;
g.drawString(choices4[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(choices4[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices4[0], x1 - 470, 310);
g.drawString(choices4[1], x2 - 270, 310);
g.drawString(choices4[2], x3 + 300, 310);
g.drawString(choices4[3], x4 + 500, 310);
}

//LEVEL 1_5
else if(Playing.e5level1 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices5[0]) / 2;
g.drawString(choices5[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(choices5[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices5[1]) / 2;
g.drawString(choices5[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(choices5[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices5[2]) / 2;
g.drawString(choices5[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(choices5[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(choices5[3]) / 2;
g.drawString(choices5[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(choices5[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(choices5[0], x1 - 470, 310);
g.drawString(choices5[1], x2 - 270, 310);
g.drawString(choices5[2], x3 + 300, 310);
g.drawString(choices5[3], x4 + 500, 310);
}

//LEVEL 2
if(Playing.elevel2 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices1[0]) / 2;
g.drawString(c2hoices1[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c2hoices1[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices1[1]) / 2;
g.drawString(c2hoices1[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c2hoices1[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices1[2]) / 2;
g.drawString(c2hoices1[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c2hoices1[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices1[3]) / 2;
g.drawString(c2hoices1[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c2hoices1[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c2hoices1[0], x1 - 470, 310);
g.drawString(c2hoices1[1], x2 - 270, 310);
g.drawString(c2hoices1[2], x3 + 300, 310);
g.drawString(c2hoices1[3], x4 + 500, 310);
}

//LEVEL 2_2
else if(Playing.e2level2 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices2[0]) / 2;
g.drawString(c2hoices2[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c2hoices2[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices2[1]) / 2;
g.drawString(c2hoices2[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c2hoices2[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices2[2]) / 2;
g.drawString(c2hoices2[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c2hoices2[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices2[3]) / 2;
g.drawString(c2hoices2[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c2hoices2[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c2hoices2[0], x1 - 470, 310);
g.drawString(c2hoices2[1], x2 - 270, 310);
g.drawString(c2hoices2[2], x3 + 300, 310);
g.drawString(c2hoices2[3], x4 + 500, 310);
}

//LEVEL 2_3
else if(Playing.e3level2 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices3[0]) / 2;
g.drawString(c2hoices3[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c2hoices3[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices3[1]) / 2;
g.drawString(c2hoices3[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c2hoices3[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices3[2]) / 2;
g.drawString(c2hoices3[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c2hoices3[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices3[3]) / 2;
g.drawString(c2hoices3[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c2hoices3[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c2hoices3[0], x1 - 470, 310);
g.drawString(c2hoices3[1], x2 - 270, 310);
g.drawString(c2hoices3[2], x3 + 300, 310);
g.drawString(c2hoices3[3], x4 + 500, 310);
}

//LEVEL 2_4
else if(Playing.e4level2 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices4[0]) / 2;
g.drawString(c2hoices4[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c2hoices4[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices4[1]) / 2;
g.drawString(c2hoices4[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c2hoices4[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices4[2]) / 2;
g.drawString(c2hoices4[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c2hoices4[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices4[3]) / 2;
g.drawString(c2hoices4[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c2hoices4[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c2hoices4[0], x1 - 470, 310);
g.drawString(c2hoices4[1], x2 - 270, 310);
g.drawString(c2hoices4[2], x3 + 300, 310);
g.drawString(c2hoices4[3], x4 + 500, 310);
}

//LEVEL 2_5
else if(Playing.e5level2 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices5[0]) / 2;
g.drawString(c2hoices5[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c2hoices5[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices5[1]) / 2;
g.drawString(c2hoices5[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c2hoices5[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices5[2]) / 2;
g.drawString(c2hoices5[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c2hoices5[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c2hoices5[3]) / 2;
g.drawString(c2hoices5[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c2hoices5[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c2hoices5[0], x1 - 470, 310);
g.drawString(c2hoices5[1], x2 - 270, 310);
g.drawString(c2hoices5[2], x3 + 300, 310);
g.drawString(c2hoices5[3], x4 + 500, 310);
}


//LEVEL 3
if(Playing.elevel3 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices1[0]) / 2;
g.drawString(c3hoices1[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c3hoices1[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices1[1]) / 2;
g.drawString(c3hoices1[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c3hoices1[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices1[2]) / 2;
g.drawString(c3hoices1[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c3hoices1[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices1[3]) / 2;
g.drawString(c3hoices1[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c3hoices1[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c3hoices1[0], x1 - 470, 310);
g.drawString(c3hoices1[1], x2 - 270, 310);
g.drawString(c3hoices1[2], x3 + 300, 310);
g.drawString(c3hoices1[3], x4 + 500, 310);
}

//LEVEL 3_2
else if(Playing.e2level3 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices2[0]) / 2;
g.drawString(c3hoices2[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c3hoices2[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices2[1]) / 2;
g.drawString(c3hoices2[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c3hoices2[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices2[2]) / 2;
g.drawString(c3hoices2[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c3hoices2[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices2[3]) / 2;
g.drawString(c3hoices2[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c3hoices2[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c3hoices2[0], x1 - 470, 310);
g.drawString(c3hoices2[1], x2 - 270, 310);
g.drawString(c3hoices2[2], x3 + 300, 310);
g.drawString(c3hoices2[3], x4 + 500, 310);
}

//LEVEL 3_3
else if(Playing.e3level3 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices3[0]) / 2;
g.drawString(c3hoices3[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c3hoices3[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices3[1]) / 2;
g.drawString(c3hoices3[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c3hoices3[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices3[2]) / 2;
g.drawString(c3hoices3[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c3hoices3[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices3[3]) / 2;
g.drawString(c3hoices3[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c3hoices3[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c3hoices3[0], x1 - 470, 310);
g.drawString(c3hoices3[1], x2 - 270, 310);
g.drawString(c3hoices3[2], x3 + 300, 310);
g.drawString(c3hoices3[3], x4 + 500, 310);
}

//LEVEL 3_4
else if(Playing.e4level3 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices4[0]) / 2;
g.drawString(c3hoices4[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c3hoices4[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices4[1]) / 2;
g.drawString(c3hoices4[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c3hoices4[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices4[2]) / 2;
g.drawString(c3hoices4[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c3hoices4[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices4[3]) / 2;
g.drawString(c3hoices4[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c3hoices4[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c3hoices4[0], x1 - 470, 310);
g.drawString(c3hoices4[1], x2 - 270, 310);
g.drawString(c3hoices4[2], x3 + 300, 310);
g.drawString(c3hoices4[3], x4 + 500, 310);
}

//LEVEL 3_5
else if(Playing.e5level3 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices5[0]) / 2;
g.drawString(c3hoices5[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c3hoices5[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices5[1]) / 2;
g.drawString(c3hoices5[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c3hoices5[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices5[2]) / 2;
g.drawString(c3hoices5[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c3hoices5[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c3hoices5[3]) / 2;
g.drawString(c3hoices5[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c3hoices5[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c3hoices5[0], x1 - 470, 310);
g.drawString(c3hoices5[1], x2 - 270, 310);
g.drawString(c3hoices5[2], x3 + 300, 310);
g.drawString(c3hoices5[3], x4 + 500, 310);
}


//LEVEL 4
if(Playing.elevel4 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices1[0]) / 2;
g.drawString(c4hoices1[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c4hoices1[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices1[1]) / 2;
g.drawString(c4hoices1[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c4hoices1[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices1[2]) / 2;
g.drawString(c4hoices1[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c4hoices1[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices1[3]) / 2;
g.drawString(c4hoices1[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c4hoices1[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c4hoices1[0], x1 - 470, 310);
g.drawString(c4hoices1[1], x2 - 270, 310);
g.drawString(c4hoices1[2], x3 + 300, 310);
g.drawString(c4hoices1[3], x4 + 500, 310);
}

//LEVEL 4_2
else if(Playing.e2level4 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices2[0]) / 2;
g.drawString(c4hoices2[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c4hoices2[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices2[1]) / 2;
g.drawString(c4hoices2[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c4hoices2[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices2[2]) / 2;
g.drawString(c4hoices2[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c4hoices2[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices2[3]) / 2;
g.drawString(c4hoices2[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c4hoices2[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c4hoices2[0], x1 - 470, 310);
g.drawString(c4hoices2[1], x2 - 270, 310);
g.drawString(c4hoices2[2], x3 + 300, 310);
g.drawString(c4hoices2[3], x4 + 500, 310);
}

//LEVEL 4_3
else if(Playing.e3level4 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices3[0]) / 2;
g.drawString(c4hoices3[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c4hoices3[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices3[1]) / 2;
g.drawString(c4hoices3[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c4hoices3[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices3[2]) / 2;
g.drawString(c4hoices3[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c4hoices3[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices3[3]) / 2;
g.drawString(c4hoices3[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c4hoices3[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c4hoices3[0], x1 - 470, 310);
g.drawString(c4hoices3[1], x2 - 270, 310);
g.drawString(c4hoices3[2], x3 + 300, 310);
g.drawString(c4hoices3[3], x4 + 500, 310);
}

//LEVEL 4_4
else if(Playing.e4level4 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices4[0]) / 2;
g.drawString(c4hoices4[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c4hoices4[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices4[1]) / 2;
g.drawString(c4hoices4[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c4hoices4[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices4[2]) / 2;
g.drawString(c4hoices4[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c4hoices4[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices4[3]) / 2;
g.drawString(c4hoices4[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c4hoices4[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect



g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c4hoices4[0], x1 - 470, 310);
g.drawString(c4hoices4[1], x2 - 270, 310);
g.drawString(c4hoices4[2], x3 + 300, 310);
g.drawString(c4hoices4[3], x4 + 500, 310);
}

//LEVEL 4_5
else if(Playing.e5level4 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices5[0]) / 2;
g.drawString(c4hoices5[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c4hoices5[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices5[1]) / 2;
g.drawString(c4hoices5[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c4hoices5[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices5[2]) / 2;
g.drawString(c4hoices5[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c4hoices5[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c4hoices5[3]) / 2;
g.drawString(c4hoices5[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c4hoices5[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c4hoices5[0], x1 - 470, 310);
g.drawString(c4hoices5[1], x2 - 270, 310);
g.drawString(c4hoices5[2], x3 + 300, 310);
g.drawString(c4hoices5[3], x4 + 500, 310);
}


//LEVEL 5
if(Playing.elevel5 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices1[0]) / 2;
g.drawString(c5hoices1[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c5hoices1[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices1[1]) / 2;
g.drawString(c5hoices1[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c5hoices1[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices1[2]) / 2;
g.drawString(c5hoices1[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c5hoices1[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices1[3]) / 2;
g.drawString(c5hoices1[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c5hoices1[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c5hoices1[0], x1 - 470, 310);
g.drawString(c5hoices1[1], x2 - 270, 310);
g.drawString(c5hoices1[2], x3 + 300, 310);
g.drawString(c5hoices1[3], x4 + 500, 310);
}

//LEVEL 5_2
else if(Playing.e2level5 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices2[0]) / 2;
g.drawString(c5hoices2[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c5hoices2[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices2[1]) / 2;
g.drawString(c5hoices2[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c5hoices2[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices2[2]) / 2;
g.drawString(c5hoices2[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c5hoices2[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices2[3]) / 2;
g.drawString(c5hoices2[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c5hoices2[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c5hoices2[0], x1 - 470, 310);
g.drawString(c5hoices2[1], x2 - 270, 310);
g.drawString(c5hoices2[2], x3 + 300, 310);
g.drawString(c5hoices2[3], x4 + 500, 310);
}

//LEVEL 5_3
else if(Playing.e3level5 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices3[0]) / 2;
g.drawString(c5hoices3[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c5hoices3[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices3[1]) / 2;
g.drawString(c5hoices3[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c5hoices3[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices3[2]) / 2;
g.drawString(c5hoices3[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c5hoices3[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices3[3]) / 2;
g.drawString(c5hoices3[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c5hoices3[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c5hoices3[0], x1 - 470, 310);
g.drawString(c5hoices3[1], x2 - 270, 310);
g.drawString(c5hoices3[2], x3 + 300, 310);
g.drawString(c5hoices3[3], x4 + 500, 310);
}

//LEVEL 5_4
else if(Playing.e4level5 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices4[0]) / 2;
g.drawString(c5hoices4[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c5hoices4[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices4[1]) / 2;
g.drawString(c5hoices4[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c5hoices4[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices4[2]) / 2;
g.drawString(c5hoices4[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c5hoices4[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices4[3]) / 2;
g.drawString(c5hoices4[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c5hoices4[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c5hoices4[0], x1 - 470, 310);
g.drawString(c5hoices4[1], x2 - 270, 310);
g.drawString(c5hoices4[2], x3 + 300, 310);
g.drawString(c5hoices4[3], x4 + 500, 310);
}

//LEVEL 5_5
else if(Playing.e5level5 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices5[0]) / 2;
g.drawString(c5hoices5[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c5hoices5[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices5[1]) / 2;
g.drawString(c5hoices5[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c5hoices5[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices5[2]) / 2;
g.drawString(c5hoices5[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c5hoices5[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c5hoices5[3]) / 2;
g.drawString(c5hoices5[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c5hoices5[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c5hoices5[0], x1 - 470, 310);
g.drawString(c5hoices5[1], x2 - 270, 310);
g.drawString(c5hoices5[2], x3 + 300, 310);
g.drawString(c5hoices5[3], x4 + 500, 310);
}


//LEVEL 6
if(Playing.elevel6 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices1[0]) / 2;
g.drawString(c6hoices1[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c6hoices1[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices1[1]) / 2;
g.drawString(c6hoices1[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c6hoices1[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices1[2]) / 2;
g.drawString(c6hoices1[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c6hoices1[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices1[3]) / 2;
g.drawString(c6hoices1[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c6hoices1[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c6hoices1[0], x1 - 470, 310);
g.drawString(c6hoices1[1], x2 - 270, 310);
g.drawString(c6hoices1[2], x3 + 300, 310);
g.drawString(c6hoices1[3], x4 + 500, 310);
}

//LEVEL 6_2
else if(Playing.e2level6 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices2[0]) / 2;
g.drawString(c6hoices2[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c6hoices2[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices2[1]) / 2;
g.drawString(c6hoices2[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c6hoices2[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices2[2]) / 2;
g.drawString(c6hoices2[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c6hoices2[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices2[3]) / 2;
g.drawString(c6hoices2[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c6hoices2[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c6hoices2[0], x1 - 470, 310);
g.drawString(c6hoices2[1], x2 - 270, 310);
g.drawString(c6hoices2[2], x3 + 300, 310);
g.drawString(c6hoices2[3], x4 + 500, 310);
}

//LEVEL 6_3
else if(Playing.e3level6 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices3[0]) / 2;
g.drawString(c6hoices3[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c6hoices3[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices3[1]) / 2;
g.drawString(c6hoices3[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c6hoices3[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices3[2]) / 2;
g.drawString(c6hoices3[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c6hoices3[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices3[3]) / 2;
g.drawString(c6hoices3[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c6hoices3[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c6hoices3[0], x1 - 470, 310);
g.drawString(c6hoices3[1], x2 - 270, 310);
g.drawString(c6hoices3[2], x3 + 300, 310);
g.drawString(c6hoices3[3], x4 + 500, 310);
}

//LEVEL 6_4
else if(Playing.e4level6 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices4[0]) / 2;
g.drawString(c6hoices4[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c6hoices4[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices4[1]) / 2;
g.drawString(c6hoices4[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c6hoices4[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices4[2]) / 2;
g.drawString(c6hoices4[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c6hoices4[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices4[3]) / 2;
g.drawString(c6hoices4[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c6hoices4[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c6hoices4[0], x1 - 470, 310);
g.drawString(c6hoices4[1], x2 - 270, 310);
g.drawString(c6hoices4[2], x3 + 300, 310);
g.drawString(c6hoices4[3], x4 + 500, 310);
}

//LEVEL 6_5
else if(Playing.e5level6 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices5[0]) / 2;
g.drawString(c6hoices5[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c6hoices5[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices5[1]) / 2;
g.drawString(c6hoices5[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c6hoices5[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices5[2]) / 2;
g.drawString(c6hoices5[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c6hoices5[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c6hoices5[3]) / 2;
g.drawString(c6hoices5[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c6hoices5[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c6hoices5[0], x1 - 470, 310);
g.drawString(c6hoices5[1], x2 - 270, 310);
g.drawString(c6hoices5[2], x3 + 300, 310);
g.drawString(c6hoices5[3], x4 + 500, 310);
}

//LEVEL 7
if(Playing.elevel7 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices1[0]) / 2;
g.drawString(c7hoices1[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c7hoices1[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices1[1]) / 2;
g.drawString(c7hoices1[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c7hoices1[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices1[2]) / 2;
g.drawString(c7hoices1[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c7hoices1[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices1[3]) / 2;
g.drawString(c7hoices1[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c7hoices1[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c7hoices1[0], x1 - 470, 310);
g.drawString(c7hoices1[1], x2 - 270, 310);
g.drawString(c7hoices1[2], x3 + 300, 310);
g.drawString(c7hoices1[3], x4 + 500, 310);
}

//LEVEL 7_2
else if(Playing.e2level7 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices2[0]) / 2;
g.drawString(c7hoices2[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c7hoices2[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices2[1]) / 2;
g.drawString(c7hoices2[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c7hoices2[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices2[2]) / 2;
g.drawString(c7hoices2[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c7hoices2[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices2[3]) / 2;
g.drawString(c7hoices2[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c7hoices2[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c7hoices2[0], x1 - 470, 310);
g.drawString(c7hoices2[1], x2 - 270, 310);
g.drawString(c7hoices2[2], x3 + 300, 310);
g.drawString(c7hoices2[3], x4 + 500, 310);
}

//LEVEL 7_3
else if(Playing.e3level7 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices3[0]) / 2;
g.drawString(c7hoices3[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c7hoices3[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices3[1]) / 2;
g.drawString(c7hoices3[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c7hoices3[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices3[2]) / 2;
g.drawString(c7hoices3[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c7hoices3[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices3[3]) / 2;
g.drawString(c7hoices3[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c7hoices3[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c7hoices3[0], x1 - 470, 310);
g.drawString(c7hoices3[1], x2 - 270, 310);
g.drawString(c7hoices3[2], x3 + 300, 310);
g.drawString(c7hoices3[3], x4 + 500, 310);
}

//LEVEL 7_4
else if(Playing.e4level7 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices4[0]) / 2;
g.drawString(c7hoices4[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c7hoices4[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices4[1]) / 2;
g.drawString(c7hoices4[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c7hoices4[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices4[2]) / 2;
g.drawString(c7hoices4[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c7hoices4[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices4[3]) / 2;
g.drawString(c7hoices4[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c7hoices4[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c7hoices4[0], x1 - 470, 310);
g.drawString(c7hoices4[1], x2 - 270, 310);
g.drawString(c7hoices4[2], x3 + 300, 310);
g.drawString(c7hoices4[3], x4 + 500, 310);
}

//LEVEL 7_5
else if(Playing.e5level7 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices5[0]) / 2;
g.drawString(c7hoices5[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c7hoices5[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices5[1]) / 2;
g.drawString(c7hoices5[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c7hoices5[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices5[2]) / 2;
g.drawString(c7hoices5[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c7hoices5[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c7hoices5[3]) / 2;
g.drawString(c7hoices5[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c7hoices5[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c7hoices5[0], x1 - 470, 310);
g.drawString(c7hoices5[1], x2 - 270, 310);
g.drawString(c7hoices5[2], x3 + 300, 310);
g.drawString(c7hoices5[3], x4 + 500, 310);
}


//LEVEL 8
if(Playing.elevel8 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices1[0]) / 2;
g.drawString(c8hoices1[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c8hoices1[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices1[1]) / 2;
g.drawString(c8hoices1[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c8hoices1[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices1[2]) / 2;
g.drawString(c8hoices1[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c8hoices1[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices1[3]) / 2;
g.drawString(c8hoices1[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c8hoices1[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c8hoices1[0], x1 - 470, 310);
g.drawString(c8hoices1[1], x2 - 270, 310);
g.drawString(c8hoices1[2], x3 + 300, 310);
g.drawString(c8hoices1[3], x4 + 500, 310);
}

//LEVEL 8_2
else if(Playing.e2level8== true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices2[0]) / 2;
g.drawString(c8hoices2[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c8hoices2[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices2[1]) / 2;
g.drawString(c8hoices2[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c8hoices2[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices2[2]) / 2;
g.drawString(c8hoices2[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c8hoices2[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices2[3]) / 2;
g.drawString(c8hoices2[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c8hoices2[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c8hoices2[0], x1 - 470, 310);
g.drawString(c8hoices2[1], x2 - 270, 310);
g.drawString(c8hoices2[2], x3 + 300, 310);
g.drawString(c8hoices2[3], x4 + 500, 310);
}

//LEVEL 8_3
else if(Playing.e3level8 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices3[0]) / 2;
g.drawString(c8hoices3[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c8hoices3[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices3[1]) / 2;
g.drawString(c8hoices3[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c8hoices3[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices3[2]) / 2;
g.drawString(c8hoices3[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c8hoices3[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices3[3]) / 2;
g.drawString(c8hoices3[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c8hoices3[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c8hoices3[0], x1 - 470, 310);
g.drawString(c8hoices3[1], x2 - 270, 310);
g.drawString(c8hoices3[2], x3 + 300, 310);
g.drawString(c8hoices3[3], x4 + 500, 310);
}

//LEVEL 8_4
else if(Playing.e4level8 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices4[0]) / 2;
g.drawString(c8hoices4[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c8hoices4[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices4[1]) / 2;
g.drawString(c8hoices4[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c8hoices4[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices4[2]) / 2;
g.drawString(c8hoices4[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c8hoices4[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices4[3]) / 2;
g.drawString(c8hoices4[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c8hoices4[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c8hoices4[0], x1 - 470, 310);
g.drawString(c8hoices4[1], x2 - 270, 310);
g.drawString(c8hoices4[2], x3 + 300, 310);
g.drawString(c8hoices4[3], x4 + 500, 310);
}

//LEVEL 8_5
else if(Playing.e5level8 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices5[0]) / 2;
g.drawString(c8hoices5[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c8hoices5[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices5[1]) / 2;
g.drawString(c8hoices5[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c8hoices5[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices5[2]) / 2;
g.drawString(c8hoices5[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c8hoices5[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c8hoices5[3]) / 2;
g.drawString(c8hoices5[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c8hoices5[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c8hoices5[0], x1 - 470, 310);
g.drawString(c8hoices5[1], x2 - 270, 310);
g.drawString(c8hoices5[2], x3 + 300, 310);
g.drawString(c8hoices5[3], x4 + 500, 310);
}

//LEVEL 9
if(Playing.elevel9 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices1[0]) / 2;
g.drawString(c9hoices1[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c9hoices1[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices1[1]) / 2;
g.drawString(c9hoices1[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c9hoices1[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices1[2]) / 2;
g.drawString(c9hoices1[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c9hoices1[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices1[3]) / 2;
g.drawString(c9hoices1[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c9hoices1[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c9hoices1[0], x1 - 470, 310);
g.drawString(c9hoices1[1], x2 - 270, 310);
g.drawString(c9hoices1[2], x3 + 300, 310);
g.drawString(c9hoices1[3], x4 + 500, 310);
}

//LEVEL 9_2
else if(Playing.e2level9 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices2[0]) / 2;
g.drawString(c9hoices2[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c9hoices2[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices2[1]) / 2;
g.drawString(c9hoices2[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c9hoices2[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices2[2]) / 2;
g.drawString(c9hoices2[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c9hoices2[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices2[3]) / 2;
g.drawString(c9hoices2[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c9hoices2[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c9hoices2[0], x1 - 470, 310);
g.drawString(c9hoices2[1], x2 - 270, 310);
g.drawString(c9hoices2[2], x3 + 300, 310);
g.drawString(c9hoices2[3], x4 + 500, 310);
}

//LEVEL 9_3
else if(Playing.e3level9 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices3[0]) / 2;
g.drawString(c9hoices3[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c9hoices3[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices3[1]) / 2;
g.drawString(c9hoices3[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c9hoices3[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices3[2]) / 2;
g.drawString(c9hoices3[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c9hoices3[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices3[3]) / 2;
g.drawString(c9hoices3[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c9hoices3[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c9hoices3[0], x1 - 470, 310);
g.drawString(c9hoices3[1], x2 - 270, 310);
g.drawString(c9hoices3[2], x3 + 300, 310);
g.drawString(c9hoices3[3], x4 + 500, 310);
}

//LEVEL 9_4
else if(Playing.e4level9 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices4[0]) / 2;
g.drawString(c9hoices4[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c9hoices4[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices4[1]) / 2;
g.drawString(c9hoices4[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c9hoices4[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices4[2]) / 2;
g.drawString(c9hoices4[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c9hoices4[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices4[3]) / 2;
g.drawString(c9hoices4[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c9hoices4[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c9hoices4[0], x1 - 470, 310);
g.drawString(c9hoices4[1], x2 - 270, 310);
g.drawString(c9hoices4[2], x3 + 300, 310);
g.drawString(c9hoices4[3], x4 + 500, 310);
}

//LEVEL 9_5
else if(Playing.e5level9 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices5[0]) / 2;
g.drawString(c9hoices5[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c9hoices5[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices5[1]) / 2;
g.drawString(c9hoices5[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c9hoices5[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices5[2]) / 2;
g.drawString(c9hoices5[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c9hoices5[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c9hoices5[3]) / 2;
g.drawString(c9hoices5[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c9hoices5[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c9hoices5[0], x1 - 470, 310);
g.drawString(c9hoices5[1], x2 - 270, 310);
g.drawString(c9hoices5[2], x3 + 300, 310);
g.drawString(c9hoices5[3], x4 + 500, 310);
}

//LEVEL 10
if(Playing.elevel10 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices1[0]) / 2;
g.drawString(c10hoices1[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c10hoices1[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices1[1]) / 2;
g.drawString(c10hoices1[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c10hoices1[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices1[2]) / 2;
g.drawString(c10hoices1[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c10hoices1[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices1[3]) / 2;
g.drawString(c10hoices1[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c10hoices1[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c10hoices1[0], x1 - 470, 310);
g.drawString(c10hoices1[1], x2 - 270, 310);
g.drawString(c10hoices1[2], x3 + 300, 310);
g.drawString(c10hoices1[3], x4 + 500, 310);
}

//LEVEL 10_2
else if(Playing.e2level10 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices2[0]) / 2;
g.drawString(c10hoices2[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c10hoices2[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices2[1]) / 2;
g.drawString(c10hoices2[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c10hoices2[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices2[2]) / 2;
g.drawString(c10hoices2[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c10hoices2[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices2[3]) / 2;
g.drawString(c10hoices2[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c10hoices2[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c10hoices2[0], x1 - 470, 310);
g.drawString(c10hoices2[1], x2 - 270, 310);
g.drawString(c10hoices2[2], x3 + 300, 310);
g.drawString(c10hoices2[3], x4 + 500, 310);
}

//LEVEL 10_3
else if(Playing.e3level10 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices3[0]) / 2;
g.drawString(c10hoices3[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c10hoices3[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices3[1]) / 2;
g.drawString(c10hoices3[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c10hoices3[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices3[2]) / 2;
g.drawString(c10hoices3[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c10hoices3[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices3[3]) / 2;
g.drawString(c10hoices3[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c10hoices3[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c10hoices3[0], x1 - 470, 310);
g.drawString(c10hoices3[1], x2 - 270, 310);
g.drawString(c10hoices3[2], x3 + 300, 310);
g.drawString(c10hoices3[3], x4 + 500, 310);
}

//LEVEL 10_4
else if(Playing.e4level10 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices4[0]) / 2;
g.drawString(c10hoices4[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c10hoices4[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices4[1]) / 2;
g.drawString(c10hoices4[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c10hoices4[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices4[2]) / 2;
g.drawString(c10hoices4[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c10hoices4[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices4[3]) / 2;
g.drawString(c10hoices4[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c10hoices4[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c10hoices4[0], x1 - 470, 310);
g.drawString(c10hoices4[1], x2 - 270, 310);
g.drawString(c10hoices4[2], x3 + 300, 310);
g.drawString(c10hoices4[3], x4 + 500, 310);
}

//LEVEL 10_5
else if(Playing.e5level10 == true){
int x1 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices5[0]) / 2;
g.drawString(c10hoices5[0], x1 - 470, 310); // Adjust the position for the black border
g.drawString(c10hoices5[0], x1 - 470 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x2 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices5[1]) / 2;
g.drawString(c10hoices5[1], x2 - 270, 310); // Adjust the position for the black border
g.drawString(c10hoices5[1], x2 - 270 + 2, 310 + 2); // Draw again slightly shifted for the border effect

// Draw the second choice with a black border
int x3 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices5[2]) / 2;
g.drawString(c10hoices5[2], x3 + 300, 310); // Adjust the position for the black border
g.drawString(c10hoices5[2], x3 + 300 + 2, 310 + 2); // Draw again slightly shifted for the border effect

int x4 = Game.GAME_WIDTH / 2 - g.getFontMetrics().stringWidth(c10hoices5[3]) / 2;
g.drawString(c10hoices5[3], x4 + 500, 310); // Adjust the position for the black border
g.drawString(c10hoices5[3], x4 + 500 + 2, 310 + 2); // Draw again slightly shifted for the border effect

g.setColor(Color.white); // Set the actual text color

// Draw the actual text over the border
g.drawString(c10hoices5[0], x1 - 470, 310);
g.drawString(c10hoices5[1], x2 - 270, 310);
g.drawString(c10hoices5[2], x3 + 300, 310);
g.drawString(c10hoices5[3], x4 + 500, 310);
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


