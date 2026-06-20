 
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

public class Shop extends State implements Statemethods {

    private MenuButton[] buttons = new MenuButton[3];
    private UIbutton back;
    private BBbutton buy1,buy2,buy3;
    private BufferedImage backgroundImg;
    private Player player;
    public static float totalArmor;
    int purchase = 0;
    public static int val = 0;
    public Shop (Game game) {
        super(game);
        loadBackground();
        uiButtons();
        bbButtons();
    }

    private void uiButtons() {
        back = new UIbutton(100,580,2,Gamestate.SHOP);
    }
    private void bbButtons() {
        buy1 = new BBbutton(420,520,0,Gamestate.SHOP);
        buy2 = new BBbutton(670,520,0,Gamestate.SHOP);
        buy3 = new BBbutton(920,520,0,Gamestate.SHOP);
    }
 
    private void loadBackground() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.SHOP);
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
        buy1.update();
        buy2.update();
        buy3.update();
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(backgroundImg, 0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT, null);
        back.draw(g);
        buy1.draw(g);
        buy2.draw(g);
        buy3.draw(g);
       // System.out.println(val);
       // if(val == 1){
        drawTotalCoin(g);
        drawTotalArmor(g);
      //  val = 0;
      //  }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (isIn(back, e)) 
            back.setMousePressed(true);
        else if (isIn(buy1, e)) 
            buy1.setMousePressed(true);
        else if (isIn(buy2, e)) 
            buy2.setMousePressed(true);
        else if (isIn(buy3, e)) 
            buy3.setMousePressed(true);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        int totalCoins = getTotalCoinsFromDatabase();
        if (isIn(back, e)) {
        }if (back.isMousePressed()) { 
                Gamestate.state = Gamestate.MENU;
            back.resetBools();
        }
        //buy1
        else if (isIn(buy1, e)) {
        }  if (buy1.isMousePressed()) { 
           purchase = 1;
           if(totalCoins >= 100 && purchase == 1){
           JOptionPane.showMessageDialog(null, "Successfully Purchase", "Shop", JOptionPane.INFORMATION_MESSAGE);
           subtractCoinsToTotal(-100); addArmor(20);purchase = 0;}
           else{JOptionPane.showMessageDialog(null, "Not enough Coins Earned", "Shop", JOptionPane.INFORMATION_MESSAGE);}
            buy1.resetBools();
        }
        //buy2
        else if (isIn(buy2, e)) {
        }  if (buy2.isMousePressed()) {
           purchase = 1;
           if(totalCoins >= 1000 && purchase == 1){
           JOptionPane.showMessageDialog(null, "Successfully Purchase", "Shop", JOptionPane.INFORMATION_MESSAGE);
           subtractCoinsToTotal(-1000); addArmor(100);purchase = 0;}
           else{JOptionPane.showMessageDialog(null, "Not enough Coins Earned", "Shop", JOptionPane.INFORMATION_MESSAGE);}
            buy2.resetBools();
        }
        //buy3
        else if (isIn(buy3, e)) {
        }  if (buy3.isMousePressed()) { 
           purchase = 1;
           if(totalCoins >= 500 && purchase == 1){
           JOptionPane.showMessageDialog(null, "Successfully Purchase", "Shop", JOptionPane.INFORMATION_MESSAGE);
           subtractCoinsToTotal(-500); addArmor(50);purchase = 0;}
           else{JOptionPane.showMessageDialog(null, "Not enough Coins Earned", "Shop", JOptionPane.INFORMATION_MESSAGE);}
            buy3.resetBools();
        }
    }   

    @Override
    public void mouseMoved(MouseEvent e) {
        back.setMouseOver(false);
        if (isIn(back, e))
            back.setMouseOver(true);
        else if(!isIn(back, e))
            back.setMouseOver(false);
        //Buy 1
        buy1.setMouseOver(false);
        if (isIn(buy1, e))
            buy1.setMouseOver(true);
        else if(!isIn(back, e))
            buy1.setMouseOver(false);
        //Buy  2
        buy2.setMouseOver(false);
        if (isIn(buy2, e))
            buy2.setMouseOver(true);
        else if(!isIn(buy2, e))
            buy2.setMouseOver(false);
        //Buy 3
        buy3.setMouseOver(false);
        if (isIn(buy3, e))
            buy3.setMouseOver(true);
        else if(!isIn(buy3, e))
            buy3.setMouseOver(false);
    }

    @Override
    public void keyPressed(KeyEvent e) {
       
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
    private void subtractCoinsToTotal(int coinsEarned) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();

        // Retrieve the current total coins for the user
        String selectQuery = "SELECT TotalCoin FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);

        if (rs.next()) {
            int existingTotalCoins = rs.getInt("TotalCoin");
            int newTotalCoins = existingTotalCoins + coinsEarned;

            // Update the total coins
            String updateQuery = "UPDATE BMUACCOUNTS SET TotalCoin = " + newTotalCoins + " WHERE Username = '" + LOGIN.username + "'";
            st.executeUpdate(updateQuery);
            System.out.println("Total coins updated in database!");
        } else {
            // User doesn't exist, insert a new record with the earned coins as total coins
            String insertQuery = "INSERT INTO BMUACCOUNTS (Username, TotalCoins) VALUES ('" + LOGIN.username + "', " + coinsEarned + ")";
            st.executeUpdate(insertQuery);
            System.out.println("New record inserted into database with earned coins as total coins!");
        }
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update/insert total coins in database!");
        e.printStackTrace();
    }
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
private void drawTotalCoin(Graphics g) {
        // Get total score from database
        int totalCoin = getTotalCoinsFromDatabase();

        // Set font and color for drawing
        
        g.setFont(new Font("Arial", Font.BOLD, 30));

        // Draw the score at (x, y) position
    g.setColor(Color.BLACK);
    g.drawString(" "+totalCoin, 150 - 1, 58 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.YELLOW);
    g.drawString(" "+totalCoin, 150 + 1, 58 + 1); // Draw score text with white shadow
        
    }
