
package gamestates;

import audio.AudioPlayer;
import build.me.up.group.project.Game;
import choices.ChoiceA1;
import choices.ChoiceHard;
import choices.ExpertChoices;
import entities.Dragon;
import entities.NormalBird;
import entities.Player;
import entities.Snake;
import static gamestates.Gamestate.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import javax.swing.Timer;
import levels.LevelManager;
import objects.Coin;
import objects.ObjectManager;
import traps.Woodtrap;
import ui.PauseOverlay;
import utilz.LoadSave;
import ui.Countdown;
import ui.GameOverOverlay;
import ui.LevelCompletedOverlay;


public class Playing extends State implements Statemethods{
    
    private Player player;
    private Woodtrap woodtrap;
    private NormalBird normalbird;
   // private Dragon dragon;
    private Snake snake;
    private LevelManager levelManager;
    private ObjectManager objectManager;
    private PauseOverlay pauseOverlay;
    private GameOverOverlay gameOverOverlay;
    private LevelCompletedOverlay levelCompletedOverlay;
    //private Level1 level1;
   
    private int xLvlOffset;
    
    private BufferedImage q1,bigq1;
    private int q1X,bigq1X;
    private int stopX;
    private int normalbirdx;
    private int snakex;
    public static int dragonx;
    
    private ChoiceA1[] choices = new ChoiceA1[2];
    private ChoiceHard[] hchoices = new ChoiceHard[3];
    private ExpertChoices[] echoices = new ExpertChoices[4];
    private Countdown countdown;
    
    public static boolean Easylevel = false;
    public static boolean Hardlevel = false;
    public static boolean Expertlevel = false;
    
    //EASY LEVELS
    //LEVEL 1
    public static boolean level1 = false;
    public static boolean nextlevel1 = false;
    public static boolean nextlevel1_2 = false;
    //LEVEL 2
    public static boolean level2 = false;
    public static boolean nextlevel2 = false;
    public static boolean nextlevel2_2 = false;
    //LEVEL 3
    public static boolean level3 = false;
    public static boolean nextlevel3 = false;
    public static boolean nextlevel3_2 = false;
    //LEVEL 4
    public static boolean level4 = false;
    public static boolean nextlevel4 = false;
    public static boolean nextlevel4_2 = false;
    //LEVEL 5
    public static boolean level5 = false;
    public static boolean nextlevel5 = false;
    public static boolean nextlevel5_2 = false;
    
    
    //HARD LEVELS
    //HARD Level 1
    public static boolean hlevel1 = false;
    public static boolean h2level1 = false;
    public static boolean h3level1 = false;
    public static boolean h4level1 = false;
    
    
    //HARD Level2
    public static boolean hlevel2 = false;
    public static boolean h2level2 = false;
    public static boolean h3level2 = false;
    public static boolean h4level2 = false;
    
    //HARD Level3
    public static boolean hlevel3 = false;
    public static boolean h2level3 = false;
    public static boolean h3level3 = false;
    public static boolean h4level3 = false;
    
    //HARD Level4
    public static boolean hlevel4 = false;
    public static boolean h2level4 = false;
    public static boolean h3level4 = false;
    public static boolean h4level4 = false;
    
    //HARD Level5
    public static boolean hlevel5 = false;
    public static boolean h2level5 = false;
    public static boolean h3level5 = false;
    public static boolean h4level5 = false;
    
    //HARD Level6
    public static boolean hlevel6 = false;
    public static boolean h2level6 = false;
    public static boolean h3level6 = false;
    public static boolean h4level6 = false;
    
    //HARD Level7
    public static boolean hlevel7 = false;
    public static boolean h2level7 = false;
    public static boolean h3level7 = false;
    public static boolean h4level7 = false;
    
    
    //EXPERT LEVELS
    //EXPERT LEVEL 1
    public static boolean elevel1 = false;
    public static boolean e2level1 = false;
    public static boolean e3level1 = false;
    public static boolean e4level1 = false;
    public static boolean e5level1 = false;
    
    //EXPERT LEVEL 2
    public static boolean elevel2 = false;
    public static boolean e2level2 = false;
    public static boolean e3level2 = false;
    public static boolean e4level2 = false;
    public static boolean e5level2 = false;
    
