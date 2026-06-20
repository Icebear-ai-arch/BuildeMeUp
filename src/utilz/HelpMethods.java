
package utilz;

import java.awt.Color;
import java.awt.Point;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import static utilz.Constants.ObjectConstant.*;
import build.me.up.group.project.Game;
import objects.GameContainer;
import objects.Coin;


public class HelpMethods {

	

	public static ArrayList<Coin> GetCoins(BufferedImage img) {
    ArrayList<Coin> list = new ArrayList<>();
    for (int j = 0; j < img.getHeight(); j++)
        for (int i = 0; i < img.getWidth(); i++) {
            // Add the coin regardless of color
            list.add(new Coin(i * Game.TILES_SIZE, j * Game.TILES_SIZE,GOLD_COIN));
            list.add(new Coin(i * Game.TILES_SIZE, j * Game.TILES_SIZE,HEART_COIN));
        }

    return list;
}

public static ArrayList<GameContainer> GetContainers(BufferedImage img) {
    ArrayList<GameContainer> list = new ArrayList<>();
    for (int j = 0; j < img.getHeight(); j++)
        for (int i = 0; i < img.getWidth(); i++) {
            // Add the container regardless of color
            list.add(new GameContainer(i * Game.TILES_SIZE, j * Game.TILES_SIZE,BARREL));
             list.add(new GameContainer(i * Game.TILES_SIZE, j * Game.TILES_SIZE,BOX));
        }

    return list;
}


}
