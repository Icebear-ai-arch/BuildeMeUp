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
import ui.ExpertlevelBT;
import ui.UIbutton;


public class ExpertLevel extends State implements Statemethods {

    private ExpertlevelBT[] buttons = new ExpertlevelBT[10];
    private BufferedImage backgroundImg;
    private Player player;
    private UIbutton back;
    public ExpertLevel(Game game) {
        super(game);
        loadButtons();
        uiButtons();
        loadBackgorund();
      
       
    }
    private void uiButtons() {
        back = new UIbutton(100,580,2,Gamestate.LEADERBOARD);
    }
    private void loadButtons() {
      buttons[0] = new ExpertlevelBT(Game.GAME_WIDTH/2 - 520,(int) (200 * Game.SCALE)-40,0,Gamestate.PLAYING);
      buttons[1]= new ExpertlevelBT(Game.GAME_WIDTH/2 - 370,(int)(200 * Game.SCALE)+70,1,Gamestate.PLAYING);
      buttons[2]= new ExpertlevelBT(Game.GAME_WIDTH/2 - 90,(int) (200 * Game.SCALE)+ 180,2,Gamestate.PLAYING);
      buttons[3]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 60,(int) (200 * Game.SCALE)-50,3,Gamestate.PLAYING);
      buttons[4]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 150,(int) (200 * Game.SCALE)-140,4,Gamestate.PLAYING);
      buttons[5]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 330,(int) (200 * Game.SCALE)-210,5,Gamestate.PLAYING);
      buttons[6]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 530,(int) (200 * Game.SCALE)-50,6,Gamestate.PLAYING);
      buttons[7]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 470,(int) (200 * Game.SCALE)+120,7,Gamestate.PLAYING);
      buttons[8]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 250,(int) (200 * Game.SCALE)+160,8,Gamestate.PLAYING);
      buttons[9]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 50,(int) (200 * Game.SCALE)+270,9,Gamestate.PLAYING);
      
    }
    private void loadBackgorund() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.EXPERT_LVL);
     //   menuWidth = (int)(backgroundImg.getWidth()*Game.SCALE);
       // menuHeight = (int)(backgroundImg.getHeight()*Game.SCALE);
        //menuX = Game.GAME_WIDTH/2 - menuWidth/2;
        //menuY = (int)(45 * Game.SCALE);
    }
    
    @Override
    public void update() {
        back.update();
     for(ExpertlevelBT xb : buttons)
         xb.update();
    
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
       for(ExpertlevelBT xb: buttons)
       xb.draw(g);
   
    }

    @Override
    public void mouseClicked(MouseEvent e) {
       
    }

    @Override
    public void mousePressed(MouseEvent e) {
       for(ExpertlevelBT xb : buttons){
           if(isIn(e,xb)){
               xb.setMousePressed(true);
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
        for(ExpertlevelBT xb : buttons){
           if(isIn(e,xb)){
               if(buttons[0].isMousePressed()){
                   Playing.elevel1=true;
                   Playing.elevel2 = false;
                   Playing.elevel3 = false;
                   Playing.elevel4 = false;
                   Playing.elevel5 = false;
                   Playing.elevel6 = false;
                   Playing.elevel7 = false;
                   Playing.elevel8 = false;
                   Playing.elevel9 = false;
                   Playing.elevel10 = false;
                   xb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3);
                   break;
               }else if (buttons[1].isMousePressed()){
                   Playing.elevel1=false;
                   Playing.elevel2 = true;
                   Playing.elevel3 = false;
                   Playing.elevel4 = false;
                   Playing.elevel5 = false;
                   Playing.elevel6 = false;
                   Playing.elevel7 = false;
                   Playing.elevel8 = false;
                   Playing.elevel9 = false;
                   Playing.elevel10 = false;
                   xb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3);
                   break;
               }else if (buttons[2].isMousePressed()){
                   Playing.elevel1=false;
                   Playing.elevel2 = false;
                   Playing.elevel3 = true;
                   Playing.elevel4 = false;
                   Playing.elevel5 = false;
                   Playing.elevel6 = false;
                   Playing.elevel7 = false;
                   Playing.elevel8 = false;
                   Playing.elevel9 = false;
                   Playing.elevel10 = false;
                   xb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3);
                   break;
               }else if (buttons[3].isMousePressed()){
                  Playing.elevel1=false;
                   Playing.elevel2 = false;
                   Playing.elevel3 = false;
                   Playing.elevel4 = true;
                   Playing.elevel5 = false;
                   Playing.elevel6 = false;
                   Playing.elevel7 = false;
                   Playing.elevel8 = false;
                   Playing.elevel9 = false;
                   Playing.elevel10 = false;
                   xb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3);
                   break;
               }else if (buttons[4].isMousePressed()){
                  Playing.elevel1=false;
                   Playing.elevel2 = false;
                   Playing.elevel3 = false;
                   Playing.elevel4 = false;
                   Playing.elevel5 = true;
                   Playing.elevel6 = false;
                   Playing.elevel7 = false;
                   Playing.elevel8 = false;
                   Playing.elevel9 = false;
                   Playing.elevel10 = false;
                   xb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3);
                   break;
               }else if (buttons[5].isMousePressed()){
                  Playing.elevel1=false;
                   Playing.elevel2 = false;
                   Playing.elevel3 = false;
                   Playing.elevel4 = false;
                   Playing.elevel5 = false;
                   Playing.elevel6 = true;
                   Playing.elevel7 = false;
                   Playing.elevel8 = false;
                   Playing.elevel9 = false;
                   Playing.elevel10 = false;
                   xb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3);
                   break;
               }else if (buttons[6].isMousePressed()){
                   Playing.elevel1=false;
                   Playing.elevel2 = false;
                   Playing.elevel3 = false;
                   Playing.elevel4 = false;
                   Playing.elevel5 = false;
                   Playing.elevel6 = false;
                   Playing.elevel7 = true;
                   Playing.elevel8 = false;
                   Playing.elevel9 = false;
                   Playing.elevel10 = false;
                   xb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3);
                   break;
               }else if (buttons[7].isMousePressed()){
                   Playing.elevel1=false;
                   Playing.elevel2 = false;
                   Playing.elevel3 = false;
                   Playing.elevel4 = false;
                   Playing.elevel5 = false;
                   Playing.elevel6 = false;
                   Playing.elevel7 = false;
                   Playing.elevel8 = true;
                   Playing.elevel9 = false;
                   Playing.elevel10 = false;
                   xb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3);
                   break;
               }else if (buttons[8].isMousePressed()){
                   Playing.elevel1=false;
                   Playing.elevel2 = false;
                   Playing.elevel3 = false;
                   Playing.elevel4 = false;
                   Playing.elevel5 = false;
                   Playing.elevel6 = false;
                   Playing.elevel7 = false;
                   Playing.elevel8 = false;
                   Playing.elevel9 = true;
                   Playing.elevel10 = false;
                   xb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3);
                   break;
               }else if (buttons[9].isMousePressed()){
                   Playing.elevel1=false;
                   Playing.elevel2 = false;
                   Playing.elevel3 = false;
                   Playing.elevel4 = false;
                   Playing.elevel5 = false;
                   Playing.elevel6 = false;
                   Playing.elevel7 = false;
                   Playing.elevel8 = false;
                   Playing.elevel9 = false;
                   Playing.elevel10 = true;
                   xb.applyGamestate();
                   game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3);
                   break;
               }
               
           }
       }
        resetButtons();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        for(ExpertlevelBT xb : buttons)
     xb.setMouseOver(false);
         for(ExpertlevelBT xb : buttons)
           if(isIn(e,xb)){
               xb.setMouseOver(true);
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
         for(ExpertlevelBT xb : buttons){
             xb.resetBools();
    }
         
         }
    private void drawTotalScore(Graphics g) {
        // Get total score from database
        int totalExpertScore = getTotalExpertScoreFromDatabase();

        // Set font and color for drawing
        
        g.setFont(new Font("Arial", Font.BOLD, 30));

        // Draw the score at (x, y) position
    g.setColor(Color.BLACK);
    g.drawString("Total Expert Score: "+totalExpertScore, 40 - 1, 100 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.RED);
    g.drawString("Total Expert Score: "+totalExpertScore, 40 + 1, 100 + 1); // Draw score text with white shadow
        
    }
  private int getTotalExpertScoreFromDatabase() {
    int totalExpertScore = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();

        // Retrieve scores for all easy levels
        String selectQuery = "SELECT Expertlevel1Score, Expertlevel2Score, Expertlevel3Score, Expertlevel4Score, Expertlevel5Score, Expertlevel6Score,"
                + " Expertlevel7Score,Expertlevel8Score, Expertlevel9Score, Expertlevel10Score, TotalExpert FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);

        // Sum up all easy level scores
        if (rs.next()) {
            int newTotalExpertScore = rs.getInt("Expertlevel1Score") + rs.getInt("Expertlevel2Score") 
                    + rs.getInt("Expertlevel3Score") + rs.getInt("Expertlevel4Score") 
                    + rs.getInt("Expertlevel5Score")+ rs.getInt("Expertlevel6Score")
                    + rs.getInt("Expertlevel7Score")+ rs.getInt("Expertlevel8Score")
                    + rs.getInt("Expertlevel9Score")+ rs.getInt("Expertlevel10Score");
            
            
            // Retrieve previous total easy score
            int previousTotalExpertScore = rs.getInt("TotalExpert");

            // Update totalEasyScore to match the new total easy score
            totalExpertScore = newTotalExpertScore;

            // Only update the database if the new total easy score is greater than the previous one
            if (newTotalExpertScore > previousTotalExpertScore) {
                String updateQuery = "UPDATE BMUACCOUNTS SET TotalExpert = " + newTotalExpertScore + " WHERE Username = '" + LOGIN.username + "'";
                st.executeUpdate(updateQuery);
                System.out.println("Total Expert Score updated in the database!");
                ELeaderboard.val = 0;
            }
        }

        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to retrieve or update total expert score from database!");
        e.printStackTrace();
    }
    return totalExpertScore;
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
import ui.ExpertlevelBT;
import ui.UIbutton;

