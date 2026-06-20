
package gamestates;

import audio.AudioPlayer;
import build.me.up.group.project.Game;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import ui.MenuButton;
import utilz.LoadSave;
import entities.Player;
import gamestates.Playing;
import java.util.ArrayList;
import java.util.Random;
import ui.BBbutton;
import ui.UIbutton;

public class Menu extends State implements Statemethods {

    private MenuButton[] buttons = new MenuButton[3];
    private UIbutton[] uibutton = new UIbutton[2];
    private UIbutton back;
    private BBbutton profile;
    private BufferedImage backgroundImg;
    private Player player;
    private JLabel titleLabel; // Declare JLabel
    private JLabel instructionLabel; // Declare JLabel
    private JPanel panel; // JPanel to hold Swing components
    private Playing playing;
  //  public static boolean shop = false;
   // private ArrayList<Firefly> fireflies;
    public Menu(Game game) {
        super(game);
      //  fireflies = new ArrayList<>();
        panel = new JPanel(); // Initialize JPanel
        panel.setLayout(null); // Set layout to null for manual positioning
        setupLabels(); // Initialize JLabels
        game.getGamePanel().add(panel);
        game.getGamePanel().repaint();
        loadButtons();
        uiButtons();
        backButton();
        bbButton();
        loadBackgorund();
       // spawnFireflies(5);
    }

    private void loadButtons() {
        buttons[0] = new MenuButton(Game.GAME_WIDTH / 2, (int) (150 * Game.SCALE), 0, Gamestate.DIFFICULTY);
        buttons[1] = new MenuButton(Game.GAME_WIDTH / 2, (int) (220 * Game.SCALE), 1, Gamestate.OPTIONS);
        buttons[2] = new MenuButton(Game.GAME_WIDTH / 2, (int) (290 * Game.SCALE), 2, Gamestate.EXIT);
    }
     private void uiButtons() {
        uibutton[0] = new UIbutton(Game.GAME_WIDTH / 2-500, (int) (150 * Game.SCALE)-200, 0, Gamestate.LEADERBOARD);
        uibutton[1] = new UIbutton(Game.GAME_WIDTH / 2+500, (int) (150 * Game.SCALE)-200, 1, Gamestate.SHOP);
       
    }
      private void backButton() {
        back = new UIbutton(100,580,2,Gamestate.LEADERBOARD);
    }
    private void bbButton(){
       profile = new BBbutton (380,20,2,Gamestate.PROFILE);
    }

