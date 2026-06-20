

package objects;

import build.me.up.group.project.Game;


public class MetalSP extends GameObject {
    
    public MetalSP(int x, int y, int objType) {
        super(x, y, objType);
        doAnimation = true;
        initHitbox(2,  1);
     //   initHitbox(7,14);

        xDrawOffset = (int)(3*Game.SCALE);
        yDrawOffset = (int)(2*Game.SCALE);
        
        
    }
 
    public void update(){
        updateAnimationTick();
      
    }

    
    
    
}