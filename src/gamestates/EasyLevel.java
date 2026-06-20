/*
package gamestates;

import audio.AudioPlayer;
import build.me.up.group.project.Game;
import build.me.up.group.project.LOGIN;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import utilz.LoadSave;
import entities.Player;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import ui.EasylevelBT;
import ui.UIbutton;



public class EasyLevel extends State implements Statemethods {
    
    private EasylevelBT[] buttons = new EasylevelBT[5];
    private BufferedImage backgroundImg;
    private Player player;
    private UIbutton back;
    
    public EasyLevel(Game game) {
        super(game);
        loadButtons();
        uiButtons();
        loadBackgorund();
        
      
       
    }
    private void uiButtons() {
        back = new UIbutton(100,580,2,Gamestate.LEADERBOARD);
    }
    private void loadButtons() {
      buttons[0] = new EasylevelBT(Game.GAME_WIDTH/2 - 500,(int) (200 * Game.SCALE)-70,0,Gamestate.PLAYING);
      buttons[1]= new EasylevelBT(Game.GAME_WIDTH/2 - 370,(int)(200 * Game.SCALE)+150,1,Gamestate.PLAYING);
      buttons[2]= new EasylevelBT(Game.GAME_WIDTH/2 - 150,(int) (200 * Game.SCALE)+ 120,2,Gamestate.PLAYING);
      buttons[3]= new EasylevelBT(Game.GAME_WIDTH/2 + 220,(int) (200 * Game.SCALE)-30,3,Gamestate.PLAYING);
      buttons[4]= new EasylevelBT(Game.GAME_WIDTH/2 + 330,(int) (200 * Game.SCALE)-170,4,Gamestate.PLAYING);
    }
    private void loadBackgorund() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.EASY_LVL);
    }
    
    @Override
    public void update() {
         back.update();
     for(EasylevelBT eb : buttons)
         eb.update();
    
    }
    private boolean isIn(UIbutton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }

    @Override
    public void draw(Graphics g) {
     // g.drawImage(backgroundImg, menuX, menuY, menuWidth, menuHeight,null);
     g.drawImage(backgroundImg, 0, 0,Game.GAME_WIDTH, Game.GAME_HEIGHT,null);
      back.draw(g); 
      drawTotalCoin(g);
      drawTotalScore(g);
//  g.setColor(Color.BLACK);
        //g.setFont(new Font("Arial", Font.BOLD, 24));
        //g.drawString("MENU", Game.GAME_WIDTH/2 - 50, 200);
        //g.drawString("PRESS ENTER TO PLAY!!", Game.GAME_WIDTH/2 - 150, 250);
       for(EasylevelBT eb: buttons)
       eb.draw(g);
    
       
    }

    @Override
    public void mouseClicked(MouseEvent e) {
       
    }

    @Override
    public void mousePressed(MouseEvent e) {
       for(EasylevelBT eb : buttons){
           if(isIn(e,eb)){
               eb.setMousePressed(true);
               break;
           }
       }
       if (isIn(back, e)) 
            back.setMousePressed(true);  
           
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (isIn(back, e)) {
        }  if (back.isMousePressed()) { 
            Playing.Easylevel = false;
            Playing.Hardlevel = false;
            Playing.Expertlevel = false;
            game.getAudioPlayer().playSong(AudioPlayer.BACKGROUNDSOUND );
            Gamestate.state = Gamestate.DIFFICULTY; 
            back.resetBools();
            
        }
        for(EasylevelBT eb : buttons){
           if(isIn(e,eb)){
               
               if(buttons[0].isMousePressed()){
                   Playing.level1=true;
                   Playing.level2 = false;
                   Playing.level3 = false;
                   Playing.level4 = false;
                   Playing.level5 = false;
                   eb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_1);   
                   break;
               
               }else if (buttons[1].isMousePressed()){
                   Playing.level1=false;
                   Playing.level2 = true;
                   Playing.level3 = false;
                   Playing.level4 = false;
                   Playing.level5 = false;
                   eb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_1);   
                   break;
               }else if (buttons[2].isMousePressed()){
                   Playing.level1=false;
                   Playing.level2 = false;
                   Playing.level3 = true;
                   Playing.level4 = false;
                   Playing.level5 = false;
                   eb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_1);   
                   break;
               }else if (buttons[3].isMousePressed()){
                   Playing.level1=false;
                   Playing.level2 = false;
                   Playing.level3 = false;
                   Playing.level4 = true;
                   Playing.level5 = false;
                   eb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_1);   
                   break;
               }else if (buttons[4].isMousePressed()){
                   Playing.level1=false;
                   Playing.level2 = false;
                   Playing.level3 = false;
                   Playing.level4 = false;
                   Playing.level5 = true;
                   eb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_1);   
                   break;
               }
           }
       }
        resetButtons();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        for(EasylevelBT eb : buttons)
     eb.setMouseOver(false);
         for(EasylevelBT eb : buttons)
           if(isIn(e,eb)){
               eb.setMouseOver(true);
               break;
           }
          back.setMouseOver(false);
        if (isIn(back, e))
            back.setMouseOver(true);
        else if(!isIn(back, e))
            back.setMouseOver(false);
    }

    @Override
    public void keyPressed(KeyEvent e) {
     if(e.getKeyCode()== KeyEvent.VK_ENTER)
         Gamestate.state = Gamestate.PLAYING;
    }

    @Override
    public void keyReleased(KeyEvent e) {
     
    }

    private void resetButtons() {
         for(EasylevelBT eb : buttons){
             eb.resetBools();
    }
         
         }
  private void drawTotalScore(Graphics g) {
        // Get total score from database
        int totalEasyScore = getTotalEasyScoreFromDatabase();

        // Set font and color for drawing
        
        g.setFont(new Font("Arial", Font.BOLD, 30));

        // Draw the score at (x, y) position
    g.setColor(Color.BLACK);
    g.drawString("Total Easy Score: "+totalEasyScore, 40 - 1, 100 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.WHITE);
    g.drawString("Total Easy Score: "+totalEasyScore, 40 + 1, 100 + 1); // Draw score text with white shadow
        
    }
  
private int getTotalEasyScoreFromDatabase() {
    int totalEasyScore = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();

        // Retrieve scores for all easy levels
        String selectQuery = "SELECT Easylevel1Score, Easylevel2Score, Easylevel3Score, Easylevel4Score, Easylevel5Score, TotalEasy FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);

        // Sum up all easy level scores
        if (rs.next()) {
            int newTotalEasyScore = rs.getInt("Easylevel1Score") + rs.getInt("Easylevel2Score") + rs.getInt("Easylevel3Score") + rs.getInt("Easylevel4Score") + rs.getInt("Easylevel5Score");
            
            // Retrieve previous total easy score
            int previousTotalEasyScore = rs.getInt("TotalEasy");

            // Update totalEasyScore to match the new total easy score
            totalEasyScore = newTotalEasyScore;

            // Only update the database if the new total easy score is greater than the previous one
            if (newTotalEasyScore > previousTotalEasyScore) {
                String updateQuery = "UPDATE BMUACCOUNTS SET TotalEasy = " + newTotalEasyScore + " WHERE Username = '" + LOGIN.username + "'";
                st.executeUpdate(updateQuery);
                System.out.println("Total Easy Score updated in the database!");
                Leaderboard.val = 0;
            }
        }

        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to retrieve or update total easy score from database!");
        e.printStackTrace();
    }
    return totalEasyScore;
}

 private void drawTotalCoin(Graphics g) {
        // Get total score from database
        int totalCoin = getTotalCoinsFromDatabase();

        // Set font and color for drawing
        
        g.setFont(new Font("Arial", Font.BOLD, 30));

        // Draw the score at (x, y) position
    g.setColor(Color.BLACK);
    g.drawString("Total Coin: "+totalCoin, 40 - 1, 150 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.YELLOW);
    g.drawString("Total Coin: "+totalCoin, 40 + 1, 150 + 1); // Draw score text with white shadow
        
    }
 
private int getTotalCoinsFromDatabase() {
    int totalCoins = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();

        // Retrieve total coins for the user
        String selectQuery = "SELECT TotalCoin FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);

        // Check if the user exists and get their total coins
        if (rs.next()) {
            totalCoins = rs.getInt("TotalCoin");
        }

        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to retrieve total coins from database!");
        e.printStackTrace();
    }
    return totalCoins;
}




}*/
package gamestates;

