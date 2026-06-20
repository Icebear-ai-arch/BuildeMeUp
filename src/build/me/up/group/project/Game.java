
package build.me.up.group.project;

import audio.AudioPlayer;
import gamestates.About;
import gamestates.CH1;
import gamestates.CH2;
import gamestates.CH3;
import gamestates.CH4;
import gamestates.CH5;
import gamestates.CH6;
import gamestates.CH7;
import gamestates.CH8;
import gamestates.Gamestate;
import gamestates.Menu;
import gamestates.Playing;
import gamestates.Difficulty;
import gamestates.ELeaderboard;
import gamestates.EasyLevel;
import gamestates.Exit;
import gamestates.ExitStart;
import gamestates.HardLevel;
import gamestates.ExpertLevel;
import gamestates.GameOptions;
import gamestates.HLeaderboard;
import gamestates.Help;
import gamestates.Leaderboard;
import gamestates.Login;
import gamestates.MenuStart;
import gamestates.Profile;
import gamestates.Shop;
import gamestates.SignUp;
import java.awt.Graphics;
import javax.swing.JLabel;
import javax.swing.JPanel;
import ui.AudioOptions;


public class Game implements Runnable {
    
    private GameWindow gameWindow;
    private GamePanel gamePanel;
    private Thread gameThread;
    private final int FPS_SET = 120;
    private final int UPS_SET = 200;
    
    private MenuStart menustart;
    private Login login;
    private SignUp signup;
    private Playing playing;
    private Help help;
    private About about;
    private Menu menu;
    private GameOptions gameOptions;
    private AudioOptions audioOptions;
    private AudioPlayer audioPlayer;
    private Leaderboard leaderboard;
    private HLeaderboard hleaderboard;
    private ELeaderboard eleaderboard;
    private Profile profile;
    private Shop shop;
    private Difficulty difficulty;
    private CH1 ch1;
    private CH2 ch2;
    private CH3 ch3;
    private CH4 ch4;
    private CH5 ch5;
    private CH6 ch6;
    private CH7 ch7;
    private CH8 ch8;
    private EasyLevel easylevel;
    private HardLevel hardlevel;
    private ExpertLevel expertlevel;
    private Exit exit;
    private ExitStart exitstart;
    public final static int TILE_DEFAULT_SIZE = 32;
    public final static float SCALE = 1.5f;
    public final static int TILES_IN_WIDTH = 26;
    public final static int TILES_IN_HEIGHT = 14;
    public final static int TILES_SIZE = (int)(TILE_DEFAULT_SIZE * SCALE);
    public final static int GAME_WIDTH = TILES_SIZE * TILES_IN_WIDTH;
    public final static int GAME_HEIGHT = TILES_SIZE * TILES_IN_HEIGHT;
    
    
    public Game(){
    gamePanel = new GamePanel(this);

    // Initialize other components
    initClasses();
    
    // Create the game window
    gameWindow = new GameWindow(gamePanel);

    // Request focus for gamePanel
    gamePanel.requestFocus();

    // Start the game loop
    startGameLoop();
     
    }
      private void initClasses() {
      audioOptions = new AudioOptions(this);
      audioPlayer = new AudioPlayer();
      menustart = new MenuStart(this);
      login = new Login(this);
      help = new Help(this);
      about = new About(this);
      menu = new Menu(this);
      profile = new Profile(this);
      gameOptions = new GameOptions(this);
      leaderboard = new Leaderboard(this);
      hleaderboard = new HLeaderboard(this);
      eleaderboard = new ELeaderboard(this);
      shop = new Shop(this);
      playing = new Playing(this);
      difficulty = new Difficulty(this);
      ch1 = new CH1(this);
      ch2 = new CH2(this);
      ch3 = new CH3(this);
      ch4 = new CH4(this);
      ch5 = new CH5(this);
      ch6 = new CH6(this);
      ch7 = new CH7(this);
      ch8 = new CH8(this);
      easylevel = new EasyLevel(this);
      hardlevel = new HardLevel(this);
      expertlevel = new ExpertLevel(this);
      exit = new Exit(this);
      exitstart = new ExitStart(this);
    }
private void startGameLoop(){
    gameThread = new Thread(this);
    gameThread.start();
}
        
