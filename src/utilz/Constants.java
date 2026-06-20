
package utilz;

import build.me.up.group.project.Game;

public class Constants {
    public static final int ANI_SPEED =25;
    
    public static class ObjectConstant{
        public static final int GOLD_COIN = 0;
        public static final int HEART_COIN = 1;
        
        public static final int GREEN_PORTAL = 4;
        public static final int PURPLE_PORTAL = 5;
        public static final int BLUE_PORTAL = 6;
        public static final int RED_PORTAL = 7;
        
        //public static final int STAR_COIN =2;
        
        public static final int BARREL = 2;
        public static final int BOX = 3;
        public static final int SPIKE = 8;
        public static final int SPIKE1 = 9;
        public static final int STAR = 10;
        public static final int STAR1 = 11;
        public static final int ARMOR = 12; 
        public static final int HEART = 13;
        public static final int WOODSP = 14;
        public static final int WOODSP1 = 15;
        public static final int METALSP = 16;
        public static final int METALSP1 = 17;
        public static final int FIRETRAP = 18;
        
        public static final int GOLD_COIN_VALUE = 15;
        public static final int HEART_COIN_VALUE = 10;
        public static final int ARMOR_VALUE = 20;
        public static final int HEART_VALUE = 20;
        public static final int STAR_VALUE = 50;
        public static final int PORTAL_VALUE = 10;
        public static final float SPIKE_VALUE = -0.7f;
        public static final float FIRE_VALUE = -0.8f;
        public static final int CORRECT_ANSWER=100;
        
        public static final int CONTAINER_WIDTH_DEFAULT = 40;
        public static final int CONTAINER_HEIGHT_DEFAULT = 30;
        public static final int CONTAINER_WIDTH = (int)(Game.SCALE * CONTAINER_WIDTH_DEFAULT);
        public static final int CONTAINER_HEIGHT = (int)(Game.SCALE * CONTAINER_HEIGHT_DEFAULT);
        
     //   public static final int COIN_WIDTH_DEFAULT = (int) 72.3;
     //   public static final int COIN_HEIGHT_DEFAULT = (int) 128.666666667;
        public static final int COIN_WIDTH_DEFAULT = (int) 52.7;
        public static final int COIN_HEIGHT_DEFAULT = (int) 53.5;
        public static final int COIN_WIDTH = (int)(Game.SCALE * CONTAINER_WIDTH_DEFAULT);
        public static final int COIN_HEIGHT = (int)(Game.SCALE * CONTAINER_HEIGHT_DEFAULT);
        
        public static final int PORTAL_WIDTH_DEFAULT = (int) 118.625;
        public static final int PORTAL_HEIGHT_DEFAULT = (int) 124.5;
        public static final int PORTAL_WIDTH = (int)(Game.SCALE * PORTAL_WIDTH_DEFAULT);
        public static final int PORTAL_HEIGHT = (int)(Game.SCALE * PORTAL_HEIGHT_DEFAULT);
        
        public static final int SPIKE_WIDTH_DEFAULT = (int) 53.9;
        public static final int SPIKE_HEIGHT_DEFAULT = 154;
        public static final int SPIKE_WIDTH = (int)(Game.SCALE * SPIKE_WIDTH_DEFAULT)-50;
        public static final int SPIKE_HEIGHT = (int)(Game.SCALE * SPIKE_HEIGHT_DEFAULT)-180;
        
        public static final int STAR_WIDTH_DEFAULT = 133;
        public static final int STAR_HEIGHT_DEFAULT = 116;
        public static final int STAR_WIDTH = (int)(Game.SCALE * CONTAINER_WIDTH_DEFAULT);
        public static final int STAR_HEIGHT = (int)(Game.SCALE * CONTAINER_HEIGHT_DEFAULT);
        
        public static final int ARMOR_WIDTH_DEFAULT = (int) 103.444444444;
        public static final int ARMOR_HEIGHT_DEFAULT = (int) 98.5;
        public static final int ARMOR_WIDTH = (int)(Game.SCALE * CONTAINER_WIDTH_DEFAULT);
        public static final int ARMOR_HEIGHT = (int)(Game.SCALE * CONTAINER_HEIGHT_DEFAULT);
        
        public static final int WOODSP_WIDTH_DEFAULT = (int) 132.5;
        public static final int WOODSP_HEIGHT_DEFAULT = (int) 244.5;
        public static final int WOODSP_WIDTH = (int)(Game.SCALE * WOODSP_WIDTH_DEFAULT)-230;
        public static final int WOODSP_HEIGHT = (int)(Game.SCALE * WOODSP_HEIGHT_DEFAULT)-305;
        