    //EXPERT LEVEL 3
    public static boolean elevel3 = false;
    public static boolean e2level3 = false;
    public static boolean e3level3 = false;
    public static boolean e4level3 = false;
    public static boolean e5level3 = false;
   
    //EXPERT LEVEL 4
    public static boolean elevel4 = false;
    public static boolean e2level4 = false;
    public static boolean e3level4 = false;
    public static boolean e4level4 = false;
    public static boolean e5level4 = false;
  
    //EXPERT LEVEL 5
    public static boolean elevel5 = false;
    public static boolean e2level5 = false;
    public static boolean e3level5 = false;
    public static boolean e4level5 = false;
    public static boolean e5level5 = false;
   
    //EXPERT LEVEL 6
    public static boolean elevel6 = false;
    public static boolean e2level6 = false;
    public static boolean e3level6 = false;
    public static boolean e4level6 = false;
    public static boolean e5level6 = false;
  
    //EXPERT LEVEL 7
    public static boolean elevel7 = false;
    public static boolean e2level7 = false;
    public static boolean e3level7 = false;
    public static boolean e4level7 = false;
    public static boolean e5level7 = false;
   
    //EXPERT LEVEL 8
    public static boolean elevel8 = false;
    public static boolean e2level8 = false;
    public static boolean e3level8 = false;
    public static boolean e4level8 = false;
    public static boolean e5level8 = false;
     
    //EXPERT LEVEL 9
    public static boolean elevel9 = false;
    public static boolean e2level9 = false;
    public static boolean e3level9 = false;
    public static boolean e4level9 = false;
    public static boolean e5level9 = false;
  
    //EXPERT LEVEL 10
    public static boolean elevel10 = false;
    public static boolean e2level10 = false;
    public static boolean e3level10 = false;
    public static boolean e4level10 = false;
    public static boolean e5level10= false;
    
    
    private boolean paused = false;
    private boolean gameOver = false;
    private boolean levelComplete = false;
    Rectangle2D.Float hitbox;
    
    public Playing(Game game) {
        
        super(game);
        loadq1();
        Bigloadq1();
        initClasses();
        loadchoices();
        loadhardchoices();
        loadexpertchoices();
        q1X = 10;
        bigq1X = 10;
        stopX = 370;
        
        
 
    }
     private void loadchoices() {
       choices[0] = new ChoiceA1(Game.GAME_WIDTH/2+500,(int) (190 * Game.SCALE),0,Gamestate.PLAYING);
       choices[1] = new ChoiceA1(Game.GAME_WIDTH/8,(int) (190 * Game.SCALE),1,Gamestate.PLAYING);
     
    }
    private void loadhardchoices() {
       hchoices[0] = new ChoiceHard(Game.GAME_WIDTH/2+500,(int) (190 * Game.SCALE),0,Gamestate.PLAYING);
       hchoices[1] = new ChoiceHard(Game.GAME_WIDTH/4+250,(int) (190 * Game.SCALE),1,Gamestate.PLAYING);
       hchoices[2] = new ChoiceHard(Game.GAME_WIDTH/8,(int) (190 * Game.SCALE),2,Gamestate.PLAYING);
     
    }
    private void loadexpertchoices() {
       echoices[0] = new ExpertChoices(Game.GAME_WIDTH/2+500,(int) (190 * Game.SCALE),0,Gamestate.PLAYING);
       echoices[1] = new ExpertChoices(Game.GAME_WIDTH/2+300,(int) (190 * Game.SCALE),1,Gamestate.PLAYING);
       echoices[2] = new ExpertChoices(Game.GAME_WIDTH/8+200,(int) (190 * Game.SCALE),0,Gamestate.PLAYING);
       echoices[3] = new ExpertChoices(Game.GAME_WIDTH/8,(int) (190 * Game.SCALE),1,Gamestate.PLAYING);
     
    }
   
