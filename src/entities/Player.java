
package entities;

import audio.AudioPlayer;
import build.me.up.group.project.Game;
import build.me.up.group.project.LOGIN;
import gamestates.Playing;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.imageio.ImageIO;
import ui.Countdown;
import static utilz.Constants.PlayerConstants.*;
import static utilz.Constants.Directions.*;
import utilz.LoadSave;

public class Player extends Entity {
    private int aniTick, aniIndex, aniSpeed = 34;
    private int playerAction = IDLE;
    private int playerDir = -1;
    private boolean movingright  = false, movingleft = false; //attacking = false;
    private BufferedImage[][] animations;
    private boolean left, up, right, down;
    private float playerSpeed = 1.0f * Game.SCALE;
    private float width = 100, height = 120;
    private float xDrawOffset = 17 * Game.SCALE;
    private float yDrawOffset = 1 * Game.SCALE;
    private Playing playing;
    
    
    public static int coinValue = 0;
    public static int totalCoin = coinValue;
    //STATUS BAR UI
    private BufferedImage statusBarImg;
    
    private int statusBarWidth=(int)(192*Game.SCALE);
    private int statusBarHeight=(int)(58*Game.SCALE);
    private int statusBarX=(int)(10*Game.SCALE);
    private int statusBarY=(int)(10*Game.SCALE);
    
    private int healthBarWidth=(int)(150*Game.SCALE);
    private int healthBarHeight=(int)(4*Game.SCALE);
    private int healthBarXStart=(int)(34*Game.SCALE);
    private int healthBarYStart=(int)(14*Game.SCALE);
    
       private int DefBarWidth = (int) (104 * Game.SCALE);
       private int DefBarHeight = (int) (2 * Game.SCALE);
       private int DefBarXStart = (int) (44 * Game.SCALE);
       private int DefBarYStart = (int) (34 * Game.SCALE);
       private int DefWidth = DefBarWidth;
       public static float maxDef = 100;
       public static float currentDef = 0;

    public static int score=0;
    public static int TotalScore = score;
    private float maxHealth = 100;
    private float currentHealth = 40;
    public static int updatedef = 0;
    private int healthWidth = healthBarWidth;
    public Rectangle2D.Float getBounds() {
        return new Rectangle2D.Float((int) hitbox.x, (int) hitbox.y, (int) width, (int) height);
    }
    public Player(float x, float y, int width, int height,Playing playing){
        super(x, y, width, height);
         this.playing = playing;
         this.maxHealth = 100;
         this.currentHealth = 100;
         this.currentDef = 0;
         this.totalCoin=0;
         this.TotalScore=0;
        loadAnimations();
        initHitbox(x,y,30*Game.SCALE,60*Game.SCALE);
        System.out.println("Initial Defense: " + currentDef);
    }
    public float getX() {
        return hitbox.x; // Assuming hitbox.x represents the x-coordinate of the player's position
    }