    private void loadBackgorund() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.MENU_BACKGROUND);
    }
  /*  private void spawnFireflies(int numFireflies) {
    for (int i = 0; i < numFireflies; i++) {
        // Generate random positions for fireflies within the game window
        int x = (int) (Math.random() * Game.GAME_WIDTH);
        int y = (int) (Math.random() * Game.GAME_HEIGHT);
       // Firefly firefly = new Firefly(x, y);
      //  fireflies.add(firefly);
      }
    }*/
     private boolean isIn(BBbutton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }
     private boolean isIn(UIbutton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }
   private void setupLabels() {
        // Create and configure JLabels
        String x = "HAYNAKU";
        titleLabel = new JLabel("MENU");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBounds(Game.GAME_WIDTH / 2 - 50, 200, 200, 30);
        // Add titleLabel to the JPanel
        System.out.println(x);
        panel.add(titleLabel);
        instructionLabel = new JLabel("PRESS ENTER TO PLAY!!");
        instructionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        instructionLabel.setForeground(Color.BLACK);
        instructionLabel.setBounds(Game.GAME_WIDTH / 2 - 150, 250, 300, 30);
        // Add instructionLabel to the JPanel
        panel.add(instructionLabel);

        // Repaint the panel to ensure changes are reflected
        panel.repaint();
    }


    @Override
    public void update() {
      /*  for (Firefly firefly : fireflies) {
        firefly.update();
    }*/
        for (MenuButton mb : buttons)
            mb.update();
        for (UIbutton ub : uibutton)
            ub.update();
        profile.update();
        back.update();
        Leaderboard.val = 0;
        HLeaderboard.val = 0;
        ELeaderboard.val = 0;
        
        
       // Shop.val =1;
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(backgroundImg, 0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT, null);
        for (MenuButton mb : buttons)
            mb.draw(g);
        for (UIbutton ub : uibutton)
            ub.draw(g);
        profile.draw(g);
        back.draw(g);
        
     /*   for (Firefly firefly : fireflies) {
        firefly.draw(g);
    }*/
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        for (MenuButton mb : buttons) {
            if (isIn(e, mb)) {
                mb.setMousePressed(true);
                break;
            }
        }
        for (UIbutton ub : uibutton) {
            if (isIn(e, ub)) {
                ub.setMousePressed(true);
                break;
            }
        }
        if(isIn (profile ,e))
            profile.setMousePressed(true);
        else if (isIn(back, e)) 
            back.setMousePressed(true);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        for (MenuButton mb : buttons) {
            if (isIn(e, mb)) {
                if (mb.isMousePressed())
                    mb.applyGamestate();
                if(mb.getState() == Gamestate.PLAYING)
                    game.getAudioPlayer().setLevelSong(AudioPlayer.MENU_1);
                break;
            }
        }
        resetButtons();
        for (UIbutton ub : uibutton) {
            if (isIn(e, ub)) {
                if (ub.isMousePressed())
                    ub.applyGamestate();
             //   Shop.val = 1;
                break;
            }
        }
        resetuiButtons();
        if (isIn(profile, e)) {
        }if (profile.isMousePressed()) { 
                Gamestate.state = Gamestate.PROFILE;
            profile.resetBools();
        }
        if (isIn(back, e)) {
        }if (back.isMousePressed()) { 
                Gamestate.state = Gamestate.MENUSTART;
            back.resetBools();
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        for (MenuButton mb : buttons)
            mb.setMouseOver(false);
        for (MenuButton mb : buttons) {
            if (isIn(e, mb)) {
                mb.setMouseOver(true);
                break;
            }
        }
        for (UIbutton ub : uibutton)
            ub.setMouseOver(false);
        for (UIbutton ub : uibutton) {
            if (isIn(e, ub)) {
                ub.setMouseOver(true);
                break;
            }
        }
        profile.setMouseOver(false);
        if (isIn(profile, e))
            profile.setMouseOver(true);
        else if(!isIn(profile, e))
            profile.setMouseOver(false);
        back.setMouseOver(false);
        if (isIn(back, e))
            back.setMouseOver(true);
        else if(!isIn(back, e))
            back.setMouseOver(false);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER)
            Gamestate.state = Gamestate.PLAYING;
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    private void resetButtons() {
        for (MenuButton mb : buttons) {
            mb.resetBools();
        }
    }
    private void resetuiButtons() {
        for (UIbutton ub : uibutton) {
            ub.resetBools();
        }
    }/*public class Firefly {

    private int x, y; // Position of the firefly
    private int speed; // Speed of the firefly
    private Random random; // Random number generator

    public Firefly(int x, int y) {
        this.x = x;
        this.y = y;
        speed = 2; // Set initial speed
        random = new Random();
    }

    public void update() {
        // Move the firefly randomly
        int dx = random.nextInt(3) - 1; // Generate random movement in x direction (-1, 0, 1)
        int dy = random.nextInt(3) - 1; // Generate random movement in y direction (-1, 0, 1)
        x += dx * speed;
        y += dy * speed;

        // Ensure firefly stays within game bounds
        if (x < 0) {
            x = 0;
        } else if (x > Game.GAME_WIDTH) {
            x = Game.GAME_WIDTH;
        }
        if (y < 0) {
            y = 0;
        } else if (y > Game.GAME_HEIGHT) {
            y = Game.GAME_HEIGHT;
        }
    }

    public void draw(Graphics g) {
        g.setColor(Color.YELLOW); // Set color to represent firefly
        g.fillOval(x, y, 3, 3); // Draw firefly as a yellow oval
       Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(new Color(255, 255, 0, 50)); // Set color to more transparent yellow
        g2d.fillOval(x - 20, y - 20, 47, 47); // Draw a larger oval to create a light effect
        g2d.dispose();
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 10, 10); // Create a rectangle around the firefly for collision detection
    }
}*/
}