    private void loadq1() {
        q1 = LoadSave.GetSpriteAtlas(LoadSave.QUESTION_1);
       
    }
    private void Bigloadq1() {
        bigq1 = LoadSave.GetSpriteAtlas(LoadSave.QUESTION_1);
       
    }
     private void initClasses() {
     levelManager = new LevelManager(game);
     objectManager = new ObjectManager(this);
     player = new Player(Game.GAME_WIDTH/2, 385, 92 , 94,this);
     woodtrap = new Woodtrap(Game.GAME_WIDTH/2-200, 440, 92 , 94);
     normalbird = new NormalBird(Game.GAME_WIDTH/2-200, 40, 92 , 94);
    // dragon = new Dragon(Game.GAME_WIDTH/2-200, 40, 92 , 94);
     snake = new Snake(Game.GAME_WIDTH/2-100, 385, 22 , 14);
     countdown = new Countdown(this,choices,hchoices,echoices,player);
     pauseOverlay = new PauseOverlay(this);
     gameOverOverlay = new GameOverOverlay(this);
     levelCompletedOverlay = new LevelCompletedOverlay(this);

     }
   @Override
   public void update() {

       if(!paused && !gameOver && !levelComplete){
     //  levelManager.update();
       countdown.update(PLAYING);
       //Player.currentDef = player.getArmorFromDatabase();
   /* Rectangle2D.Float playerBounds = new Rectangle2D.Float(
    (int) player.hitbox.x,
    (int) player.hitbox.y,
    (int) player.hitbox.width,
    (int) player.hitbox.height
);*/

   // if (playerBounds.intersects(choices[0].getBounds()) && countdown.isFinished()) {
     //       setLevelComplete(true);
       // }
    
  //  for (ChoiceA1 cb : choices) {
    //    cb.update(playerBounds); // Pass player's bounding box
       
    //}
    if(level4 == true || level5 == true || 
    elevel5 == true || e2level5 == true || e3level5 == true || e4level5 == true || e5level5 ==true ||
    elevel6 == true || e2level6 == true || e3level6 == true || e4level6 == true || e5level6 ==true ||  
    elevel7 == true || e2level7 == true || e3level7 == true || e4level7 == true || e5level7 ==true ||
    elevel8 == true || e2level8 == true || e3level8 == true || e4level8 == true || e5level8 ==true ||
    elevel9 == true || e2level9 == true || e3level9 == true || e4level9 == true || e5level9 ==true ||
    elevel10 == true || e2level10 == true || e3level10 == true || e4level10 == true || e5level10 ==true){
        if (bigq1X < stopX) {
            bigq1X += 1; 
        }
    }
    
    if(!level4 || !level5  || 
    !elevel5 || !e2level5 || !e3level5 || !e4level5 || !e5level5 ||
    !elevel6 || !e2level6 || !e3level6 || !e4level6 || !e5level6 ||  
    !elevel7 || !e2level7 || !e3level7 || !e4level7 || !e5level7 ||
    !elevel8 || !e2level8 || !e3level8 || !e4level8 || !e5level8 ||
    !elevel9 || !e2level9 || !e3level9 || !e4level9 || !e5level9 ||
    !elevel10 || !e2level10 || !e3level10 || !e4level10 || !e5level10){
         if (q1X < stopX) {
            q1X += 1; 
        }
    }
         if (normalbirdx < 1300 && snakex < 1300) {
            normalbirdx += 1;
            snakex +=1;// Adjust the value to control the speed of movement
         //   dragonx +=1;
        } else {
            normalbirdx = 30;
            snakex=100;// Reset position when it reaches 1300
           
        }
          levelManager.update();
        //  dragon.setX(dragonx);
          normalbird.setX(normalbirdx);
          snake.setX(snakex);
          player.update();
          objectManager.update(player);
          woodtrap.update();
          normalbird.update();
          snake.update();
       //   dragon.update();
          
              
          }else{
          
          pauseOverlay.update();
          countdown.update(null);
          levelCompletedOverlay.update();
          gameOverOverlay.update();
       }
    }
   /* @Override
   public void update() {
       
       if(!paused && !gameOver && !levelComplete){
       levelManager.update();
       countdown.update(PLAYING);
       
      
   //    long elapsedTimeInMillis = calculateElapsedTime(); 
    Rectangle playerBounds = new Rectangle(
    (int) player.hitbox.x,
    (int) player.hitbox.y,
    (int) player.hitbox.width,
    (int) player.hitbox.height
);
    
    for (ChoiceA1 cb : choices) {
        cb.update(playerBounds); // Pass player's bounding box
    }
     
         if (q1Y > stopY) {
            q1Y -= 1; // Adjust the value to control the speed of movement
        }
          objectManager.update();
          player.update();
          woodtrap.update();
         
              
          }else{
          pauseOverlay.update();
          countdown.update(null);
          levelCompletedOverlay.update();
       }
    }*/