    public void update(){
 
        
        switch(Gamestate.state){
            case MENUSTART:
                menustart.update();
                break;
            case LOGIN:   
                break;
            case SIGNUP:   
                break;
            case MENU:
               menu.update();
              // playing.resetPlayerPosition();
                break;
            case HELPSTART:
                help.update();
                break;
            case ABOUT:
                about.update();
                break;
            case LEADERBOARD:
                leaderboard.update();
                break;
            case PROFILE:
                profile.update();
                break;
            case HLEADERBOARD:
                hleaderboard.update();
                break;
            case ELEADERBOARD:
                eleaderboard.update();
                break;
            case DIFFICULTY:
                difficulty.update();
                break;
            case CH1:
                ch1.update();
                break;
            case CH2:
                ch2.update();
                break;
            case CH3:
                ch3.update();
                break;
            case CH4:
                ch4.update();
                break;
            case CH5:
                ch5.update();
                break;
             case CH6:
                ch6.update();
                break;
            case CH7:
                ch7.update();
                break;
            case CH8:
                ch8.update();
                break;
            case EASYLEVELS:
                easylevel.update();
                break;
            case HARDLEVELS:
                hardlevel.update();
                break;
            case EXPERTLEVELS:
                expertlevel.update();
                break;
            case PLAYING:
                playing.update();
                break;
            case OPTIONS:
                gameOptions.update();
                break;
            case SHOP:
                shop.update();
                break;
            case EXIT:
                exit.update();
                break;
            case EXITSTART:
                exitstart.update();
                break;
            default:
                System.exit(0);
                break;
        }
    }
    public void render(Graphics g){
        switch(Gamestate.state){
            case MENUSTART:
                menustart.draw(g);
                break;
            case LOGIN:             
                break;
            case SIGNUP:   
                break;
            case MENU:
                menu.draw(g);
                break;
            case HELPSTART:
                help.draw(g);
                break;  
            case ABOUT:
                about.draw(g);
                break;
            case LEADERBOARD:
                leaderboard.draw(g);
                break;
            case PROFILE:
                profile.draw(g);
                break;
            case HLEADERBOARD:
                hleaderboard.draw(g);
                break;
            case ELEADERBOARD:
                eleaderboard.draw(g);
                break;
            case DIFFICULTY:
                difficulty.draw(g);
                break;
            case CH1:
                ch1.draw(g);
                break;
            case CH2:
                ch2.draw(g);
                break;
            case CH3:
                ch3.draw(g);
                break;
            case CH4:
                ch4.draw(g);
                break;
            case CH5:
                ch5.draw(g);
                break;
            case CH6:
                ch6.draw(g);
                break;
            case CH7:
                ch7.draw(g);
                break;
            case CH8:
                ch8.draw(g);
                break;
            case EASYLEVELS:
                easylevel.draw(g);
                break;
            case HARDLEVELS:
                hardlevel.draw(g);
                break;
            case EXPERTLEVELS:
                expertlevel.draw(g);
                break;
            case PLAYING:
                playing.draw(g);
                break;
            case OPTIONS:
                gameOptions.draw(g);
                break;
            case SHOP:
                shop.draw(g);
                break;
            case EXIT:
                exit.draw(g);
                break;
            case EXITSTART:
                exitstart.draw(g);
                break;
            default:
             
                break;
        }
        
    }
    
    @Override
    public void run() {
       
        double timePerFrame = 1000000000.0/FPS_SET;
        double timePerUpdate = 1000000000.0/UPS_SET;
      
        long previousTime = System.nanoTime();
        
        int frames = 0;
        int updates = 0;
        long lastCheck = System.currentTimeMillis();
        
        double deltaU = 0;
        double deltaF = 0;
        while(true){
           
            long currentTime = System.nanoTime();
            
            deltaU += (currentTime - previousTime) / timePerUpdate;
            deltaF += (currentTime - previousTime) / timePerFrame;
            previousTime = currentTime;
            if(deltaU >= 1){
                update();
                updates ++;
                deltaU--;
            }
            
            if (deltaF >= 1){
                gamePanel.repaint();
                frames++;
                deltaF--;
            }

            
             
        if(System.currentTimeMillis() - lastCheck >= 1000){
            lastCheck = System.currentTimeMillis();
            System.out.println("FPS:" + frames + " | UPS:" + updates);
            frames = 0;
            updates = 0;
        }
            
            
        }
    }
    public void windowFocusLost(){
       if(Gamestate.state == Gamestate.PLAYING)
           playing.getPlayer().resetDirBooleans();
    }
   public Difficulty getDifficulty(){
       return difficulty;
   }
   public Help getHelp(){
       return help;
   }
   public About getAbout(){
       return about;
   }
   public Leaderboard getLeaderboard(){
       return leaderboard;
   }
   public HLeaderboard getHLeaderboard(){
       return hleaderboard;
   }
   public ELeaderboard getELeaderboard(){
       return eleaderboard;
   }
   public Profile getProfile(){
       return profile;
   }
   public Shop getShop(){
       return shop;
   }
   public CH1 getCH1(){
       return ch1;
   }
   public CH2 getCH2(){
       return ch2;
   }
   public CH3 getCH3(){
       return ch3;
   }
   public CH4 getCH4(){
       return ch4;
   }
   public CH5 getCH5(){
       return ch5;
   }
   public CH6 getCH6(){
       return ch6;
   }
   public CH7 getCH7(){
       return ch7;
   }
   public CH8 getCH8(){
       return ch8;
   }
    public EasyLevel getEasyLevel(){
       return easylevel;
   }
    public HardLevel getHardLevel(){
       return hardlevel;
   }
     public ExpertLevel getExpertLevel(){
       return expertlevel;
   }
   public Menu getMenu(){
       return menu;
   }
   public MenuStart getMenuStart(){
       return menustart;
   }
   public Login getLogin(){
       return login;
   }
   public Playing getPlaying(){
       return playing;
   }
   public AudioOptions getAudioOptions(){
       return audioOptions;
   }
   public GameOptions getGameOptions(){
       return gameOptions;
   }
   public AudioPlayer getAudioPlayer(){
       return audioPlayer;
   }
    public Exit getExit(){
       return exit;
   }
    public ExitStart getExitStart(){
        return exitstart;
    }
     public GamePanel getGamePanel() {
        return gamePanel;
    }

}
