
package ui;

import audio.AudioPlayer;
import build.me.up.group.project.Game;
import static utilz.Constants.UI.GameOverButtons.*;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import gamestates.Gamestate;
import gamestates.Playing;
import utilz.LoadSave;

public class GameOverOverlay {

	private Playing playing;
	private BufferedImage img;
	private int imgX, imgY, imgW, imgH;
	private GameOverBT menu, play;

	public GameOverOverlay(Playing playing) {
		this.playing = playing;
		createImg();
		createButtons();
	}

	private void createButtons() {
		int menuX = (int) (335 * Game.SCALE);
		int playX = (int) (440 * Game.SCALE);
		int y = (int) (195 * Game.SCALE);
		play = new GameOverBT(playX+10, y+50, GOB_WIDTH, GOB_DEFAULT_HEIGHT, 0);
		menu = new GameOverBT(menuX-60, y+50,GOB_DEFAULT_WIDTH, GOB_DEFAULT_HEIGHT, 1);

	}

	private void createImg() {
		img = LoadSave.GetSpriteAtlas(LoadSave.GAMEOVERSCREEN);
		imgW = (int) (img.getWidth() * Game.SCALE)-500;
		imgH = (int) (img.getHeight() * Game.SCALE)-400;
		imgX = Game.GAME_WIDTH / 2 - imgW / 2;
		imgY = (int) (100 * Game.SCALE);

	}

	public void draw(Graphics g) {
		g.setColor(new Color(0, 0, 0, 200));
		g.fillRect(0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT);

		g.drawImage(img, imgX, imgY, imgW, imgH, null);

		menu.draw(g);
		play.draw(g);
	}

	public void update() {
		menu.update();
		play.update();
	}

	public void keyPressed(KeyEvent e){
        if(e.getKeyCode()== KeyEvent.VK_ESCAPE){
            playing.resetAll();
            Gamestate.state = Gamestate.MENU;
        }
    }

	private boolean isIn(GameOverBT b, MouseEvent e) {
		return b.getBounds().contains(e.getX(), e.getY());
	}

	public void mouseMoved(MouseEvent e) {
		play.setMouseOver(false);
		menu.setMouseOver(false);

		if (isIn(menu, e))
			menu.setMouseOver(true);
		else if (isIn(play, e))
			play.setMouseOver(true);
	}

	public void mouseReleased(MouseEvent e) {
		if (isIn(menu, e)) {
			if (menu.isMousePressed()) {
                                playing.getGame().getAudioPlayer().playSong(AudioPlayer.BACKGROUNDSOUND );
                                playing.resetAll();
				Gamestate.state = Gamestate.MENU;
			}
		} else if (isIn(play, e))
			if (play.isMousePressed()) {
                              //  playing.resetAll();
				playing.tryagain();
                                playing.restart();
			}

		menu.resetBools();
		play.resetBools();
	}

	public void mousePressed(MouseEvent e) {
		if (isIn(menu, e))
			menu.setMousePressed(true);
		else if (isIn(play, e))
			play.setMousePressed(true);
	}

}

/*
package ui;
import build.me.up.group.project.Game;
import gamestates.Gamestate;
import gamestates.Playing;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;

public class GameOverOverlay {
    private Playing playing;
    
    public GameOverOverlay(Playing playing){
        this.playing = playing;
    }
    
    public void draw(Graphics g){
        g.setColor(new Color(0, 0, 0, 200));
        g.fillRect(0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT);

        // Set a larger font size
        Font originalFont = g.getFont();
        Font biggerFont = originalFont.deriveFont(Font.BOLD, 36); // Change 36 to the desired font size
        
        // Draw border-like effect
        g.setFont(biggerFont);
        g.setColor(Color.BLACK); // Border color
        String gameOverText = "GAME OVER";
        int x1 = Game.GAME_WIDTH/2 - g.getFontMetrics().stringWidth(gameOverText)/2;
        int y1 = 150;
        g.drawString(gameOverText, x1 - 2, y1 - 2); // Top-left
        g.drawString(gameOverText, x1 - 2, y1 + 2); // Bottom-left
        g.drawString(gameOverText, x1 + 2, y1 - 2); // Top-right
        g.drawString(gameOverText, x1 + 2, y1 + 2); // Bottom-right
        
        // Draw the actual text
        g.setColor(Color.WHITE); // Text color
        g.drawString(gameOverText, x1, y1);

        // Draw border-like effect for the second text
        String menuText = "Press ESC to enter MAIN MENU";
        int x2 = Game.GAME_WIDTH/2 - g.getFontMetrics().stringWidth(menuText)/2;
        int y2 = 300;
        g.setColor(Color.BLACK); // Border color
        g.drawString(menuText, x2 - 2, y2 - 2); // Top-left
        g.drawString(menuText, x2 - 2, y2 + 2); // Bottom-left
        g.drawString(menuText, x2 + 2, y2 - 2); // Top-right
        g.drawString(menuText, x2 + 2, y2 + 2); // Bottom-right
        
        // Draw the actual second text
        g.setColor(Color.WHITE); // Text color
        g.drawString(menuText, x2, y2);

        // Reset the font to its original size
        g.setFont(originalFont);
    }

    public void keyPressed(KeyEvent e){
        if(e.getKeyCode()== KeyEvent.VK_ESCAPE){
            playing.resetAll();
            Gamestate.state = Gamestate.MENU;
        }
    }
}

*/