    @Override
    public void draw(Graphics g) {
       
       levelManager.draw(g);
       countdown.draw(g);
       
       String[] currentQuestion = levelManager.getCurrentQuestion();
       if(level4 != true || level5 != true){
       g.drawImage(q1, q1X, 100,500, 150,null);
       drawWrappedTextWithBorder(g, currentQuestion[0], q1X + 20, 161, 460, 20, Color.WHITE, Color.BLACK); // Adjust position and size as needed
       }
       if(level4 == true || level5 == true || nextlevel4 == true || nextlevel4_2 == true || nextlevel5 == true || nextlevel5_2 == true || 
         elevel5 == true || e2level5 == true || e3level5 == true || e4level5 == true || e5level5 ==true ||
    elevel6 == true || e2level6 == true || e3level6 == true || e4level6 == true || e5level6 ==true ||  
    elevel7 == true || e2level7 == true || e3level7 == true || e4level7 == true || e5level7 ==true ||
    elevel8 == true || e2level8 == true || e3level8 == true || e4level8 == true || e5level8 ==true ||
    elevel9 == true || e2level9 == true || e3level9 == true || e4level9 == true || e5level9 ==true ||
    elevel10 == true || e2level10 == true || e3level10 == true || e4level10 == true || e5level10 ==true){
           g.drawImage(bigq1, bigq1X, 60,500, 250,null);
           drawWrappedTextWithBorder(g, currentQuestion[0], q1X + 20, 131, 460, 20, Color.WHITE, Color.BLACK); // Adjust position and size as needed
       }
      // drawWrappedTextWithBorder(g, currentQuestion[0], q1X + 20, 161, 460, 20, Color.WHITE, Color.BLACK); // Adjust position and size as needed
    
        player.render(g);
        if(Easylevel == true && Hardlevel == false && Expertlevel == false){
        normalbird.render(g);
        objectManager.draw(g,xLvlOffset);
       // woodtrap.render(g);
        for(ChoiceA1 cb : choices)
             cb.draw(g);
       /* if(level3 == true){
            snake.render(g);
        }*/
        }else if (Hardlevel == true && Easylevel == false && Expertlevel == false){
            objectManager.draw(g,xLvlOffset);
            for(ChoiceHard hcb : hchoices)
             hcb.draw(g);
        }else if(Expertlevel == true && Hardlevel == false && Easylevel == false){
            //dragon.render(g);
            objectManager.draw(g,xLvlOffset);
            for(ExpertChoices ecb : echoices)
             ecb.draw(g);
        }
        
        if(paused){
        g.setColor(new Color(0,0,0,150));
        g.fillRect(0, 0, Game.GAME_WIDTH, Game.GAME_WIDTH);
        pauseOverlay.draw(g);
        }else if (gameOver){
            gameOverOverlay.draw(g);}
         else if(levelComplete){
            levelCompletedOverlay.draw(g);}
    }
   
private void drawWrappedTextWithBorder(Graphics g, String text, int x, int y, int width, int lineHeight, Color textColor, Color borderColor) {
    Font font = g.getFont();
    Font biggerFont = new Font("Arial", Font.PLAIN, 20); // Adjust font and size as needed
    g.setFont(biggerFont);

    // Split the text into lines based on newline character
    String[] lines = text.split("\n");

    // Draw border and text for each line
    g.setColor(borderColor);
    for (int i = 0; i < lines.length; i++) {
        String line = lines[i];
        // Draw border
        for (int j = -3; j <= 3; j++) {
            for (int k = -3; k <= 3; k++) {
                if (j != 0 || k != 0) { // Skip drawing the border in the center
                    g.drawString(line, x + k, y + lineHeight * i + j);
                }
            }
        }
    }

    // Draw text
    g.setColor(textColor);
    for (int i = 0; i < lines.length; i++) {
        String line = lines[i];
        g.drawString(line, x, y + lineHeight * i);
    }

    g.setFont(font); // Reset font
}