import audio.AudioPlayer;
import build.me.up.group.project.Game;
import build.me.up.group.project.LOGIN;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.JOptionPane;
import utilz.LoadSave;
import entities.Player;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import ui.EasylevelBT;
import ui.UIbutton;

public class EasyLevel extends State implements Statemethods {

    private EasylevelBT[] buttons = new EasylevelBT[5];
    private BufferedImage backgroundImg;
    private Player player;
    private UIbutton back;

    public EasyLevel(Game game) {
        super(game);
        loadButtons();
        uiButtons();
        loadBackground();
    }

    private void uiButtons() {
        back = new UIbutton(100, 580, 2, Gamestate.LEADERBOARD);
    }

    private void loadButtons() {
        buttons[0] = new EasylevelBT(Game.GAME_WIDTH / 2 - 500, (int) (200 * Game.SCALE) - 70, 0, Gamestate.PLAYING);
        buttons[1] = new EasylevelBT(Game.GAME_WIDTH / 2 - 370, (int) (200 * Game.SCALE) + 150, 1, Gamestate.PLAYING);
        buttons[2] = new EasylevelBT(Game.GAME_WIDTH / 2 - 150, (int) (200 * Game.SCALE) + 120, 2, Gamestate.PLAYING);
        buttons[3] = new EasylevelBT(Game.GAME_WIDTH / 2 + 220, (int) (200 * Game.SCALE) - 30, 3, Gamestate.PLAYING);
        buttons[4] = new EasylevelBT(Game.GAME_WIDTH / 2 + 330, (int) (200 * Game.SCALE) - 170, 4, Gamestate.PLAYING);
    }

