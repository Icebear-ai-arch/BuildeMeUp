package gamestates;
import build.me.up.group.project.Game;
import build.me.up.group.project.GamePanel;
import build.me.up.group.project.LOGIN;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import static utilz.Constants.UI.UIButton.*;
import ui.MenuButton;
import utilz.LoadSave;
import entities.Player;
import gamestates.Playing;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.ScrollBarUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import ui.BBbutton;
import ui.UIbutton;

public class Profile extends State implements Statemethods {

    private MenuButton[] buttons = new MenuButton[3];
    private UIbutton back;
    private BufferedImage backgroundImg;
    private Player player;
    public static float totalArmor;
    int purchase = 0;
    int val = 0;
    
    public Profile (Game game) {
        super(game);
        loadBackground();
        uiButtons();
    }

    private void uiButtons() {
        back = new UIbutton(100,580,2,Gamestate.SHOP);
    }
  
    private void loadBackground() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.PROFILE_BG);
    }


    private boolean isIn(UIbutton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }
    private boolean isIn(BBbutton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }
    
    @Override
    public void update() {
        back.update();
 
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(backgroundImg, 0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT, null);
        back.draw(g);

        drawTotalCoin(g);
        drawTotalArmor(g);
        drawTotalScore(g);
        drawTotalHardScore(g);
        drawTotalExpertScore(g);
        drawProfileDetails(g);
        drawLevelStatus(g);
       
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (isIn(back, e)) 
            back.setMousePressed(true);
  
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (isIn(back, e)) {
        }if (back.isMousePressed()) { 
                Gamestate.state = Gamestate.MENU;
            back.resetBools();
        }
  
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        back.setMouseOver(false);
        if (isIn(back, e))
            back.setMouseOver(true);
        else if(!isIn(back, e))
            back.setMouseOver(false);
      
    }

    @Override
    public void keyPressed(KeyEvent e) {
       
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
   
    private void drawTotalCoin(Graphics g) {
        // Get total score from database
        int totalCoin = getTotalCoinsFromDatabase();
        g.setFont(new Font("Arial", Font.BOLD, 30));

        // Draw the score at (x, y) position
    g.setColor(Color.BLACK);
    g.drawString("Coins: "+totalCoin, 320 - 1, 230 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.YELLOW);
    g.drawString("Coins: "+totalCoin, 320 + 1, 230 + 1); // Draw score text with white shadow
        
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

private void drawTotalArmor(Graphics g) {

        totalArmor = getArmorFromDatabase();

        g.setFont(new Font("Arial", Font.BOLD, 30));

    g.setColor(Color.BLACK);
    g.drawString("Armor: "+totalArmor, 320 - 1, 280 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.LIGHT_GRAY);
    g.drawString("Armor: "+totalArmor, 320 + 1, 280 + 1); // Draw score text with white shadow
        
    }

  
private float getArmorFromDatabase() {
        float armor = 0;
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
            st = con.createStatement();
            String query = "SELECT Armor FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
            rs = st.executeQuery(query);

            if (rs.next()) {
                armor = rs.getFloat("Armor");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (st != null) st.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Shop Armor: "+armor);
        return armor;
    }
 private void drawTotalScore(Graphics g) {
        int totalEasyScore = getTotalEasyScoreFromDatabase();
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.setColor(Color.BLACK);
        g.drawString("" + totalEasyScore, 670 - 1, 200 - 1);
        g.setColor(Color.WHITE);
        g.drawString("" + totalEasyScore, 670 + 1, 200 + 1);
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
    private void drawTotalHardScore(Graphics g) {
        int totalHardScore = getTotalHardScoreFromDatabase();
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.setColor(Color.BLACK);
        g.drawString("" + totalHardScore, 880 - 1, 200 - 1);
        g.setColor(Color.CYAN);
        g.drawString("" + totalHardScore, 880 + 1, 200 + 1);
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
    private void drawTotalExpertScore(Graphics g) {
        // Get total score from database
        int totalExpertScore = getTotalExpertScoreFromDatabase();

        // Set font and color for drawing
        
        g.setFont(new Font("Arial", Font.BOLD, 30));

        // Draw the score at (x, y) position
    g.setColor(Color.BLACK);
    g.drawString(""+totalExpertScore, 1080 - 1, 200 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.RED);
    g.drawString(""+totalExpertScore, 1080 + 1, 200 + 1); // Draw score text with white shadow
        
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
    private void drawProfileDetails(Graphics g) {
        int age = fetchAge();
        String nickname = fetchNickname();
        String username = fetchUsername();
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.setColor(Color.BLACK);
        g.drawString("" + nickname, 320 - 1, 170 - 1);
        g.setColor(Color.WHITE);
        g.drawString("" + nickname, 320 + 1, 170 + 1);

        g.setColor(Color.BLACK);
        g.drawString("" + age, 500 - 1, 170 - 1);
        g.setColor(Color.WHITE);
        g.drawString("" + age, 500 + 1, 170 + 1);

        g.setColor(Color.BLACK);
        g.drawString("" + username, 320 - 1, 120 - 1);
        g.setColor(Color.WHITE);
        g.drawString("" + username, 320 + 1, 120 + 1);
    }
    private int fetchAge() {
       int age = 0;  // Default value

    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT age FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);

        if (rs.next()) {
            age = rs.getInt("age");
        }
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to retrieve age from database!");
        e.printStackTrace();
    }

    return age;
}
     private String fetchNickname() {
       String nickname = null; 

    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT NICKNAME FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);

        if (rs.next()) {
            nickname = rs.getString("NICKNAME");
        }
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to retrieve age from database!");
        e.printStackTrace();
    }

    return nickname;
     }
     private String fetchUsername() {
       String username = null; 

    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT USERNAME FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);

        if (rs.next()) {
            username = rs.getString("USERNAME");
        }
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to retrieve age from database!");
        e.printStackTrace();
    }

    return username;
     }
    private void drawLevelStatus(Graphics g) {
        boolean[] easyLevelsUnlocked = getEasyUnlockedLevelsFromDatabase();
        boolean[] hardLevelsUnlocked = getHardUnlockedLevelsFromDatabase();
        boolean[] expertLevelsUnlocked = getExpertUnlockedLevelsFromDatabase();
        
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.setColor(Color.BLACK);

        for (int i = 0; i < easyLevelsUnlocked.length; i++) {
            String status = easyLevelsUnlocked[i] ? "Unlocked" : "Locked";
            g.drawString("Easy Level " + (i + 1) + ": " + status, 100, 420 + i * 30);
        }

        for (int i = 0; i < hardLevelsUnlocked.length; i++) {
            String status = hardLevelsUnlocked[i] ? "Unlocked" : "Locked";
            g.drawString("Hard Level " + (i + 1) + ": " + status, 480, 420 + i * 30);
        }
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.setColor(Color.BLACK);
        for (int i = 0; i < expertLevelsUnlocked.length; i++) {
            String status = expertLevelsUnlocked[i] ? "Unlocked" : "Locked";
            g.drawString("Expert Level " + (i + 1) + ": " + status, 900, 390 + i * 28);
        }
    }


    private boolean[] getEasyUnlockedLevelsFromDatabase() {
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
    
private boolean[] getHardUnlockedLevelsFromDatabase() {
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
private boolean[] getExpertUnlockedLevelsFromDatabase() {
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