    public void checkCoinTouched(Rectangle2D.Float hitbox){
        objectManager.checkObjectTouched(hitbox);
       //objectManager.checkContainerTouched(hitbox);
    }
     public void checkArmorTouched(Rectangle2D.Float hitbox){
        objectManager.checkArmorTouched(hitbox);
       //objectManager.checkContainerTouched(hitbox);
    }
     public void checkStarTouched(Rectangle2D.Float hitbox){
        objectManager.checkStarTouched(hitbox);
    }
    public void checkSpikesTouched(Player p){
        objectManager.checkSpikesTouched(p);
    }
    public void checkFireTouched(Player p){
        objectManager.checkFireTouched(p);
    }
    public void checkMetalsTouched(Player p){
        objectManager.checkMetalsTouched(p);
    }
    public void resetAll() {	
                levelComplete = false;
                gameOver = false;
		paused = false;
                bigq1X =10;
                q1X = 10;
                normalbirdx = 100;
                snakex =30;
		player.resetAll();
                levelManager.reset();
                objectManager.resetAllObjects();
                countdown = new Countdown(this,choices,hchoices,echoices,player);
                Countdown.val = 1;
                Player.TotalScore = 0;
                Player.totalCoin = 0;
              //  Player.currentDef = 0;
                
    }
    public void resetgameover(){
                countdown = new Countdown(this,choices,hchoices,echoices,player);
                levelComplete = false;
                gameOver = false;
		paused = false;
                bigq1X =10;
                q1X = 10;
                normalbirdx = 100;
                snakex =30;
		player.resetAll();
                levelManager.reset();
                objectManager.resetAllObjects();
                Countdown.val = 1;
                Player.TotalScore = 0;
                Player.totalCoin = 0;
    }
            
