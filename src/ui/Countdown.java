package ui;
import choices.ChoiceA1;
import choices.ChoiceHard;
import choices.ExpertChoices;
import gamestates.Gamestate;
import gamestates.Playing;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;
import utilz.LoadSave;
import entities.Player;
import java.awt.geom.Rectangle2D;
import static utilz.Constants.ObjectConstant.*;

public class Countdown {
    
    private static final int WIDTH = 260;
    private static final int HEIGHT = 650;
    private static final int SPRITE_WIDTH = 65;
    private static final int SPRITE_HEIGHT = 65;
    private static final int COUNTDOWN_SECONDS = 10;
    private BufferedImage spriteSheet;
    private int remainingSeconds = COUNTDOWN_SECONDS;
    private Timer timer;
    private boolean countdownRunning = false;
    private Playing playing;
    private ChoiceA1[] choices; // Declare choices array
    private ChoiceHard[] hchoices;
    private ExpertChoices[] echoices;
    private Player player; // Declare player object
    public static int level = 0;
    public static int val = 1;
    public static int gameOverval = 1;
    public static int levelCompleteval = 1;
    public static int correctAnswerval = 1;
    public static boolean correctAnswer = false;
    public static int wrongAnswerval = 1;
    public static boolean wrongAnswer = false;
    public static int level10 = 0;
  //  public static int scoreStorage;
  //  public static int coinStorage;
        public Countdown(Playing playing,ChoiceA1[] choices,ChoiceHard[] hchoices,ExpertChoices[] echoices, Player player) { 
        this.player = player;
        this.playing = playing;
        this.choices = choices;
        this.hchoices = hchoices;
        this.echoices = echoices;
        loadSpriteSheet();
        
    }

    private void loadSpriteSheet() {
        spriteSheet = LoadSave.GetSpriteAtlas(LoadSave.NUMBER_CD);
    }
    private int remainingTime = COUNTDOWN_SECONDS;
    private void startCountdown() {
    if (!countdownRunning) {
        // If there are remaining seconds, resume the countdown
        if (remainingSeconds > 0) {
            timer = new Timer(1000, e -> {
                remainingSeconds--;
                if (remainingSeconds < 1) {
                    ((Timer) e.getSource()).stop();
                    System.out.println("FINISH NA");       
                } else {
                    System.out.println("Remaining time: " + remainingSeconds);
                }
            });
            timer.start(); // Start the timer
            System.out.println("COUNTDOWN RESUMED");
            countdownRunning = true;
        
        }else {
            
            remainingSeconds = COUNTDOWN_SECONDS;
            timer = new Timer(1000, e -> {
                remainingSeconds--;
                if (remainingSeconds < 1) {
                    ((Timer) e.getSource()).stop();
                    System.out.println("FINISH NA");
                } else {
                    System.out.println("Remaining time: " + remainingSeconds);
                }
            });
            timer.start(); // Start the timer
            System.out.println("COUNTDOWN START");
            countdownRunning = true;
        }
    }
}

public void pauseCountdown() {
    if (timer != null && timer.isRunning()) {
        timer.stop();
        countdownRunning = false;
        System.out.println("Countdown paused.");
    }
    
}