public class ExpertLevel extends State implements Statemethods {

    private ExpertlevelBT[] buttons = new ExpertlevelBT[10];
    private BufferedImage backgroundImg;
    private Player player;
    private UIbutton back;

    public ExpertLevel(Game game) {
        super(game);
        loadButtons();
        uiButtons();
        loadBackground();
    }

    private void uiButtons() {
        back = new UIbutton(100, 580, 2, Gamestate.LEADERBOARD);
    }

    private void loadButtons() {
      buttons[0] = new ExpertlevelBT(Game.GAME_WIDTH/2 - 520,(int) (200 * Game.SCALE)-40,0,Gamestate.PLAYING);
      buttons[1]= new ExpertlevelBT(Game.GAME_WIDTH/2 - 370,(int)(200 * Game.SCALE)+70,1,Gamestate.PLAYING);
      buttons[2]= new ExpertlevelBT(Game.GAME_WIDTH/2 - 90,(int) (200 * Game.SCALE)+ 180,2,Gamestate.PLAYING);
      buttons[3]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 60,(int) (200 * Game.SCALE)-50,3,Gamestate.PLAYING);
      buttons[4]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 150,(int) (200 * Game.SCALE)-140,4,Gamestate.PLAYING);
      buttons[5]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 330,(int) (200 * Game.SCALE)-210,5,Gamestate.PLAYING);
      buttons[6]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 530,(int) (200 * Game.SCALE)-50,6,Gamestate.PLAYING);
      buttons[7]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 470,(int) (200 * Game.SCALE)+120,7,Gamestate.PLAYING);
      buttons[8]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 250,(int) (200 * Game.SCALE)+160,8,Gamestate.PLAYING);
      buttons[9]= new ExpertlevelBT(Game.GAME_WIDTH/2 + 50,(int) (200 * Game.SCALE)+270,9,Gamestate.PLAYING);
      
    }
    private void loadBackground() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.EXPERT_LVL);
     //   menuWidth = (int)(backgroundImg.getWidth()*Game.SCALE);
       // menuHeight = (int)(backgroundImg.getHeight()*Game.SCALE);
        //menuX = Game.GAME_WIDTH/2 - menuWidth/2;
        //menuY = (int)(45 * Game.SCALE);
    }
    
    @Override
    public void update() {
        back.update();
     for(ExpertlevelBT xb : buttons)
         xb.update();
    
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
        for (ExpertlevelBT hb : buttons)
            hb.draw(g);
    }

    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mousePressed(MouseEvent e) {
        for (ExpertlevelBT hb : buttons) {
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
            ExpertlevelBT xb = buttons[i];
            if (isIn(e, xb) && xb.isMousePressed()) {
                if (levelUnlocked[i]) {
                    Playing.elevel1 = i == 0;
                    Playing.elevel2 = i == 1;
                    Playing.elevel3 = i == 2;
                    Playing.elevel4 = i == 3;
                    Playing.elevel5 = i == 4;
                    Playing.elevel6 = i == 5;
                    Playing.elevel7 = i == 6;
                    Playing.elevel8 = i == 7;
                    Playing.elevel9 = i == 8;
                    Playing.elevel10 = i == 9;
                    
                    xb.applyGamestate();
                    game.getAudioPlayer().playSong(AudioPlayer.LEVEL_3);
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
        for (ExpertlevelBT hb : buttons)
            hb.setMouseOver(false);
        for (ExpertlevelBT hb : buttons)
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
        for (ExpertlevelBT hb : buttons) {
            hb.resetBools();
        }
    }

     private void drawTotalScore(Graphics g) {
        // Get total score from database
        int totalExpertScore = getTotalExpertScoreFromDatabase();

        // Set font and color for drawing
        
        g.setFont(new Font("Arial", Font.BOLD, 30));

        // Draw the score at (x, y) position
    g.setColor(Color.BLACK);
    g.drawString("Total Expert Score: "+totalExpertScore, 40 - 1, 100 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.RED);
    g.drawString("Total Expert Score: "+totalExpertScore, 40 + 1, 100 + 1); // Draw score text with white shadow
        
    }

   private int getTotalExpertScoreFromDatabase() {
    int totalExpertScore = 0;
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();

        // Retrieve scores for all easy levels
        String selectQuery = "SELECT Expertlevel1Score, Expertlevel2Score, Expertlevel3Score, Expertlevel4Score, Expertlevel5Score, Expertlevel6Score,"
                + " Expertlevel7Score,Expertlevel8Score, Expertlevel9Score, Expertlevel10Score, TotalExpert FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);

        // Sum up all easy level scores
        if (rs.next()) {
            int newTotalExpertScore = rs.getInt("Expertlevel1Score") + rs.getInt("Expertlevel2Score") 
                    + rs.getInt("Expertlevel3Score") + rs.getInt("Expertlevel4Score") 
                    + rs.getInt("Expertlevel5Score")+ rs.getInt("Expertlevel6Score")
                    + rs.getInt("Expertlevel7Score")+ rs.getInt("Expertlevel8Score")
                    + rs.getInt("Expertlevel9Score")+ rs.getInt("Expertlevel10Score");
            
            
            // Retrieve previous total easy score
            int previousTotalExpertScore = rs.getInt("TotalExpert");

            // Update totalEasyScore to match the new total easy score
            totalExpertScore = newTotalExpertScore;

            // Only update the database if the new total easy score is greater than the previous one
            if (newTotalExpertScore > previousTotalExpertScore) {
                String updateQuery = "UPDATE BMUACCOUNTS SET TotalExpert = " + newTotalExpertScore + " WHERE Username = '" + LOGIN.username + "'";
                st.executeUpdate(updateQuery);
                System.out.println("Total Expert Score updated in the database!");
                ELeaderboard.val = 0;
            }
        }
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to retrieve or update total expert score from database!");
        e.printStackTrace();
    }
    return totalExpertScore;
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
        boolean[] levelUnlocked = new boolean[10];
        levelUnlocked[0] = true; // Ensure the first level is always unlocked

        try {
            Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
            Statement st = con.createStatement();
            String selectQuery = "SELECT Expertlevel1Score, Expertlevel2Score, Expertlevel3Score, Expertlevel4Score,"
                    + " Expertlevel5Score, Expertlevel6Score, Expertlevel7Score, Expertlevel8Score, Expertlevel9Score, Expertlevel10Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
            ResultSet rs = st.executeQuery(selectQuery);

            if (rs.next()) {
                levelUnlocked[1] = rs.getInt("Expertlevel1Score") > 0;
                levelUnlocked[2] = rs.getInt("Expertlevel2Score") > 0;
                levelUnlocked[3] = rs.getInt("Expertlevel3Score") > 0;
                levelUnlocked[4] = rs.getInt("Expertlevel4Score") > 0;
                levelUnlocked[5] = rs.getInt("Expertlevel5Score") > 0;
                levelUnlocked[6] = rs.getInt("Expertlevel6Score") > 0;
                levelUnlocked[7] = rs.getInt("Expertlevel7Score") > 0;
                levelUnlocked[8] = rs.getInt("Expertlevel8Score") > 0;
                levelUnlocked[9] = rs.getInt("Expertlevel9Score") > 0;
               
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