        public static final int METALSP_WIDTH_DEFAULT = (int) 179;
        public static final int METALSP_HEIGHT_DEFAULT = (int) 151.5;
        public static final int METALSP_WIDTH = (int)(Game.SCALE * METALSP_WIDTH_DEFAULT);
        public static final int METALSP_HEIGHT = (int)(Game.SCALE * METALSP_HEIGHT_DEFAULT);
       
        public static final int FIRETRAP_WIDTH_DEFAULT = (int) 112.125;
        public static final int FIRETRAP_HEIGHT_DEFAULT = (int) 108.5;
        public static final int FIRETRAP_WIDTH = (int)(Game.SCALE * FIRETRAP_WIDTH_DEFAULT)-50;
        public static final int FIRETRAP_HEIGHT = (int)(Game.SCALE * FIRETRAP_HEIGHT_DEFAULT)-50;
        
        public static int GetSpriteAmount(int object_type){
            switch(object_type){
                case GOLD_COIN:
                case HEART_COIN:
                    return 10;
                case BARREL:
                case BOX:
                case GREEN_PORTAL:
                case PURPLE_PORTAL:
                case BLUE_PORTAL:
                case RED_PORTAL:
                case FIRETRAP:        
                    return 8;
                case SPIKE:
                    return 14;
                case STAR:
                case STAR1:
                case ARMOR:
                case HEART:
                    
                    return 9;
                case WOODSP:
                    return 2;
                case METALSP:
                    return 2;
                    
            }
            return 1;
        }
    }
            
    
    public static class UI{
        public static class Buttons{
            public static final int B_WIDTH_DEFAULT = 266;
                    //107;
            //play_bt = 180
            public static final int B_HEIGHT_DEFAULT = 104;
                    //55;
            //play_bt = 80
            public static final int B_WIDTH = (int)(B_WIDTH_DEFAULT * Game.SCALE)/2;
            public static final int B_HEIGHT = (int)(B_HEIGHT_DEFAULT * Game.SCALE)/2;
        }
         public static class MSButtons{
            public static final int B_WIDTH_DEFAULT = 161;
            public static final int B_HEIGHT_DEFAULT = 26;
            public static final int B_WIDTH = (int)(B_WIDTH_DEFAULT * Game.SCALE)/2;
            public static final int B_HEIGHT = (int)(B_HEIGHT_DEFAULT * Game.SCALE)/2;
        }
        public static class DFButtons{
            public static final int B_WIDTH_DEFAULT = 227;
            public static final int B_HEIGHT_DEFAULT = 135;
            public static final int B_WIDTH = (int)(B_WIDTH_DEFAULT * Game.SCALE)/2;
            public static final int B_HEIGHT = (int)(B_HEIGHT_DEFAULT * Game.SCALE)/2;
        }
        public static class XPButtons{
            public static final float B_WIDTH_DEFAULT = (float) 63.5;
            public static final int B_HEIGHT_DEFAULT = 63;
            public static final int B_WIDTH = (int)(B_WIDTH_DEFAULT * Game.SCALE)/2;
            public static final int B_HEIGHT = (int)(B_HEIGHT_DEFAULT * Game.SCALE)/2;
        }
         public static class EasyButtons{
            public static final int B_WIDTH_DEFAULT = 40;
            public static final int B_HEIGHT_DEFAULT = 40;
            public static final int B_WIDTH = (int)(B_WIDTH_DEFAULT * Game.SCALE)/2;
            public static final int B_HEIGHT = (int)(B_HEIGHT_DEFAULT * Game.SCALE)/2;
        }
        public static class PauseButtons{
            public static final int SOUND_SIZE_DEFAULT = 42;
            public static final int SOUND_SIZE = (int)(SOUND_SIZE_DEFAULT * Game.SCALE);     
        }
        
        public static class URMButton{
            public static final int URM_DEFAULT_SIZE = 56;
            public static final int URM_SIZE = (int)(URM_DEFAULT_SIZE * Game.SCALE);
        }
        
