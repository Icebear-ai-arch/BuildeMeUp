
package traps;

import build.me.up.group.project.Game;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
//import java.io.IOException;
//import java.io.InputStream;
//import javax.imageio.ImageIO;
import static utilz.Constants.TrapConstants.*;
//import static utilz.Constants.Directions.*;
import utilz.LoadSave;

public class Woodtrap extends TRAP_E {
    private int aniTick, aniIndex, aniSpeed = 40;
    private int trapAction = IDLE;
    private int playerDir = -1;
    private boolean movingright  = false, movingleft = false; //attacking = false;
    private BufferedImage[][] animations;
    private boolean left, up, right, down;
    private float playerSpeed = 1.0f * Game.SCALE;
    private float width = 30, height = 50;
    private float xDrawOffset = 17 * Game.SCALE;
    private float yDrawOffset = 1 * Game.SCALE;
    
    public Rectangle getBounds() {
        return new Rectangle((int) hitbox.x, (int) hitbox.y, (int) width, (int) height);
    }
    public Woodtrap(float x, float y, int width, int height){
        super(x, y, width, height);
        loadAnimations();
        initHitbox(x,y,30*Game.SCALE,60*Game.SCALE);
                
    }
    
    public void update(){
      //     updatePos();
           updateAnimationTick();
           setAnimation();
           
    }
    public void render(Graphics g){
         g.drawImage(animations[trapAction][aniIndex], (int)(hitbox.x - xDrawOffset), (int)(hitbox.y - yDrawOffset),(int)width,(int)height, null);
         drawHitbox(g);
       
    }
     
             
     private void updateAnimationTick() {
   aniTick++;
    if(aniTick >= aniSpeed){
        aniTick = 0;
        aniIndex++;
        if(aniIndex >= GetSpriteTrapAmount(trapAction)){
             aniIndex = 0;
             //attacking = false;
        }
           
    }
     }
        private void setAnimation() {        
            int startAni = trapAction;

       trapAction = IDLE;
   
  
   if (startAni != trapAction)
       resetAniTick();
        }
 
private void resetAniTick() {
    aniTick = 0;
    aniIndex = 0;
    }
  
    
        private void loadAnimations() {

        BufferedImage img = LoadSave.GetSpriteAtlas(LoadSave.WOOD_TRAP);
                    animations = new BufferedImage[1][13];
        
        for (int j = 0; j < animations.length; j++)
        for (int i = 0; i < animations[j].length; i++)
            animations[j][i] = img.getSubimage((int) (i*53.9), j*154, (int) 53.9, 154);
        //animations[j][i] = img.getSubimage(i*77, j*79, 77, 79);
        
      
    }
}