    public float getWidth() {
        return width; // Assuming width represents the width of the player
    }
    public void update(){
         updateHealthBar();
         updateDefBar();
        if(currentHealth<=0){
            playing.getGame().getAudioPlayer().playEffect(AudioPlayer.DIE);
            playing.getGame().getAudioPlayer().gameOver();
            playing.setGameOver(true);
            Countdown.gameOverval = 1;
            return;
        }
         if(Countdown.gameOverval==2){
             playing.getGame().getAudioPlayer().gameOver();
             playing.setGameOver(true);
             Countdown.gameOverval = 1;
         }
         if(Countdown.levelCompleteval==2){
             playing.getGame().getAudioPlayer().lvlCompleted();
             playing.setLevelComplete(true);
             Countdown.levelCompleteval = 1;
         }  
        /* if(Countdown.correctAnswerval==2){
          playing.getGame().getAudioPlayer().answerCorrect();   
         }*/
         
           updatePos();
           if(movingleft||movingright)
               checkCoinTouched();checkArmorTouched();
               
             //  playing.getGame().getAudioPlayer().coinTouched();}
           if(Playing.Easylevel==true && Playing.Hardlevel == false && Playing.Expertlevel==false){
               checkSpikesTouched();
           }
           if(Playing.Easylevel==false && Playing.Hardlevel == true && Playing.Expertlevel==false){
               checkMetalsTouched();
           }
           if(Playing.Easylevel==false && Playing.Hardlevel == false && Playing.Expertlevel==true){
               checkFireTouched();
           }
           checkStarTouched();
           updateAnimationTick();
           setAnimation();
           //currentDef = getArmorFromDatabase();
           //System.out.println("Current Defense: " + currentDef);
           
    }
    private void checkCoinTouched() {
       playing.checkCoinTouched(hitbox);
    }
     private void checkArmorTouched() {
       playing.checkArmorTouched(hitbox);
    }
    private void checkSpikesTouched() {
       playing.checkSpikesTouched(this);
       
    }
     private void checkMetalsTouched() {
       playing.checkMetalsTouched(this);
       
    }
     private void checkFireTouched() {
       playing.checkFireTouched(this);
       
    }
     private void checkStarTouched() {
       playing.checkStarTouched(hitbox);
       
    }
    /*private void checkContainerTouched() {
       playing.checkCoinTouched(hitbox);
       
    }*/
    private void updateHealthBar() {
     healthWidth = (int)((currentHealth/(float)maxHealth)* healthBarWidth);  
    }
    private void updateDefBar() {
     DefWidth = (int)((currentDef/(float)maxDef)* DefBarWidth);  
    }
    public void render(Graphics g){
         g.drawImage(animations[playerAction][aniIndex], (int)(hitbox.x - xDrawOffset), (int)(hitbox.y - yDrawOffset),(int)width,(int)height, null);
         drawHitbox(g);
         drawUI(g);
       // g.drawImage(animations[playerAction][aniIndex], (int)20, (int)370,128,144, null);
    }
    private void drawUI(Graphics g) {
    if(updatedef == 0){currentDef = getArmorFromDatabase(); updatedef = 1;}
    g.drawImage(statusBarImg, statusBarX, statusBarY, statusBarWidth, statusBarHeight, null); 
    //HEALTH
    g.setColor(Color.RED); // Set color to red
    g.fillRect(healthBarXStart + statusBarX, healthBarYStart + statusBarY, healthWidth, healthBarHeight);
    //DEF
    g.setColor(Color.LIGHT_GRAY);
		g.fillRect(DefBarXStart + statusBarX, DefBarYStart + statusBarY, DefWidth, DefBarHeight);
   
                g.setColor(Color.BLACK);
    g.setFont(new Font("Arial", Font.BOLD, 30)); // Set font to bold Arial with size 30
    String coinText = "Coin: " + totalCoin;
    String scoreText = "Score: " + TotalScore;

    // Draw coin text
    g.drawString(coinText, 40 - 1, 130 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.YELLOW);
    g.drawString(coinText, 40 + 1, 130 + 1); // Draw coin text with yellow shadow
    
    // Draw score text
    g.setColor(Color.BLACK);
    g.drawString(scoreText, 40 - 1, 170 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.WHITE);
    g.drawString(scoreText, 40 + 1, 170 + 1); // Draw score text with white shadow
}