        public static class ExitButton{
            public static final int EXIT_DEFAULT_WIDTH = (int) 299.333333333;
            public static final int EXIT_DEFAULT_HEIGHT = 207;
            public static final int EXIT_WIDTH = (int)(EXIT_DEFAULT_WIDTH * Game.SCALE)-100;
            public static final int EXIT_HEIGHT = (int)(EXIT_DEFAULT_HEIGHT * Game.SCALE)-100;
        }
        public static class UIButton{
            public static final int UI_DEFAULT_WIDTH = (int) 299.333333333;
            public static final int UI_DEFAULT_HEIGHT = 207;
            public static final int UI_WIDTH = (int)(UI_DEFAULT_WIDTH * Game.SCALE)-200;
            public static final int UI_HEIGHT = (int)(UI_DEFAULT_HEIGHT * Game.SCALE)-200;
        }
        public static class BBButton{
            public static final int BB_DEFAULT_WIDTH = (int) 200.666666667;
            public static final int BB_DEFAULT_HEIGHT = 104;
            public static final int BB_WIDTH = (int)(BB_DEFAULT_WIDTH * Game.SCALE);
            public static final int BB_HEIGHT = (int)(BB_DEFAULT_HEIGHT * Game.SCALE);
        }
         public static class LButton{
            public static final int L_DEFAULT_WIDTH = (int) 200.666666667;
            public static final int L_DEFAULT_HEIGHT = 104;
            public static final int L_WIDTH = (int)(L_DEFAULT_WIDTH * Game.SCALE);
            public static final int L_HEIGHT = (int)(L_DEFAULT_HEIGHT * Game.SCALE);
        }
        public static class GameOverButtons{
            public static final int GOB_DEFAULT_WIDTH = 278;
            public static final int GOB_DEFAULT_HEIGHT = (int) 56.3333333333;
            public static final int GOB_WIDTH = (int)(GOB_DEFAULT_WIDTH * Game.SCALE)-200;
            public static final int GOB_HEIGHT = (int)(GOB_DEFAULT_HEIGHT * Game.SCALE)-200;
        }
        public static class VolumeButtons{
            public static final int VOLUME_DEFAULT_WIDTH = 28;
            public static final int VOLUME_DEFAULT_HEIGHT = 44;
            public static final int SLIDER_DEFAULT_WIDTH = 215;
            
            public static final int VOLUME_WIDTH = (int)(VOLUME_DEFAULT_WIDTH * Game.SCALE);
            public static final int VOLUME_HEIGHT = (int)(VOLUME_DEFAULT_HEIGHT * Game.SCALE);
            public static final int SLIDER_WIDTH = (int)(SLIDER_DEFAULT_WIDTH * Game.SCALE);
            
        }
        public static class NBButtons{
            public static final int NB_WIDTH_DEFAULT = (int) 105.666666667;
            public static final int NB_HEIGHT_DEFAULT = (int) 105.666666667;
            public static final int NB_WIDTH = (int)(NB_WIDTH_DEFAULT * Game.SCALE)/2;
            public static final int NB_HEIGHT = (int)(NB_HEIGHT_DEFAULT * Game.SCALE)/2;
        }

    }
    
    public static class Directions{
       public static final int LEFT = 0;
       public static final int UP = 1;
       public static final int RIGHT = 2;
       public static final int DOWN = 3;
 
}
    
    public static class PlayerConstants{
        public static final int IDLE = 0;
        public static final int WALKRIGHT = 3;
        public static final int WALKLEFT = 5;
       // public static final int RUNNING = 2;
      //  public static final int JUMP = 3;
       // public static final int HIT = 4;
       // public static final int ATTACK_1 = 4;
       // public static final int ATTACK_2 = 6;
       // public static final int ATTACK_3 = 7;
        //public static final int SHIELD = 8;
        //public static final int HURT = 9;
        //public static final int DEAD = 10;
        
        public static int GetSpriteAmount(int player_action){
            switch(player_action){
                case WALKRIGHT:
                case WALKLEFT:
               // case RUNNING:
                //case JUMP:
                    return 9;
                case IDLE:
               // case ATTACK_1:
                    return 12;
                default:
                    return 1;
            }
         
        }
     
        
    }
    public static class NormalBirdConstants
    {
        public static final int IDLE = 0;
         public static int GetSpriteTrapAmount(int bird_action){
            switch(bird_action){
               
                case IDLE:
               // case ATTACK_1:
                    return 8;
                default:
                    return 0;
            }
         
    } }
    public static class TrapConstants
    {
        public static final int IDLE = 0;
         public static int GetSpriteTrapAmount(int trap_action){
            switch(trap_action){
               
                case IDLE:
               // case ATTACK_1:
                    return 13;
                default:
                    return 0;
            }
         
    }
}
}