    private void loadBackground() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.EASY_LVL);
    }

    @Override
    public void update() {
        back.update();
        for (EasylevelBT eb : buttons)
            eb.update();
    }

    private boolean isIn(UIbutton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(backgroundImg, 0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT, null);
        back.draw(g);
        drawTotalCoin(g);
        drawTotalScore(g);
        for (EasylevelBT eb : buttons)
            eb.draw(g);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        for (EasylevelBT eb : buttons) {
            if (isIn(e, eb)) {
                eb.setMousePressed(true);
                break;
            }
        }
        if (isIn(back, e))
            back.setMousePressed(true);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (isIn(back, e)) {
            if (back.isMousePressed()) {
                Playing.Easylevel = false;
                Playing.Hardlevel = false;
                Playing.Expertlevel = false;
                game.getAudioPlayer().playSong(AudioPlayer.BACKGROUNDSOUND);
                Gamestate.state = Gamestate.DIFFICULTY;
                back.resetBools();
            }
        }

        boolean[] levelUnlocked = getUnlockedLevelsFromDatabase();

        for (int i = 0; i < buttons.length; i++) {
            EasylevelBT eb = buttons[i];
            if (isIn(e, eb) && eb.isMousePressed()) {
                if (levelUnlocked[i]) {
                    Playing.level1 = i == 0;
                    Playing.level2 = i == 1;
                    Playing.level3 = i == 2;
                    Playing.level4 = i == 3;
                    Playing.level5 = i == 4;
                    eb.applyGamestate();
                    game.getAudioPlayer().playSong(AudioPlayer.LEVEL_1);
                    break;
                } else {
                    JOptionPane.showMessageDialog(null, "This level is locked. Complete the previous level to unlock it.", "Level Locked", JOptionPane.WARNING_MESSAGE);
                }
            }
        }
        resetButtons();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        for (EasylevelBT eb : buttons)
            eb.setMouseOver(false);
        for (EasylevelBT eb : buttons)
            if (isIn(e, eb)) {
                eb.setMouseOver(true);
                break;
            }
        back.setMouseOver(false);
        if (isIn(back, e))
            back.setMouseOver(true);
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
        for (EasylevelBT eb : buttons) {
            eb.resetBools();
        }
    }

    private void drawTotalScore(Graphics g) {
        int totalEasyScore = getTotalEasyScoreFromDatabase();
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.setColor(Color.BLACK);
        g.drawString("Total Easy Score: " + totalEasyScore, 40 - 1, 100 - 1);
        g.setColor(Color.WHITE);
        g.drawString("Total Easy Score: " + totalEasyScore, 40 + 1, 100 + 1);
    }

    private int getTotalEasyScoreFromDatabase() {
        int totalEasyScore = 0;
        try {
            Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
            Statement st = con.createStatement();
            String selectQuery = "SELECT Easylevel1Score, Easylevel2Score, Easylevel3Score, Easylevel4Score, Easylevel5Score, TotalEasy FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
            ResultSet rs = st.executeQuery(selectQuery);

            if (rs.next()) {
                int newTotalEasyScore = rs.getInt("Easylevel1Score") + rs.getInt("Easylevel2Score") + rs.getInt("Easylevel3Score") + rs.getInt("Easylevel4Score") + rs.getInt("Easylevel5Score");
                int previousTotalEasyScore = rs.getInt("TotalEasy");
                totalEasyScore = newTotalEasyScore;

                if (newTotalEasyScore > previousTotalEasyScore) {
                    String updateQuery = "UPDATE BMUACCOUNTS SET TotalEasy = " + newTotalEasyScore + " WHERE Username = '" + LOGIN.username + "'";
                    st.executeUpdate(updateQuery);
                    System.out.println("Total Easy Score updated in the database!");
                    Leaderboard.val = 0;
                }
            }
            rs.close();
            con.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Failed to retrieve or update total easy score from database!");
            e.printStackTrace();
        }
        return totalEasyScore;
    }

    private void drawTotalCoin(Graphics g) {
        int totalCoin = getTotalCoinsFromDatabase();
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.setColor(Color.BLACK);
        g.drawString("Total Coin: " + totalCoin, 40 - 1, 150 - 1);
        g.setColor(Color.YELLOW);
        g.drawString("Total Coin: " + totalCoin, 40 + 1, 150 + 1);
    }

    private int getTotalCoinsFromDatabase() {
        int totalCoins = 0;
        try {
            Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
            Statement st = con.createStatement();
            String selectQuery = "SELECT TotalCoin FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
            ResultSet rs = st.executeQuery(selectQuery);

            if (rs.next()) {
                totalCoins = rs.getInt("TotalCoin");
            }

            con.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Failed to retrieve total coins from database!");
            e.printStackTrace();
        }
        return totalCoins;
    }

    private boolean[] getUnlockedLevelsFromDatabase() {
        boolean[] levelUnlocked = new boolean[5];
        levelUnlocked[0] = true;  // Ensure level 1 is always unlocked

        try {
            Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
            Statement st = con.createStatement();
            String selectQuery = "SELECT Easylevel1Score, Easylevel2Score, Easylevel3Score, Easylevel4Score, Easylevel5Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
            ResultSet rs = st.executeQuery(selectQuery);

            if (rs.next()) {
                levelUnlocked[1] = rs.getInt("Easylevel1Score") > 0;
                levelUnlocked[2] = rs.getInt("Easylevel2Score") > 0;
                levelUnlocked[3] = rs.getInt("Easylevel3Score") > 0;
                levelUnlocked[4] = rs.getInt("Easylevel4Score") > 0;
            }
            rs.close();
            con.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Failed to retrieve level unlock status from database!");
            e.printStackTrace();
        }
        return levelUnlocked;
    }
}