private void drawTotalArmor(Graphics g) {
        // Get total score from database
        totalArmor = getArmorFromDatabase();

        // Set font and color for drawing
        
        g.setFont(new Font("Arial", Font.BOLD, 40));

        // Draw the score at (x, y) position
    g.setColor(Color.BLACK);
    g.drawString("Armor: "+totalArmor, 950 - 1, 70 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.LIGHT_GRAY);
    g.drawString("Armor: "+totalArmor, 950 + 1, 70 + 1); // Draw score text with white shadow
        
    }
private void addArmor(float armor) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();

        // Retrieve the current total coins for the user
        String selectQuery = "SELECT Armor FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);

        if (rs.next()) {
            int existingArmor = rs.getInt("Armor");
            float newTotalArmor = existingArmor + armor;
            //if(newTotalArmor<=100){
            if (newTotalArmor > 100) {
                newTotalArmor = 100;
            }
            // Update the total armor
            String updateQuery = "UPDATE BMUACCOUNTS SET Armor = " + newTotalArmor + " WHERE Username = '" + LOGIN.username + "'";
            st.executeUpdate(updateQuery);
            System.out.println("Total coins updated in database!");//}
        } else {
            // User doesn't exist, insert a new record with the earned coins as total coins
            String insertQuery = "INSERT INTO BMUACCOUNTS (Username, Armor) VALUES ('" + LOGIN.username + "', " + armor + ")";
            st.executeUpdate(insertQuery);
            System.out.println("New record inserted into database with earned armor as total armor");
        }
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update/insert total armor in database!");
        e.printStackTrace();
    }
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
     //   System.out.println("Shop Armor: "+armor);
        return armor;
    }
  }
