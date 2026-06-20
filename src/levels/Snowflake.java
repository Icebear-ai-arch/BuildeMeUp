
package levels;

import build.me.up.group.project.Game;
import java.util.Random;

public class Snowflake {
        float x;
        float y;
        float speed;
        int size;
        java.awt.Color color;

        Snowflake(float x, float y) {
            this.x = x;
            this.y = y;
            this.speed = (float) 0.5; // Adjust speed as needed
            this.size = 5; // Adjust size as needed
            this.color = java.awt.Color.WHITE; // Adjust color as needed
        }

        void update() {
            // Move snowflake downwards
            y += speed;

            // Reset snowflake if it goes below the screen
            if (y > 500) {
                y = 0;
                x = new Random().nextInt(Game.GAME_WIDTH);
            }
        }
    }