     private void updateAnimationTick() {
   aniTick++;
    if(aniTick >= aniSpeed){
        aniTick = 0;
        aniIndex++;
        if(aniIndex >= GetSpriteAmount(playerAction)){
             aniIndex = 0;
             //attacking = false;
        }
           
    }
     }
        private void setAnimation() {        
            int startAni = playerAction;
   if(movingright)
       playerAction = WALKRIGHT;
   else if(movingleft)
       playerAction = WALKLEFT;
   else
       playerAction = IDLE;
   
  // if(attacking)
   //    playerAction = ATTACK_1;   
        
   if (startAni != playerAction)
       resetAniTick();
        }
 
private void resetAniTick() {
    aniTick = 0;
    aniIndex = 0;
    }
    private void updatePos() {
        
        movingright = false;
        movingleft = false;
        
      if(left && !right){
          hitbox.x-=playerSpeed;
          movingleft = true;
      }else if (right && !left){
              hitbox.x += playerSpeed;
               movingright = true;
    }
    
  /*   if(up && !down){
          y-=playerSpeed;
           moving = true;
      }else if (down && !up){
          y+= playerSpeed;
           moving = true;
      }*/
  float nextX = hitbox.x;
   if (nextX >= 0 && nextX + width <= Game.GAME_WIDTH+50) {
        // Update the position if it stays within the bounds
        hitbox.x = nextX;
    } else {
        // If the next position is out of bounds, adjust the position to stay within bounds
        if (nextX < 0) {
            hitbox.x = 0;
        } else if (nextX + width > Game.GAME_WIDTH+50) {
            hitbox.x = Game.GAME_WIDTH+50 - width;
        }
    }
    }
    public void changeHealth(float value){
        
        currentHealth += value;
        
        if(currentHealth <= 0){
            currentHealth = 0;
            System.out.println("GAME OVER");
        }else if(currentHealth >= maxHealth){
            currentHealth = maxHealth;
        }
    }
    public void changeDef(float value){
        currentDef+=value;
        if(currentDef <= 0){
            currentDef = 0;
            System.out.println("NO DEF");
        }else if(currentDef >= maxDef){
            currentDef = maxDef;
        }
    }
    public void changePower(int value){
        totalCoin+=value;
    }
    public void changeScore(int value){
        TotalScore+=value;
    }
        private void loadAnimations() {

        BufferedImage img = LoadSave.GetSpriteAtlas(LoadSave.PLAYER_ATLAS);
                    animations = new BufferedImage[7][13];
        
        for (int j = 0; j < animations.length; j++)
        for (int i = 0; i < animations[j].length; i++)
           // animations[j][i] = img.getSubimage(i*46, j*47, 46, 47);
            animations[j][i]=img.getSubimage((int) (i*121.923076923), j*124, (int) 121.923076923, 124);
        //animations[j][i] = img.getSubimage(i*77, j*79, 77, 79);
        
      statusBarImg = LoadSave.GetSpriteAtlas(LoadSave.STATUS_BAR);
      
    } public void resetAll() {
        resetDirBooleans();
        playerAction = IDLE;
        currentHealth = maxHealth;
        score = TotalScore;
        hitbox.x=x;
        hitbox.y=y;
        movingright=false;
        movingleft=false;
		
    }   
     public void resetDirBooleans(){
         left = false;
         right = false;
         up = false;
         down = false;
     }
     

     public void setAttacking(boolean attacking){
        // this.attacking = attacking;
     }
     public boolean isLeft(){
         return left;
     }
     public void setLeft(boolean left){
         this.left = left;     }   

     public boolean isUp(){
         return up;
     }
     public void setUp(boolean up){
         this.up = up;     }   

     public boolean isRight(){
         return right;
     }
     public void setRight(boolean right){
         this.right = right;     }   

  public boolean isDown(){
         return down;
     }
     public void setDown(boolean down){
         this.down = down;     }   

    public void hurt() {
       int spikedamage =(int) 0.01; 
       
       if(currentDef > 1)
          currentDef = currentDef - spikedamage;
       else
           currentHealth = currentHealth - spikedamage;
       
    }
    public float getArmorFromDatabase() {
        float armor = 0;
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
            st = con.createStatement();
            String query = "SELECT Armor FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
            rs = st.executeQuery(query);

            if (rs.next()) {
                armor = rs.getFloat("Armor");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (st != null) st.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Armor: "+armor);
        return armor;
    }
  
}
