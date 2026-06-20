
package objects;


import build.me.up.group.project.Game;

public class Portal extends GameObject {
    
    public Portal(int x, int y, int objType) {
        super(x, y, objType);
        doAnimation = true;
        //initHitbox((int)7f,(int)10f,(int)7f,(int)10f);
        xDrawOffset = (int)(3*Game.SCALE);
        yDrawOffset = (int)(2*Game.SCALE);
                
    }
    public void update(){
        updateAnimationTick();
    }
    
}
