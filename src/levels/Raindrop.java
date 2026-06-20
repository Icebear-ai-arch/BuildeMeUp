
package levels;

import build.me.up.group.project.Game;
import java.util.Random;

 public class Raindrop {
        float x;
        float y;
        float speed;
        int size;
        java.awt.Color color;

        Raindrop(float x, float y) {
            this.x = x;
            this.y = y;
            this.speed = 4; // Adjust speed as needed
            this.size = 5; // Adjust size as needed
            this.color = java.awt.Color.BLUE; // Adjust color as needed
        }

        void update() {
    
            y += speed;
           

            // Reset raindrop if it goes below the screen
            if (y > 500) {
                y = 0;
                x = new Random().nextInt(Game.GAME_WIDTH);
            }
        }
}