   public void update(Gamestate gameState) {
    if (gameState == Gamestate.PLAYING) {
        startCountdown();
    } else{
       pauseCountdown();
    }
}
public void draw(Graphics g) {
    
     Rectangle2D.Float playerBounds = new Rectangle2D.Float(
    (int) player.hitbox.x,
    (int) player.hitbox.y,
    (int) player.hitbox.width,
    (int) player.hitbox.height
);
      for (ChoiceA1 cb : choices) {
        cb.update(playerBounds);
       
    }
      for (ChoiceHard hcb : hchoices) {
        hcb.update(playerBounds);
       
    }
      for (ExpertChoices ecb : echoices) {
        ecb.update(playerBounds);
       
    }
        if (countdownRunning && remainingSeconds > 0 && remainingSeconds <= COUNTDOWN_SECONDS) {
            BufferedImage numberSprite = getNumberSprite(remainingSeconds);
            g.drawImage(numberSprite, 600, 10, SPRITE_WIDTH, SPRITE_HEIGHT, null);
        } else if (remainingSeconds < 1) {
            
            //EASY
            //Level1
            if(Playing.level1==true){
                val = 1;
            if (choices[0].isPlayerInside(playerBounds)) { 
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                if(val == 1){Player.TotalScore+=100;val=2;}
                Playing.level1=false;
                Playing.nextlevel1=true;
                playing.reset();
                val = 1;
                }else if (choices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.level1=false;
                Playing.nextlevel1=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            }else if(Playing.nextlevel1==true){
                if (choices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.nextlevel1=false;
                Playing.nextlevel1_2=true;
                playing.reset();
                val = 1;
               }else if (choices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.nextlevel1=false; 
                Playing.nextlevel1_2=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}    
            }else if(Playing.nextlevel1_2==true){
                if (choices[0].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval ==1)
                {Player.TotalScore+=100;val=2;levelCompleteval=2;level=1;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                val = 1;playing.resetSome();
                }else if (choices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=1;}playing.resetSome();
            }else {gameOverval = 2;playing.resetSome();}  
                
            //Level2
            }else if(Playing.level2==true){
                val = 1;
            if (choices[0].isPlayerInside(playerBounds)) {              
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.level2=false;
                Playing.nextlevel2=true;
                playing.reset();
                val = 1;
                }else if (choices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.level2=false;
                Playing.nextlevel2=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            }else if(Playing.nextlevel2==true){
                if (choices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.nextlevel2=false;
                Playing.nextlevel2_2=true;
                playing.reset();
                val = 1;
               }else if (choices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.nextlevel2=false; 
                Playing.nextlevel2_2=true;
                playing.reset();
            }else {gameOverval = 2;playing.resetSome();}    
            }else if(Playing.nextlevel2_2==true){
                if (choices[1].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval ==1)
                {Player.TotalScore+=100;val=2;levelCompleteval=2;level=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                val = 1;playing.resetSome();
                }else if (choices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=2;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}  
         
            //LEVEL 3
            }else if(Playing.level3==true){
                val = 1;
                if (choices[1].isPlayerInside(playerBounds)) {              
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.level3=false;
                Playing.nextlevel3=true;
                playing.reset();
                val = 1;
                }else if (choices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.level3=false;
                Playing.nextlevel3=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            }else if(Playing.nextlevel3==true){
                if (choices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.nextlevel3=false;
                Playing.nextlevel3_2=true;
                playing.reset();
                val = 1;
               }else if (choices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.nextlevel3=false; 
                Playing.nextlevel3_2=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}    
            }else if(Playing.nextlevel3_2==true){
                if (choices[1].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval ==1)
                {Player.TotalScore+=100;val=2;levelCompleteval=2;level=3;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                val = 1;playing.resetSome();
                }else if (choices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=3;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}  
            
           
           //LEVEL 4
            }else if(Playing.level4==true){
                val = 1;
                if (choices[0].isPlayerInside(playerBounds)) {              
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.level4=false;
                Playing.nextlevel4=true;
                playing.reset();
                val = 1;
                }else if (choices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.level4 = false;
                Playing.nextlevel4=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            }else if(Playing.nextlevel4==true){
                if (choices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.nextlevel4=false;
                Playing.nextlevel4_2=true;
                playing.reset();
                val = 1;
               }else if (choices[0].isPlayerInside(playerBounds)){
               wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.nextlevel4=false; 
                Playing.nextlevel4_2=true;
                playing.reset();
            }else {gameOverval = 2;playing.resetSome();}    
            }else if(Playing.nextlevel4_2==true){
                if (choices[0].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval ==1)  
                {Player.TotalScore+=100;val=2;levelCompleteval=2;level=4;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                val = 1;playing.resetSome();
                }else if (choices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=4;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}       
                
            
            //LEVEL 5
            }else if(Playing.level5==true){
                val = 1;
                if (choices[1].isPlayerInside(playerBounds)) {              
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.level5=false;
                Playing.nextlevel5=true;
                playing.reset();
                val = 1;
                }else if (choices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.level5=false;
                Playing.nextlevel5=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            }else if(Playing.nextlevel5==true){
                if (choices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.nextlevel5=false;
                Playing.nextlevel5_2=true;
                playing.reset();
                val = 1;
               }else if (choices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.nextlevel5=false; 
                Playing.nextlevel5_2=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}    
            }else if(Playing.nextlevel5_2==true){
                if (choices[1].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval ==1)
                {Player.TotalScore+=100;val=2;levelCompleteval=2;level=5;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                val = 1;playing.resetSome();
                }else if (choices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=5;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}       
                
                
            //HARD LEVELS
            //LEVEL1
            }else if(Playing.hlevel1==true){
                val = 1;
                if (hchoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.hlevel1=false;
                Playing.h2level1=true;
                playing.reset();
                val = 1;
                }else if(hchoices[1].isPlayerInside(playerBounds)||hchoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.hlevel1=false;
                Playing.h2level1=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            // Next hard level 1.2
            }else if(Playing.h2level1==true){
                if (hchoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h2level1=false;
                Playing.h3level1=true;
                playing.reset();
                val = 1;
                }else if(hchoices[1].isPlayerInside(playerBounds)||hchoices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h2level1=false;
                Playing.h3level1=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next hard level 1.3
            }else if(Playing.h3level1==true){
                if (hchoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h3level1=false;
                Playing.h4level1=true;
                playing.reset();
                val = 1;
                }else if(hchoices[0].isPlayerInside(playerBounds)||hchoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h3level1=false;
                Playing.h4level1=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next hard level 1.4
            }else if(Playing.h4level1==true){
                if (hchoices[0].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=6;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
                }else if(hchoices[1].isPlayerInside(playerBounds)||hchoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=6;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
             
            //HARD LEVEL 2
             }else if(Playing.hlevel2==true){
                val=1;
                if (hchoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.hlevel2=false;
                Playing.h2level2=true;
                playing.reset();
                val = 1;
            } else if(hchoices[0].isPlayerInside(playerBounds)||hchoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.hlevel2=false;
                Playing.h2level2=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            // Next hard level 2.2
            }else if(Playing.h2level2==true){
                if (hchoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h2level2=false;
                Playing.h3level2=true;
                playing.reset();
                val = 1;
            }  else if(hchoices[1].isPlayerInside(playerBounds)||hchoices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h2level2=false;
                Playing.h3level2=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            //Next hard level 2.3
            }else if(Playing.h3level2==true){
                if (hchoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h3level2=false;
                Playing.h4level2=true;
                playing.reset();
                val = 1;
            }  else if(hchoices[1].isPlayerInside(playerBounds)||hchoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h3level2=false;
                Playing.h4level2=true;
                playing.reset();
           } else {gameOverval = 2; playing.resetSome();}
            //Next hard level 2.4
            }else if(Playing.h4level2==true){
                if (hchoices[2].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=7;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
            } else if(hchoices[0].isPlayerInside(playerBounds)||hchoices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=7;}playing.resetSome();
            } else {gameOverval = 2; playing.resetSome();}
                    
             //HARD LEVEL 3
             }else if(Playing.hlevel3==true){
                val=1;
                if (hchoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.hlevel3=false;
                Playing.h2level3=true;
                playing.reset();
                val = 1;
            } else if(hchoices[0].isPlayerInside(playerBounds)||hchoices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.hlevel3=false;
                Playing.h2level3=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            // Next hard level 3.2
            }else if(Playing.h2level3==true){
                if (hchoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h2level3=false;
                Playing.h3level3=true;
                playing.reset();
                val = 1;
            }  else if(hchoices[2].isPlayerInside(playerBounds)||hchoices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h2level3=false;
                Playing.h3level3=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            //Next hard level 3.3
            }else if(Playing.h3level3==true){
                if (hchoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h3level3=false;
                Playing.h4level3=true;
                playing.reset();
                val = 1;
            }  else if(hchoices[1].isPlayerInside(playerBounds)||hchoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h3level3=false;
                Playing.h4level3=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            //Next hard level 3.4
            }else if(Playing.h4level3==true){
                if (hchoices[2].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=8;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
            } else if(hchoices[0].isPlayerInside(playerBounds)||hchoices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=8;}playing.resetSome();
            } else {gameOverval = 2; playing.resetSome();}
                    
             //HARD LEVEL 4
             }else if(Playing.hlevel4==true){
                val=1;
                if (hchoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.hlevel4=false;
                Playing.h2level4=true;
                playing.reset();
                val = 1;
            } else if(hchoices[1].isPlayerInside(playerBounds)||hchoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.hlevel4=false;
                Playing.h2level4=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            // Next hard level 4.2
            }else if(Playing.h2level4==true){
                if (hchoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h2level4=false;
                Playing.h3level4=true;
                playing.reset();
                val = 1;
            }  else if(hchoices[2].isPlayerInside(playerBounds)||hchoices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h2level4=false;
                Playing.h3level4=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next hard level 4.3
            }else if(Playing.h3level4==true){
                if (hchoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h3level4=false;
                Playing.h4level4=true;
                playing.reset();
                val = 1;
            }  else if(hchoices[0].isPlayerInside(playerBounds)||hchoices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h3level4=false;
                Playing.h4level4=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next hard level 4.4
            }else if(Playing.h4level4==true){
                if (hchoices[1].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=9;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
            } else if(hchoices[0].isPlayerInside(playerBounds)||hchoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=9;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
                
              //HARD LEVEL 5
             }else if(Playing.hlevel5==true){
                val=1;
                if (hchoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.hlevel5=false;
                Playing.h2level5=true;
                playing.reset();
                val = 1;
            } else if(hchoices[0].isPlayerInside(playerBounds)||hchoices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.hlevel5=false;
                Playing.h2level5=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            // Next hard level 5.2
            }else if(Playing.h2level5==true){
                if (hchoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h2level5=false;
                Playing.h3level5=true;
                playing.reset();
                val = 1;
            }  else if(hchoices[2].isPlayerInside(playerBounds)||hchoices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h2level5=false;
                Playing.h3level5=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next hard level 5.3
            }else if(Playing.h3level5==true){
                if (hchoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h3level5=false;
                Playing.h4level5=true;
                playing.reset();
                val = 1;
            }  else if(hchoices[1].isPlayerInside(playerBounds)||hchoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h3level5=false;
                Playing.h4level5=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next hard level 5.4
            }else if(Playing.h4level5==true){
                if (hchoices[2].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=10;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
            }else if(hchoices[0].isPlayerInside(playerBounds)||hchoices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=10;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
            
             //HARD LEVEL 6
             }else if(Playing.hlevel6==true){
                val=1;
                if (hchoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.hlevel6=false;
                Playing.h2level6=true;
                playing.reset();
                val = 1;
            } else if(hchoices[0].isPlayerInside(playerBounds)||hchoices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.hlevel6=false;
                Playing.h2level6=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            // Next hard level 6.2
            }else if(Playing.h2level6==true){
                if (hchoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h2level6=false;
                Playing.h3level6=true;
                playing.reset();
                val = 1;
            }  else if(hchoices[2].isPlayerInside(playerBounds)||hchoices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h2level6=false;
                Playing.h3level6=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next hard level 6.3
            }else if(Playing.h3level6==true){
                if (hchoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h3level6=false;
                Playing.h4level6=true;
                playing.reset();
                val = 1;
            }  else if(hchoices[0].isPlayerInside(playerBounds)||hchoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h3level6=false;
                Playing.h4level6=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next hard level 6.4
            }else if(Playing.h4level6==true){
                if (hchoices[2].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=11;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
            } else if(hchoices[0].isPlayerInside(playerBounds)||hchoices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=11;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
            
                
             //HARD LEVEL 7
             }else if(Playing.hlevel7==true){
                val=1;
                if (hchoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.hlevel7=false;
                Playing.h2level7=true;
                playing.reset();
                val = 1;
            } else if(hchoices[1].isPlayerInside(playerBounds)||hchoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.hlevel7=false;
                Playing.h2level7=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            // Next hard level 7.2
            }else if(Playing.h2level7==true){
                if (hchoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h2level7=false;
                Playing.h3level7=true;
                playing.reset();
                val = 1;
            }  else if(hchoices[1].isPlayerInside(playerBounds)||hchoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h2level7=false;
                Playing.h3level7=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next hard level 7.3
            }else if(Playing.h3level7==true){
                if (hchoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.h3level7=false;
                Playing.h4level7=true;
                playing.reset();
                val = 1;
            }  else if(hchoices[1].isPlayerInside(playerBounds)||hchoices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.h3level7=false;
                Playing.h4level7=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next hard level 7.4
            }else if(Playing.h4level7==true){
                if (hchoices[1].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=12;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
            } else if(hchoices[0].isPlayerInside(playerBounds)||hchoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=12;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
                
            
                
            // EXPERT LEVELS
            //LEVEL 1
            }else if(Playing.elevel1==true){
                val = 1;
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.elevel1=false;
                Playing.e2level1=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                Playing.elevel1=false;
                Playing.e2level1=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            // Next expert level 1.2
            }else if(Playing.e2level1==true){
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e2level1=false;
                Playing.e3level1=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e2level1=false;
                Playing.e3level1=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 1.3
            }else if(Playing.e3level1==true){
                if (echoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e3level1=false;
                Playing.e4level1=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                Playing.e3level1=false;
                Playing.e4level1=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 1.4
             }else if(Playing.e4level1==true){
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e4level1=false;
                Playing.e5level1=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                Playing.e4level1=false;
                Playing.e5level1=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            //Next hard level 1.5
            }else if(Playing.e5level1==true){
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=13;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=13;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
                
             
             //LEVEL 2
            }else if(Playing.elevel2==true){
                val = 1;
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.elevel2=false;
                Playing.e2level2=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.elevel2=false;
                Playing.e2level2=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            // Next expert level 2.2
            }else if(Playing.e2level2==true){
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e2level2=false;
                Playing.e3level2=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e2level2=false;
                Playing.e3level2=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 2.3
            }else if(Playing.e3level2==true){
                if (echoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e3level2=false;
                Playing.e4level2=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[1].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e3level2=false;
                Playing.e4level2=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 2.4
             }else if(Playing.e4level2==true){
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e4level2=false;
                Playing.e5level2=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                Playing.e4level2=false;
                Playing.e5level2=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            //Next hard level 2.5
            }else if(Playing.e5level2==true){
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=14;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=14;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
                
            //LEVEL 3
            }else if(Playing.elevel3==true){
                val = 1;
                if (echoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.elevel3=false;
                Playing.e2level3=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.elevel3=false;
                Playing.e2level3=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            // Next expert level 3.2
            }else if(Playing.e2level3==true){
                if (echoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e2level3=false;
                Playing.e3level3=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e2level3=false;
                Playing.e3level3=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 3.3
            }else if(Playing.e3level3==true){
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e3level3=false;
                Playing.e4level3=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e3level3=false;
                Playing.e4level3=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 3.4
             }else if(Playing.e4level3==true){
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e4level3=false;
                Playing.e5level3=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                Playing.e4level3=false;
                Playing.e5level3=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            //Next hard level 3.5
            }else if(Playing.e5level3==true){
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=15;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=15;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
                
                
            //LEVEL 4
            }else if(Playing.elevel4==true){
                val = 1;
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.elevel4=false;
                Playing.e2level4=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.elevel4=false;
                Playing.e2level4=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            // Next expert level 4.2
            }else if(Playing.e2level4==true){
                if (echoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e2level4=false;
                Playing.e3level4=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)||echoices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e2level4=false;
                Playing.e3level4=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 4.3
            }else if(Playing.e3level4==true){
                if (echoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e3level4=false;
                Playing.e4level4=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e3level4=false;
                Playing.e4level4=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 4.4
             }else if(Playing.e4level4==true){
                if (echoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e4level4=false;
                Playing.e5level4=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                Playing.e4level4=false;
                Playing.e5level4=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            //Next hard level 4.5
            }else if(Playing.e5level4==true){
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=16;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=16;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
                
                
                
             //LEVEL 5
            }else if(Playing.elevel5==true){
                val = 1;
                if (echoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.elevel5=false;
                Playing.e2level5=true;
                playing.reset();
                val = 1;
                }else if(echoices[2].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.elevel5=false;
                Playing.e2level5=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            // Next expert level 5.2
            }else if(Playing.e2level5==true){
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e2level5=false;
                Playing.e3level5=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e2level5=false;
                Playing.e3level5=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 5.3
            }else if(Playing.e3level5==true){
                if (echoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e3level5=false;
                Playing.e4level5=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[1].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e3level5=false;
                Playing.e4level5=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 5.4
             }else if(Playing.e4level5==true){
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e4level5=false;
                Playing.e5level5=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                Playing.e4level5=false;
                Playing.e5level5=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            //Next hard level 5.5
            }else if(Playing.e5level5==true){
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=17;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=17;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
            
            
            //Level 6 
            }else if(Playing.elevel6==true){
                val = 1;
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.elevel6=false;
                Playing.e2level6=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.elevel6=false;
                Playing.e2level6=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            // Next expert level 6.2
            }else if(Playing.e2level6==true){
                if (echoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e2level6=false;
                Playing.e3level6=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)||echoices[1].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e2level6=false;
                Playing.e3level6=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 6.3
            }else if(Playing.e3level6==true){
                if (echoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e3level6=false;
                Playing.e4level6=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[1].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e3level6=false;
                Playing.e4level6=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 6.4
             }else if(Playing.e4level6==true){
                if (echoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e4level6=false;
                Playing.e5level6=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                Playing.e4level6=false;
                Playing.e5level6=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            //Next hard level 6.5
            }else if(Playing.e5level6==true){
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=18;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=18;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
                
                
            //LEVEL 7
            }else if(Playing.elevel7==true){
                val = 1;
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.elevel7=false;
                Playing.e2level7=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.elevel7=false;
                Playing.e2level7=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            // Next expert level 7.2
            }else if(Playing.e2level7==true){
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e2level7=false;
                Playing.e3level7=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e2level7=false;
                Playing.e3level7=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 7.3
            }else if(Playing.e3level7==true){
                if (echoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e3level7=false;
                Playing.e4level7=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e3level7=false;
                Playing.e4level7=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 7.4
             }else if(Playing.e4level7==true){
                if (echoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e4level7=false;
                Playing.e5level7=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                Playing.e4level7=false;
                Playing.e5level7=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            //Next hard level 7.5
            }else if(Playing.e5level7==true){
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=19;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=19;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
                
                
             //LEVEL 8
            }else if(Playing.elevel8==true){
                val = 1;
                if (echoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.elevel8=false;
                Playing.e2level8=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.elevel8=false;
                Playing.e2level8=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            // Next expert level 8.2
            }else if(Playing.e2level8==true){
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e2level8=false;
                Playing.e3level8=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e2level8=false;
                Playing.e3level8=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 8.3
            }else if(Playing.e3level8==true){
                if (echoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e3level8=false;
                Playing.e4level8=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e3level8=false;
                Playing.e4level8=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 8.4
             }else if(Playing.e4level8==true){
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e4level8=false;
                Playing.e5level8=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                Playing.e4level8=false;
                Playing.e5level8=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            //Next hard level 8.5
            }else if(Playing.e5level8==true){
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=20;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=20;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
                
            
             //LEVEL 9
            }else if(Playing.elevel9==true){
                val = 1;
                if (echoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.elevel9=false;
                Playing.e2level9=true;
                playing.reset();
                val = 1;
                }else if(echoices[2].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.elevel9=false;
                Playing.e2level9=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            // Next expert level 9.2
            }else if(Playing.e2level9==true){
                if (echoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e2level9=false;
                Playing.e3level9=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e2level9=false;
                Playing.e3level9=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 9.3
            }else if(Playing.e3level9==true){
                if (echoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e3level9=false;
                Playing.e4level9=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e3level9=false;
                Playing.e4level9=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 9.4
             }else if(Playing.e4level9==true){
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e4level9=false;
                Playing.e5level9=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                Playing.e4level9=false;
                Playing.e5level9=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            //Next hard level 9.5
            }else if(Playing.e5level9==true){
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=21;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=21;}playing.resetSome();
            }else {gameOverval = 2; playing.resetSome();}
                
                
            //LEVEL 10
            }else if(Playing.elevel10==true){
                val = 1;
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.elevel10=false;
                Playing.e2level10=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.elevel10=false;
                Playing.e2level10=true;
                playing.reset();
            } else {gameOverval = 2; playing.resetSome();}
            // Next expert level 10.2
            }else if(Playing.e2level10==true){
                if (echoices[0].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e2level10=false;
                Playing.e3level10=true;
                playing.reset();
                val = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e2level10=false;
                Playing.e3level10=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 10.3
            }else if(Playing.e3level10==true){
                if (echoices[2].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e3level10=false;
                Playing.e4level10=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[1].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();
                Playing.e3level10=false;
                Playing.e4level10=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}
            //Next expert level 10.4
             }else if(Playing.e4level10==true){
                if (echoices[1].isPlayerInside(playerBounds)) {
                if(val == 1){Player.TotalScore+=100;val=2;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                Playing.e4level10=false;
                Playing.e5level10=true;
                playing.reset();
                val = 1;
                }else if(echoices[0].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[3].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                Playing.e4level10=false;
                Playing.e5level10=true;
                playing.reset();
            }else {gameOverval = 2; playing.resetSome();}       
            //Next hard level 10.5
            }else if(Playing.e5level10==true){
                if (echoices[3].isPlayerInside(playerBounds)) {
                if(val == 1 && levelCompleteval == 1)
                {Player.TotalScore+=100;val=2;levelCompleteval = 2;level=22;}
                correctAnswerval = 2; correctAnswer = true; playing.correctChecker();
                playing.resetSome();level10 = 1;
                }else if(echoices[1].isPlayerInside(playerBounds)||echoices[2].isPlayerInside(playerBounds)||echoices[0].isPlayerInside(playerBounds)){
                wrongAnswer = true; wrongAnswerval = 2; playing.wrongChecker();    
                if(levelCompleteval == 1)
                {levelCompleteval=2;level=22;}playing.resetSome();level10 =1;
            }else {gameOverval = 2; playing.resetSome();}
                
            }
        } 
    }
  
    public boolean isFinished() {
    return remainingSeconds < 1;
}
    private BufferedImage getNumberSprite(int number) {
        int row = number - 1;
        int col = 0;
        return spriteSheet.getSubimage(col * SPRITE_WIDTH, row * SPRITE_HEIGHT, SPRITE_WIDTH, SPRITE_HEIGHT);
    }
}

/*

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.swing.Timer;
import utilz.LoadSave;
import static utilz.Constants.UI.CountdownNumbers.*;

public class Countdown {
    private BufferedImage[][] imgs;
    private int index = 0;
    private int yPos = 285; // Initial Y-axis position
    private Timer timer;
    
    public Countdown() {
        loadImgs();
        startAnimation();
    }
    
    private void loadImgs() {
        BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.NUMBER_CD);
        imgs = new BufferedImage[10][4];
        for (int i = 0; i < imgs.length; i++) {
            imgs[i][1] = temp.getSubimage(100, 100, NUMBER_DEFAULT_WIDTH, NUMBER_DEFAULT_HEIGHT);
        }
    }
    
    private void startAnimation() {
        timer = new Timer(1000, e -> {
            if (yPos >= 0) {
                yPos -= 65; // Decrement Y-axis position by 65 every second
                index++; // Increment index to display the next number
                if (index >= imgs.length) {
                    index = 0; // Reset index if it exceeds the number of images
                }
            } else {
                timer.stop(); // Stop the timer when countdown reaches 0
            }
        });
        timer.start(); // Start the timer
    }
    
    public void update() {
        if (timer.isRunning()) {
            // Check if yPos is greater than or equal to 0 to prevent going below the image
            if (yPos >= 0) {
                yPos -= 65; // Decrement Y-axis position by 65 every second
                index++; // Increment index to display the next number
                if (index >= imgs.length) {
                    index = 0; // Reset index if it exceeds the number of images
                }
            } else {
                timer.stop(); // Stop the timer when countdown reaches 0
            }
        }
    }
    
    public void draw(Graphics g) {
        if (index >= 0 && index < imgs.length) {
            g.drawImage(imgs[index][1], 100, yPos, null); // Draw the current number at yPos
        }
    }
}*/