/*package gamestates;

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
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.ScrollBarUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import ui.BBbutton;
import ui.UIbutton;

public class Shop extends State implements Statemethods {

    private MenuButton[] buttons = new MenuButton[3];
    private UIbutton back;
    private BBbutton buy1, buy2, buy3;
    private BufferedImage backgroundImg;
    private Player player;
    public static float totalArmor;
    private int purchase = 0;
    public static int val = 0;

    // Declare JTextFields for displaying coins and armor
    private JTextField coinTextField;
    private JTextField armorTextField;

    public Shop(Game game) {
        super(game);
        loadBackground();
        uiButtons();
        bbButtons();

        // Initialize JTextFields
        initTextFields();
    }

    private void uiButtons() {
        back = new UIbutton(100, 580, 2, Gamestate.SHOP);
    }

    private void bbButtons() {
        buy1 = new BBbutton(420, 520, 0, Gamestate.SHOP);
        buy2 = new BBbutton(670, 520, 0, Gamestate.SHOP);
        buy3 = new BBbutton(920, 520, 0, Gamestate.SHOP);
    }

    private void loadBackground() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.SHOP);
    }

    private void initTextFields() {
        coinTextField = new JTextField();
        armorTextField = new JTextField();

        coinTextField.setBounds(100, 20, 200, 30);
        armorTextField.setBounds(100, 60, 200, 30);

        coinTextField.setEditable(false);
        armorTextField.setEditable(false);

        GamePanel.getInstance().add(coinTextField);
        GamePanel.getInstance().add(armorTextField);

        updateTextFields();
    }

    private void updateTextFields() {
        int totalCoins = getTotalCoinsFromDatabase();
        float totalArmor = getArmorFromDatabase();

        coinTextField.setText("Total Coins: " + totalCoins);
        armorTextField.setText("Total Armor: " + totalArmor);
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
        buy1.update();
        buy2.update();
        buy3.update();
        updateTextFields(); // Update the text fields every update cycle
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(backgroundImg, 0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT, null);
        back.draw(g);
        buy1.draw(g);
        buy2.draw(g);
        buy3.draw(g);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (isIn(back, e))
            back.setMousePressed(true);
        else if (isIn(buy1, e))
            buy1.setMousePressed(true);
        else if (isIn(buy2, e))
            buy2.setMousePressed(true);
        else if (isIn(buy3, e))
            buy3.setMousePressed(true);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        int totalCoins = getTotalCoinsFromDatabase();
        if (isIn(back, e)) {
            if (back.isMousePressed()) {
                Gamestate.state = Gamestate.MENU;
                back.resetBools();
            }
        } else if (isIn(buy1, e)) {
            if (buy1.isMousePressed()) {
                purchase = 1;
                if (totalCoins >= 100 && purchase == 1) {
                    JOptionPane.showMessageDialog(null, "Successfully Purchased", "Shop", JOptionPane.INFORMATION_MESSAGE);
                    subtractCoinsToTotal(-100);
                    addArmor(20);
                    purchase = 0;
                } else {
                    JOptionPane.showMessageDialog(null, "Not enough Coins Earned", "Shop", JOptionPane.INFORMATION_MESSAGE);
                }
                buy1.resetBools();
            }
        } else if (isIn(buy2, e)) {
            if (buy2.isMousePressed()) {
                purchase = 1;
                if (totalCoins >= 1000 && purchase == 1) {
                    JOptionPane.showMessageDialog(null, "Successfully Purchased", "Shop", JOptionPane.INFORMATION_MESSAGE);
                    subtractCoinsToTotal(-1000);
                    addArmor(100);
                    purchase = 0;
                } else {
                    JOptionPane.showMessageDialog(null, "Not enough Coins Earned", "Shop", JOptionPane.INFORMATION_MESSAGE);
                }
                buy2.resetBools();
            }
        } else if (isIn(buy3, e)) {
            if (buy3.isMousePressed()) {
                purchase = 1;
                if (totalCoins >= 500 && purchase == 1) {
                    JOptionPane.showMessageDialog(null, "Successfully Purchased", "Shop", JOptionPane.INFORMATION_MESSAGE);
                    subtractCoinsToTotal(-500);
                    addArmor(50);
                    purchase = 0;
                } else {
                    JOptionPane.showMessageDialog(null, "Not enough Coins Earned", "Shop", JOptionPane.INFORMATION_MESSAGE);
                }
                buy3.resetBools();
            }
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        back.setMouseOver(false);
        if (isIn(back, e))
            back.setMouseOver(true);
        else if (!isIn(back, e))
            back.setMouseOver(false);

        buy1.setMouseOver(false);
        if (isIn(buy1, e))
            buy1.setMouseOver(true);
        else if (!isIn(buy1, e))
            buy1.setMouseOver(false;

        buy2.setMouseOver(false);
        if (isIn(buy2, e))
            buy2.setMouseOver(true);
        else if (!isIn(buy2, e))
            buy2.setMouseOver(false;

        buy3.setMouseOver(false);
        if (isIn(buy3, e))
            buy3.setMouseOver(true);
        else if (!isIn(buy3, e))
            buy3.setMouseOver(false;
    }

    @Override
    public void keyPressed(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    private void subtractCoinsToTotal(int coinsEarned) {
        try {
            Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
            Statement st = con.createStatement();

            String selectQuery = "SELECT TotalCoin FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
            ResultSet rs = st.executeQuery(selectQuery);

            if (rs.next()) {
                int existingTotalCoins = rs.getInt("TotalCoin");
                int newTotalCoins = existingTotalCoins + coinsEarned;

                String updateQuery = "UPDATE BMUACCOUNTS SET TotalCoin = " + newTotalCoins + " WHERE Username = '" + LOGIN.username + "'";
                st.executeUpdate(updateQuery);
                System.out.println("Total coins updated in database!");
            } else {
                String insertQuery = "INSERT INTO BMUACCOUNTS (Username, TotalCoin) VALUES ('" + LOGIN.username + "', " + coinsEarned + ")";
                st.executeUpdate(insertQuery);
                System.out.println("New record inserted into database with earned coins as total coins!");
            }
            rs.close();
            con.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Failed to update/insert total coins in database!");
            e.printStackTrace();
        }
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

    private void addArmor(float armor) {
        try {
            Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
            Statement st = con.createStatement();

            String selectQuery = "SELECT Armor FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
            ResultSet rs = st.executeQuery(selectQuery);

            if (rs.next()) {
                int existingArmor = rs.getInt("Armor");
                float newTotalArmor = existingArmor + armor;

                String updateQuery = "UPDATE BMUACCOUNTS SET Armor = " + newTotalArmor + " WHERE Username = '" + LOGIN.username + "'";
                st.executeUpdate(updateQuery);
                System.out.println("Total armor updated in database!");
            } else {
                String insertQuery = "INSERT INTO BMUACCOUNTS (Username, Armor) VALUES ('" + LOGIN.username + "', " + armor + ")";
                st.executeUpdate(insertQuery);
                System.out.println("New record inserted into database with earned armor as total armor!");
            }
            rs.close();
            con.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Failed to update/insert total armor in database!");
            e.printStackTrace();
        }
    }

    private float getArmorFromDatabase() {
        float armor = 0;
        try {
            Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
            Statement st = con.createStatement();
            String selectQuery = "SELECT Armor FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
            ResultSet rs = st.executeQuery(selectQuery);

            if (rs.next()) {
                armor = rs.getFloat("Armor");
            }
            rs.close();
            con.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Failed to retrieve armor from database!");
            e.printStackTrace();
        }
        return armor;
    }
}*/