    public void resetSome() {	
                levelComplete = false;
                gameOver = false;
		paused = false;
                normalbirdx = 100;
                snakex =30;
		player.resetAll();
                objectManager.resetAllObjects();
                countdown = new Countdown(this,choices,hchoices,echoices,player);
                Countdown.val = 1;
                Countdown.gameOverval = 1;
                Countdown.levelCompleteval = 1;    
               // Player.TotalScore = 0;
               // Player.totalCoin = 0;
              //  Player.currentDef = 0;
                
    }
     public void tryagain() {	
                levelComplete = false;
                gameOver = false;
		paused = false;
                normalbirdx = 100;
                snakex =30;
		player.resetAll();
                objectManager.resetAllObjects();
                countdown = new Countdown(this,choices,hchoices,echoices,player);
                Countdown.val = 1;
                Countdown.gameOverval = 1;
                Countdown.levelCompleteval = 1;    
                Player.TotalScore = 0;
                Player.totalCoin = 0;
           //     Player.currentDef = 0;
    }
    public void reset() {	
                objectManager.resetAllObjects();
                countdown = new Countdown(this,choices,hchoices,echoices,player); 
    }
    public void correctChecker(){
        if(Countdown.correctAnswer == true && Countdown.correctAnswerval == 2)
                   game.getAudioPlayer().answerCorrect();
    }
    public void wrongChecker(){
        if (Countdown.wrongAnswer == true && Countdown.wrongAnswerval == 2)
                    game.getAudioPlayer().answerWrong();
    }
    public void setGameOver(boolean gameOver) {
    this.gameOver = gameOver; // Assign parameter value to class member
   // levelManager.reset();
}
    public void setPaused(boolean paused) {
    this.paused = paused; // Assign parameter value to class member
    
}
     public void setLevelComplete(boolean levelComplete) {
    this.levelComplete= levelComplete; // Assign parameter value to class member
   // levelManager.reset();
}
 /*   public void drawCoins(Graphics g, int xLvlOffset, int xOffset) {
    objectManager.drawCoins(g, xLvlOffset + xOffset);
}*/
     public void restart(){
         //EASY LEVELS
         if(Easylevel == true){
         if(level1 || nextlevel1 ||nextlevel1_2 )
             level1 = true;nextlevel1=false;nextlevel1_2=false ;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_1 );
         if(level2 || nextlevel2 || nextlevel1_2)
                 level2 = true;nextlevel2=false;nextlevel2_2=false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_1 );
         if(level3 || nextlevel3 || nextlevel3_2)
                 level3 = true;nextlevel3=false;nextlevel3_2=false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_1 );
         if(level4 || nextlevel4 || nextlevel4_2)
                 level4 = true;nextlevel4=false;nextlevel4_2=false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_1 );
         if(level5 || nextlevel5 || nextlevel5_2)
                 level5 = true;nextlevel5=false;nextlevel5_2=false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_1 );
         }
         //HARD LEVELS
         if(Hardlevel == true){
         if(hlevel1 || h2level1 || h3level1 || h4level1)
                hlevel1 = true; h2level1 = false; h3level1 = false; h4level1 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2 );
         if(hlevel2 || h2level2 || h3level2 || h4level2)
                hlevel2 = true; h2level2 = false; h3level2 = false; h4level2 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2 );
         if(hlevel3 || h2level3 || h3level3 || h4level3)
                hlevel3 = true; h2level3 = false; h3level3 = false; h4level3 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2 );
         if(hlevel4 || h2level4 || h3level4 || h4level4)
                hlevel4 = true; h2level4 = false; h3level4 = false; h4level4 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2 );
         if(hlevel5 || h2level5 || h3level5 || h4level5)
                hlevel5 = true; h2level5 = false; h3level5 = false; h4level5 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2 );
         if(hlevel6 || h2level6 || h3level6 || h4level6)
                hlevel6 = true; h2level6 = false; h3level6 = false; h4level6 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2 );
         if(hlevel7 || h2level7 || h3level7 || h4level7)
                hlevel7 = true; h2level7 = false; h3level7 = false; h4level7 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2 );
         }
        //EXPERT LEVELS
        if(Expertlevel == true){
         if(elevel1 || e2level1 || e3level1 || e4level1 || e5level1)
             elevel1 = true; e2level1 = false; e3level1 = false; e4level1 = false; e5level1 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3 );
         if(elevel2 || e2level2 || e3level2 || e4level2 || e5level2)
             elevel2 = true; e2level2 = false; e3level2 = false; e4level2 = false; e5level2 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3 );
         if(elevel3 || e2level3 || e3level3 || e4level3 || e5level3)
             elevel3 = true; e2level3 = false; e3level3 = false; e4level3 = false; e5level3 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3 );
         if(elevel4 || e2level4 || e3level4 || e4level4 || e5level4)
             elevel4 = true; e2level4 = false; e3level4 = false; e4level4 = false; e5level4 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3 );
         if(elevel5 || e2level5 || e3level5 || e4level5 || e5level5)
             elevel5 = true; e2level5 = false; e3level5 = false; e4level5 = false; e5level5 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3 );
         if(elevel6 || e2level6 || e3level6 || e4level6 || e5level6)
             elevel6 = true; e2level6 = false; e3level6 = false; e4level6 = false; e5level6 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3 );
         if(elevel7 || e2level7 || e3level7 || e4level7 || e5level7)
             elevel7 = true; e2level7 = false; e3level7 = false; e4level7 = false; e5level7 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3 );
         if(elevel8 || e2level8 || e3level8 || e4level8 || e5level8)
             elevel8 = true; e2level8 = false; e3level8 = false; e4level8 = false; e5level8 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3 );
         if(elevel9 || e2level9 || e3level9 || e4level9 || e5level9)
             elevel9 = true; e2level9 = false; e3level9 = false; e4level9 = false; e5level9 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3 );
         if(elevel10 || e2level10 || e3level10 || e4level10 || e5level10)
             elevel10 = true; e2level10 = false; e3level10 = false; e4level10 = false; e5level10 = false;game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3 );
        }
     }

    @Override
    public void mouseClicked(MouseEvent e) {
       
    }
    public void mouseDragged(MouseEvent e){
      if(!gameOver)  
        if(paused)
            pauseOverlay.mouseDragged(e);
    }
    @Override
    public void mousePressed(MouseEvent e) {
       if(!gameOver){
      /*  for(ChoiceA1 cb : choices){
          if(isIn(e,cb)){
               cb.setMousePressed(true);
               break;
           }
        }
        /for(Trap1 tb : trap1){
          if(isIn(e,tb)){
               tb.setMousePressed(true);
               break;
           }
        }*/
      if(paused)
          pauseOverlay.mousePressed(e);
     else if(levelComplete)
          levelCompletedOverlay.mousePressed(e);}
       else if(gameOver)
          gameOverOverlay.mousePressed(e);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
     /*for(ChoiceA1 cb : choices){
           if(isIn(e,cb)){
               if(cb.isMousePressed())
                   cb.applyGamestate();
               break;
           }
       }
        resetChoices();
        for(Trap1 tb : trap1){
           if(isIn(e,tb)){
               if(tb.isMousePressed())
                   tb.applyGamestate();
               break;
           }
       }
        resetTraps();*/
     if(!gameOver){
        if(paused)
          pauseOverlay.mouseReleased(e);
        else if(levelComplete)
            levelCompletedOverlay.mouseReleased(e);}
     else if(gameOver)
            gameOverOverlay.mouseReleased(e);
    }
   


    @Override
    public void mouseMoved(MouseEvent e) {
        if(!gameOver){
       /* for(ChoiceA1 cb : choices)
     cb.setMouseOver(false);
         for(ChoiceA1 cb : choices)
           if(isIn(e,cb)){
               cb.setMouseOver(true);
               break;
           }
          for(Trap1 tb : trap1)
     tb.setMouseOver(false);
         for(Trap1 tb : trap1)
           if(isIn(e,tb)){
               tb.setMouseOver(true);
               break;
           }*/
       if(paused)
          pauseOverlay.mouseMoved(e);
      else if(levelComplete)
           levelCompletedOverlay.mouseMoved(e);}
      else if(gameOver)
           gameOverOverlay.mouseMoved(e);
    }

    @Override
    public void keyPressed(KeyEvent e) {
         if(gameOver)
           gameOverOverlay.keyPressed(e);
         
               else
       switch(e.getKeyCode()){
          // case KeyEvent.VK_W:
            //              gamePanel.getGame().getPlayer().setUp(true);
              // break;
           case KeyEvent.VK_A:    
               case KeyEvent.VK_LEFT:
                          player.setLeft(true);
               break;
       //    case KeyEvent.VK_S:
         //                 player.setDown(true);
           //    break;
           case KeyEvent.VK_D:
               case KeyEvent.VK_RIGHT:
                          player.setRight(true);
              
                          break;
                          
           case KeyEvent.VK_ESCAPE:
               paused = !paused;
                          break;
           case KeyEvent.VK_Q:
               gameOver = !gameOver;
               break;
           case KeyEvent.VK_C:
               levelComplete =! levelComplete;
               
         break;
       }
    }

    @Override
    public void keyReleased(KeyEvent e) {
         if(!gameOver)
          
       switch(e.getKeyCode()){
        //   case KeyEvent.VK_W:
          //                gamePanel.getGame().getPlayer().setUp(false);
            //   break;
           case KeyEvent.VK_A:    
               case KeyEvent.VK_LEFT:
                          player.setLeft(false);
               break;
          // case KeyEvent.VK_S:
            //              player.setDown(false);
              // break;
           case KeyEvent.VK_D:
               case KeyEvent.VK_RIGHT:
                          player.setRight(false);
               break;
       }
    }
    public void unpauseGame(){
        paused = false;
    }
       public void windowFocusLost(){
        player.resetDirBooleans();
    }
    public Player getPlayer(){
        return player;
    }

    private void resetChoices() {
         for(ChoiceA1 cb : choices){
             cb.resetBools();
         }

    }

    public ObjectManager getObjectManager(){
    return objectManager;
    }
    public ChoiceA1 getFirstChoice() {
    if (choices.length > 0) {
        return choices[0];
    } else {
        return null; 
    }
}
    }




