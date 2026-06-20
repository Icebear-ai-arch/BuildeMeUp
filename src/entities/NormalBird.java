
package entities;


import build.me.up.group.project.Game;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
//import java.io.IOException;
//import java.io.InputStream;
//import javax.imageio.ImageIO;
import static utilz.Constants.NormalBirdConstants.*;
//import static utilz.Constants.Directions.*;
import utilz.LoadSave;

public class NormalBird extends Entity {
    private int aniTick, aniIndex, aniSpeed = 20;
    private int birdAction = IDLE;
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
    public NormalBird(float x, float y, int width, int height){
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
         g.drawImage(animations[birdAction][aniIndex], (int)(hitbox.x - xDrawOffset), (int)(hitbox.y - yDrawOffset),(int)width+70,(int)height+70, null);
         drawHitbox(g);
       // g.drawImage(animations[playerAction][aniIndex], (int)20, (int)370,128,144, null);
    }
     
             
     private void updateAnimationTick() {
   aniTick++;
    if(aniTick >= aniSpeed){
        aniTick = 0;
        aniIndex++;
        if(aniIndex >= GetSpriteTrapAmount(birdAction)){
             aniIndex = 0;
             //attacking = false;
        }
           
    }
     }
        private void setAnimation() {        
            int startAni = birdAction;

       birdAction = IDLE;
   
  // if(attacking)
   //    playerAction = ATTACK_1;   
        
   if (startAni != birdAction)
       resetAniTick();
        }
 
private void resetAniTick() {
    aniTick = 0;
    aniIndex = 0;
    }
   /* private void updatePos() {
        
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
      }
    }*/
    
        private void loadAnimations() {

        BufferedImage img = LoadSave.GetSpriteAtlas(LoadSave.NORMAL_BIRD);
                    animations = new BufferedImage[1][8];
        
        for (int j = 0; j < animations.length; j++)
        for (int i = 0; i < animations[j].length; i++)
            animations[j][i] = img.getSubimage((int) (i*153.75), j*148, (int) 153.75, 148);
        //animations[j][i] = img.getSubimage(i*77, j*79, 77, 79);
        
      
    }
         // New method to set the X position of the bird
    public void setX(float x) {
        hitbox.x = x;
    }
    
    // New method to set the Y position of the bird
    public void setY(float y) {
        hitbox.y = y;
    }
}
