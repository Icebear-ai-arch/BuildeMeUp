
package utilz;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import build.me.up.group.project.Game;

public class LoadSave {
    
    public static final String PLAYER_ATLAS = "character_p.png";
    //public static final String PLAYER_ATLAS = "character_sample.png";
    public static final String EASYLEVEL_ATLAS = "forestsprite.png";
    public static final String HARDLEVEL_ATLAS = "hardbg.png";
    public static final String EXPERTLEVEL_ATLAS = "expert_level_atlas.png";
   // public static final String LEVEL_ONE_DATA = "level_one_data.png";
    public static final String MENU_BUTTONS = "START_BT.png";
    public static final String MENU_BACKGROUND = "BG.png";
    public static final String QUESTION_1 = "scroll.png";
    public static final String ARMOR = "armor.png";
    //CHOICES
    public static final String Q1_C = "choices_bg.png";
    public static final String HARD_C = "hardchoices.png";
    public static final String EXPERT_C = "expertchoices.png";
    
    
    public static final String L1 = "L1.png";
    public static final String L2 = "L2.png";
    public static final String L3 = "L3.png";
    
    public static final String TRAP1 = "forest_trap1.png";
    public static final String PAUSE_BACKGROUND = "pause_menu.png";
    public static final String SOUND_BUTTONS = "sound_button.png";
    public static final String URM_BUTTONS = "urm_buttons.png";
    public static final String UI_BUTTONS = "LEADERBOARDbt.png";
    public static final String BB_BUTTONS = "BBbuutons.png";
    public static final String L_BUTTONS = "lbuttons.png";
    public static final String VOLUME_BUTTONS = "volume_buttons.png";
    public static final String NUMBER_CD = "number_countdown.png";
    public static final String DF_BG = "difficulty_bg.png";
    public static final String DF_BT = "difficulty_bt.png";
    public static final String EASY_LVL = "EASY.png";
    public static final String EASY_BT = "easy_button.png";
    public static final String HARD_LVL = "HARD.png";
    public static final String HARD_BT = "hard_bt.png";
    public static final String MENU_START = "menu_startbg.png";
    public static final String MUNUSTART_BT = "menu_startbt.png";
    public static final String EXPERT_LVL = "EXPERT.png";
    public static final String EXPERT_BT = "expert_bt.png";
    public static final String WOOD_TRAP = "wood_trap.png";
    public static final String SIGNUP_BG = "SIGNUP_BG.png";
    public static final String LOGIN_BG = "LOGIN_BG.png";
    public static final String LEADERBOARD_BG = "lb7.png";
    public static final String GAMEOVERSCREEN = "gameover.png";
    public static final String EXIT_BACKGROUND = "exit_bg.png";
    public static final String PROFILE_BG = "Profile.png";
    public static final String EXIT_BUTTONS= "2.png";
    public static final String EXIT_START = "start_exit.png";
    public static final String SHOP = "1.png";
    public static final String HELP = "Help.png";
    public static final String ABOUT = "AboutUs.png";
    //Traps
    public static final String WOODSP = "woodsp.png";
    public static final String METALSP = "metalsp.png";
    public static final String FIRETRAP = "firetrap.png";
    //UI
    public static final String STATUS_BAR = "health_power_bar.png";
   // public static final String COIN_ATLAS = "coin_gold.png";
    public static final String COMPLETED_IMG = "levelcomplete.png";
    public static final String COIN_ATLAS = "coins.png";
    public static final String STAR_ATLAS = "star.png";
    public static final String BOOTS_ATLAS = "bootssprite.png";
    public static final String CONTAINER_ATLAS = "objects_sprites.png";
    public static final String NORMAL_BIRD = "bird.png";
    public static final String DRAGON = "dragon.png";
    public static final String PORTALS = "portals_sprite.png";
    public static final String SNAKE = "snake_idle.png";
    public static final String OPTIONS_MENU = "options_background.png";
    public static final String GAMEOVER_BUTTONS = "gameover_BT.png"; 
    //Chapters HARD
    public static final String CHAP1= "ch1.png";
    public static final String CHAP2= "ch2.png";
    public static final String CHAP3 ="ch3.png";
    public static final String CHAP4= "ch4.png";
    public static final String CHAP5= "ch5.png";
    public static final String CHAP6= "ch6.png";
    public static final String CHAP7= "ch7.png";
    public static final String CHAP8= "ch8.png";
    public static final String NB_BUTTON = "nb_buttons.png";
    
    //Chapters EXPERT
   
    
    public static BufferedImage GetSpriteAtlas(String fileName){
    BufferedImage img = null;
    InputStream is = LoadSave.class.getResourceAsStream("/" + fileName);
     
        try {
         img = ImageIO.read(is);
                  
        } catch (IOException e) {
           e.printStackTrace();
        }finally{
            try{
                is.close();
            }catch (IOException e){
             e.printStackTrace();
            }
        }
        return img;
    }
  /*  public static int[][] GetLevelData(){
        int[][] lvlData = new int[Game.TILES_IN_HEIGHT][Game.TILES_IN_WIDTH];
        BufferedImage img = GetSpriteAtlas(LEVEL_ONE_DATA);
        
        for(int j = 0; j < img.getHeight(); j++)
            for (int i = 0; i < img.getWidth(); i++){
        Color color = new Color(img.getRGB(i, j));
        int value = color.getRed();
        if (value >= 48)
            value = 0;
        lvlData[j][i] = value;
    }
        return lvlData;
}*/
}