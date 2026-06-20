
package levels;

import build.me.up.group.project.Game;
import java.util.Random;

public class FireDust {
    float x;
    float y;
    float speed;
    int size;
    java.awt.Color color;

    FireDust(float x, float y) {
        this.x = x;
        this.y = y;
        this.speed = 3; // Adjust speed as needed
        this.size = 5; // Adjust size as needed
        this.color = java.awt.Color.RED; // Adjust color as needed
    }

    void update() {
        // Move fire dust particles upwards diagonally
        y -= speed;
        x += speed / 2; // Adjust horizontal movement as needed

        // Reset fire dust if it goes above the screen
        if (y < 0 || x > Game.GAME_WIDTH) {
            y = Game.GAME_HEIGHT; // Reset y position to bottom of the screen
            x = new Random().nextInt(Game.GAME_WIDTH); // Randomize x position
        }
    }
}
