
/*package gamestates;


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
import ui.HardlevelBT;
import ui.UIbutton;


public class HardLevel extends State implements Statemethods {

    private HardlevelBT[] buttons = new HardlevelBT[7];
    private BufferedImage backgroundImg;
    private Player player;
    private UIbutton back;
    public HardLevel(Game game) {
        super(game);
        loadButtons();
        uiButtons();
        loadBackgorund();
      
       
    }
    private void uiButtons() {
        back = new UIbutton(100,580,2,Gamestate.LEADERBOARD);
    }
    private void loadButtons() {
      buttons[0] = new HardlevelBT(Game.GAME_WIDTH/2 - 520,(int) (200 * Game.SCALE)-40,0,Gamestate.PLAYING);
      buttons[1]= new HardlevelBT(Game.GAME_WIDTH/2 - 510,(int)(200 * Game.SCALE)+50,1,Gamestate.PLAYING);
      buttons[2]= new HardlevelBT(Game.GAME_WIDTH/2 - 350,(int) (200 * Game.SCALE)+ 210,2,Gamestate.PLAYING);
      buttons[3]= new HardlevelBT(Game.GAME_WIDTH/2 - 80,(int) (200 * Game.SCALE)+180,3,Gamestate.PLAYING);
      buttons[4]= new HardlevelBT(Game.GAME_WIDTH/2 - 10,(int) (200 * Game.SCALE)+100,4,Gamestate.PLAYING);
      buttons[5]= new HardlevelBT(Game.GAME_WIDTH/2 + 70,(int) (200 * Game.SCALE)-30,5,Gamestate.PLAYING);
      buttons[6]= new HardlevelBT(Game.GAME_WIDTH/2 + 265,(int) (200 * Game.SCALE)-230,6,Gamestate.PLAYING);
      
    }
    private void loadBackgorund() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.HARD_LVL);
     //   menuWidth = (int)(backgroundImg.getWidth()*Game.SCALE);
       // menuHeight = (int)(backgroundImg.getHeight()*Game.SCALE);
        //menuX = Game.GAME_WIDTH/2 - menuWidth/2;
        //menuY = (int)(45 * Game.SCALE);
    }
    
    @Override
    public void update() {
         back.update();
     for(HardlevelBT hb : buttons)
         hb.update();
    
    }
    private boolean isIn(UIbutton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }

    @Override
    public void draw(Graphics g) {
     // g.drawImage(backgroundImg, menuX, menuY, menuWidth, menuHeight,null);
  
     g.drawImage(backgroundImg, 0, 0,Game.GAME_WIDTH, Game.GAME_HEIGHT,null);
      back.draw(g); 
      drawTotalScore(g);
      drawTotalCoin(g);
//  g.setColor(Color.BLACK);
        //g.setFont(new Font("Arial", Font.BOLD, 24));
        //g.drawString("MENU", Game.GAME_WIDTH/2 - 50, 200);
        //g.drawString("PRESS ENTER TO PLAY!!", Game.GAME_WIDTH/2 - 150, 250);
       for(HardlevelBT hb: buttons)
       hb.draw(g);
   
    }

    @Override
    public void mouseClicked(MouseEvent e) {
       
    }

    @Override
    public void mousePressed(MouseEvent e) {
       for(HardlevelBT hb : buttons){
           if(isIn(e,hb)){
               hb.setMousePressed(true);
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
        for(HardlevelBT hb : buttons){
           if(isIn(e,hb)){
                if(buttons[0].isMousePressed()){
                   Playing.hlevel1=true;
                   Playing.hlevel2 = false;
                   Playing.hlevel3 = false;
                   Playing.hlevel4 = false;
                   Playing.hlevel5 = false;
                   Playing.hlevel6 = false;
                   Playing.hlevel7 = false;
                   hb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2);
                   break;
               }else if (buttons[1].isMousePressed()){
                   Playing.hlevel1=false;
                   Playing.hlevel2 = true;
                   Playing.hlevel3 = false;
                   Playing.hlevel4 = false;
                   Playing.hlevel5 = false;
                   Playing.hlevel6 = false;
                   Playing.hlevel7 = false;
                   hb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2);
                   break;
               }else if (buttons[2].isMousePressed()){
                   Playing.hlevel1=false;
                   Playing.hlevel2 = false;
                   Playing.hlevel3 = true;
                   Playing.hlevel4 = false;
                   Playing.hlevel5 = false;
                   Playing.hlevel6 = false;
                   Playing.hlevel7 = false;
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2);
                   hb.applyGamestate();
                   break;
               }else if (buttons[3].isMousePressed()){
                  Playing.hlevel1=false;
                   Playing.hlevel2 = false;
                   Playing.hlevel3 = false;
                   Playing.hlevel4 = true;
                   Playing.hlevel5 = false;
                   Playing.hlevel6 = false;
                   Playing.hlevel7 = false;
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2);
                   hb.applyGamestate();
                   break;
               }else if (buttons[4].isMousePressed()){
                  Playing.hlevel1=false;
                   Playing.hlevel2 = false;
                   Playing.hlevel3 = false;
                   Playing.hlevel4 = false;
                   Playing.hlevel5 = true;
                   Playing.hlevel6 = false;
                   Playing.hlevel7 = false;
                   hb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2);
                   break;
               }else if (buttons[5].isMousePressed()){
                  Playing.hlevel1=false;
                   Playing.hlevel2 = false;
                   Playing.hlevel3 = false;
                   Playing.hlevel4 = false;
                   Playing.hlevel5 = false;
                   Playing.hlevel6 = true;
                   Playing.hlevel7 = false;
                   hb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2);
                   break;
               }else if (buttons[6].isMousePressed()){
                  Playing.hlevel1=false;
                   Playing.hlevel2 = false;
                   Playing.hlevel3 = false;
                   Playing.hlevel4 = false;
                   Playing.hlevel5 = false;
                   Playing.hlevel6 = false;
                   Playing.hlevel7 = true;
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2);
                   hb.applyGamestate();
                   break;
               }
           }
       }
        resetButtons();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        for(HardlevelBT hb : buttons)
     hb.setMouseOver(false);
         for(HardlevelBT hb : buttons)
           if(isIn(e,hb)){
               hb.setMouseOver(true);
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
         for(HardlevelBT hb : buttons){
             hb.resetBools();
    }
         
         }
   private void drawTotalScore(Graphics g) {
        // Get total score from database
        int totalHardScore = getTotalHardScoreFromDatabase();

        // Set font and color for drawing
        
        g.setFont(new Font("Arial", Font.BOLD, 30));

        // Draw the score at (x, y) position
    g.setColor(Color.BLACK);
    g.drawString("Total Hard Score: "+totalHardScore, 40 - 1, 100 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.CYAN);
    g.drawString("Total Hard Score: "+totalHardScore, 40 + 1, 100 + 1); // Draw score text with white shadow
        
    }
   private int getTotalHardScoreFromDatabase() {
    int totalHardScore = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();

        // Retrieve scores for all easy levels
        String selectQuery = "SELECT Hardlevel1Score, Hardlevel2Score, Hardlevel3Score, Hardlevel4Score, Hardlevel5Score, Hardlevel6Score, Hardlevel7Score, TotalHard FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);

        // Sum up all easy level scores
        if (rs.next()) {
            int newTotalHardScore = rs.getInt("Hardlevel1Score") + rs.getInt("Hardlevel2Score") 
                    + rs.getInt("Hardlevel3Score") + rs.getInt("Hardlevel4Score") + rs.getInt("Hardlevel5Score")+ rs.getInt("Hardlevel6Score")+ rs.getInt("Hardlevel7Score");
            
            // Retrieve previous total easy score
            int previousTotalHardScore = rs.getInt("TotalHard");

            // Update totalEasyScore to match the new total easy score
            totalHardScore = newTotalHardScore;

            // Only update the database if the new total easy score is greater than the previous one
            if (newTotalHardScore > previousTotalHardScore) {
                String updateQuery = "UPDATE BMUACCOUNTS SET TotalHard = " + newTotalHardScore + " WHERE Username = '" + LOGIN.username + "'";
                st.executeUpdate(updateQuery);
                System.out.println("Total Hard Score updated in the database!");
                HLeaderboard.val = 0;
            }
        }

        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to retrieve or update total hard score from database!");
        e.printStackTrace();
    }
    return totalHardScore;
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
import ui.HardlevelBT;
import ui.UIbutton;

public class HardLevel extends State implements Statemethods {

    private HardlevelBT[] buttons = new HardlevelBT[7];
    private BufferedImage backgroundImg;
    private Player player;
    private UIbutton back;

    public HardLevel(Game game) {
        super(game);
        loadButtons();
        uiButtons();
        loadBackground();
    }

    private void uiButtons() {
        back = new UIbutton(100, 580, 2, Gamestate.LEADERBOARD);
    }

    private void loadButtons() {
        buttons[0] = new HardlevelBT(Game.GAME_WIDTH / 2 - 520, (int) (200 * Game.SCALE) - 40, 0, Gamestate.PLAYING);
        buttons[1] = new HardlevelBT(Game.GAME_WIDTH / 2 - 510, (int) (200 * Game.SCALE) + 50, 1, Gamestate.PLAYING);
        buttons[2] = new HardlevelBT(Game.GAME_WIDTH / 2 - 350, (int) (200 * Game.SCALE) + 210, 2, Gamestate.PLAYING);
        buttons[3] = new HardlevelBT(Game.GAME_WIDTH / 2 - 80, (int) (200 * Game.SCALE) + 180, 3, Gamestate.PLAYING);
        buttons[4] = new HardlevelBT(Game.GAME_WIDTH / 2 - 10, (int) (200 * Game.SCALE) + 100, 4, Gamestate.PLAYING);
        buttons[5] = new HardlevelBT(Game.GAME_WIDTH / 2 + 70, (int) (200 * Game.SCALE) - 30, 5, Gamestate.PLAYING);
        buttons[6] = new HardlevelBT(Game.GAME_WIDTH / 2 + 265, (int) (200 * Game.SCALE) - 230, 6, Gamestate.PLAYING);
    }

    private void loadBackground() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.HARD_LVL);
    }

    @Override
    public void update() {
        back.update();
        for (HardlevelBT hb : buttons)
            hb.update();
    }

    private boolean isIn(UIbutton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(backgroundImg, 0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT, null);
        back.draw(g);
        drawTotalScore(g);
        drawTotalCoin(g);
        for (HardlevelBT hb : buttons)
            hb.draw(g);
    }

    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mousePressed(MouseEvent e) {
        for (HardlevelBT hb : buttons) {
            if (isIn(e, hb)) {
                hb.setMousePressed(true);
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
            HardlevelBT hb = buttons[i];
            if (isIn(e, hb) && hb.isMousePressed()) {
                if (levelUnlocked[i]) {
                    Playing.hlevel1 = i == 0;
                    Playing.hlevel2 = i == 1;
                    Playing.hlevel3 = i == 2;
                    Playing.hlevel4 = i == 3;
                    Playing.hlevel5 = i == 4;
                    Playing.hlevel6 = i == 5;
                    Playing.hlevel7 = i == 6;
                    hb.applyGamestate();
                    game.getAudioPlayer().playSong(AudioPlayer.LEVEL_2);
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
        for (HardlevelBT hb : buttons)
            hb.setMouseOver(false);
        for (HardlevelBT hb : buttons)
            if (isIn(e, hb)) {
                hb.setMouseOver(true);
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
    public void keyReleased(KeyEvent e) {}

    private void resetButtons() {
        for (HardlevelBT hb : buttons) {
            hb.resetBools();
        }
    }

    private void drawTotalScore(Graphics g) {
        int totalHardScore = getTotalHardScoreFromDatabase();
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.setColor(Color.BLACK);
        g.drawString("Total Hard Score: " + totalHardScore, 40 - 1, 100 - 1);
        g.setColor(Color.CYAN);
        g.drawString("Total Hard Score: " + totalHardScore, 40 + 1, 100 + 1);
    }

    private int getTotalHardScoreFromDatabase() {
        int totalHardScore = 0;
        try {
            Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
            Statement st = con.createStatement();
            String selectQuery = "SELECT Hardlevel1Score, Hardlevel2Score, Hardlevel3Score, Hardlevel4Score, Hardlevel5Score, Hardlevel6Score, Hardlevel7Score, TotalHard FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
            ResultSet rs = st.executeQuery(selectQuery);

            if (rs.next()) {
                int newTotalHardScore = rs.getInt("Hardlevel1Score") + rs.getInt("Hardlevel2Score")
                        + rs.getInt("Hardlevel3Score") + rs.getInt("Hardlevel4Score") + rs.getInt("Hardlevel5Score") + rs.getInt("Hardlevel6Score") + rs.getInt("Hardlevel7Score");

                int previousTotalHardScore = rs.getInt("TotalHard");
                totalHardScore = newTotalHardScore;

                if (newTotalHardScore > previousTotalHardScore) {
                    String updateQuery = "UPDATE BMUACCOUNTS SET TotalHard = " + newTotalHardScore + " WHERE Username = '" + LOGIN.username + "'";
                    st.executeUpdate(updateQuery);
                    System.out.println("Total Hard Score updated in the database!");
                    HLeaderboard.val = 0;
                }
            }
            rs.close();
            con.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Failed to retrieve or update total hard score from database!");
            e.printStackTrace();
        }
        return totalHardScore;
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
            rs.close();
            con.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Failed to retrieve total coins from database!");
            e.printStackTrace();
        }
        return totalCoins;
    }

    private boolean[] getUnlockedLevelsFromDatabase() {
        boolean[] levelUnlocked = new boolean[7];
        levelUnlocked[0] = true; // Ensure the first level is always unlocked

        try {
            Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
            Statement st = con.createStatement();
            String selectQuery = "SELECT Hardlevel1Score, Hardlevel2Score, Hardlevel3Score, Hardlevel4Score, Hardlevel5Score, Hardlevel6Score, Hardlevel7Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
            ResultSet rs = st.executeQuery(selectQuery);

            if (rs.next()) {
                levelUnlocked[1] = rs.getInt("Hardlevel1Score") > 0;
                levelUnlocked[2] = rs.getInt("Hardlevel2Score") > 0;
                levelUnlocked[3] = rs.getInt("Hardlevel3Score") > 0;
                levelUnlocked[4] = rs.getInt("Hardlevel4Score") > 0;
                levelUnlocked[5] = rs.getInt("Hardlevel5Score") > 0;
                levelUnlocked[6] = rs.getInt("Hardlevel6Score") > 0;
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
