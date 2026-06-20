
package gamestates;
import build.me.up.group.project.Game;
import build.me.up.group.project.GamePanel;
import build.me.up.group.project.LOGIN;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList; // Add this import statement
import java.util.HashMap;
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
import java.util.Collections;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.ScrollBarUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import ui.Lbutton;
import ui.UIbutton;

public class Leaderboard extends State implements Statemethods {

    private MenuButton[] buttons = new MenuButton[3];
    private UIbutton back;
    private Lbutton hard,expert;
    private BufferedImage backgroundImg;
    private Player player;
    private JTextArea textArea; 
    private JScrollPane scrollPane;
    // Declare scrollBarUI at the class level
    private ScrollBarUI scrollBarUI;
    public static int val = 0;
    public Leaderboard(Game game) {
        super(game);
        loadBackground();
        uiButtons();
        LButtons();
        initTextArea(); // Initialize JTextArea
        customizeScrollBar(); // Customize scrollbar in the constructor
        addToGamePanel();
    }

    private void uiButtons() {
        back = new UIbutton(100,580,2,Gamestate.LEADERBOARD);
    }
    private void LButtons() {
        hard = new Lbutton(670,600,1,Gamestate.LEADERBOARD);
        expert = new Lbutton(1150,600,2,Gamestate.LEADERBOARD);    
    }
    private void loadBackground() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.L1);
    }
private void initTextArea() {
    textArea = new JTextArea(50, 50); // Example size
    textArea.setEditable(false);
    
    // Add some text to the JTextArea
    appendUserScoresFromDatabase();

    // Set the font for the text
    Font font = new Font("Arial", Font.PLAIN, 24); // Example font (Arial, plain, size 14)
    textArea.setFont(font);

    scrollPane = new JScrollPane(textArea);
    scrollPane.setBounds(80, 330, 1080, 260); 
    scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER); // To prevent horizontal scrollbar from appearing

    // Customize scrollbar appearance
    scrollPane.getVerticalScrollBar().setUI(scrollBarUI);
}


    private boolean isIn(UIbutton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }
    private boolean isIn(Lbutton b, MouseEvent e) {
        return b.getBounds().contains(e.getX(), e.getY());
    }
    
    @Override
    public void update() {
        back.update();
        hard.update();
        expert.update();
        getTotalEasyScoreFromDatabase();
        if(val == 0){
        appendUserScoresFromDatabase(); 
        val = 1;
        }
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(backgroundImg, 0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT, null);
        back.draw(g);  
        hard.draw(g);
        expert.draw(g);
        addToGamePanel();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (isIn(back, e)) 
            back.setMousePressed(true);
        else if (isIn(hard, e)) 
            hard.setMousePressed(true);
        else if (isIn(expert, e)) 
            expert.setMousePressed(true);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (isIn(back, e)) 
        
            if (back.isMousePressed()) { 
                Gamestate.state = Gamestate.MENU;
        GamePanel gamePanel = game.getGamePanel();
        if (Gamestate.state == Gamestate.MENU) {
        if (gamePanel.isAncestorOf(scrollPane)) {
            gamePanel.remove(scrollPane);
            gamePanel.updateGame();
        }
            }
            back.resetBools();
        }
             if (isIn(hard, e)) 
            if (hard.isMousePressed()) { 
                Gamestate.state = Gamestate.HLEADERBOARD;
        GamePanel gamePanel = game.getGamePanel();
        if (Gamestate.state == Gamestate.HLEADERBOARD) {
        if (gamePanel.isAncestorOf(scrollPane)) {
            gamePanel.remove(scrollPane);
            gamePanel.updateGame();
        }
            }      
            hard.resetBools();
        }
    
           if (isIn(expert, e))       
        if (expert.isMousePressed()) { 
                Gamestate.state = Gamestate.ELEADERBOARD;
        GamePanel gamePanel = game.getGamePanel();
        if (Gamestate.state == Gamestate.ELEADERBOARD) {
        if (gamePanel.isAncestorOf(scrollPane)) {
            gamePanel.remove(scrollPane);
            gamePanel.updateGame();
        }
            }
           expert.resetBools();
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        back.setMouseOver(false);
        if (isIn(back, e)){
            back.setMouseOver(true);}
        else if(!isIn(back, e)){
            back.setMouseOver(false);}
        
         hard.setMouseOver(false);
        if (isIn(hard, e)){
            hard.setMouseOver(true);}
        else if(!isIn(hard, e)){
            hard.setMouseOver(false);}
        
         expert.setMouseOver(false);
        if (isIn(expert, e)){
            expert.setMouseOver(true);}
        else if(!isIn(expert, e)){
            expert.setMouseOver(false);}
    }

    @Override
    public void keyPressed(KeyEvent e) {
       
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

  private void addToGamePanel() {
    GamePanel gamePanel = game.getGamePanel(); // Move the initialization here

    if (Gamestate.state == Gamestate.LEADERBOARD) { 
        if (!gamePanel.isAncestorOf(scrollPane)) {
            gamePanel.add(scrollPane);
            scrollPane.getVerticalScrollBar().setUI(scrollBarUI);
            gamePanel.updateGame();
        }
    } else if (Gamestate.state == Gamestate.MENU) {
        if (gamePanel.isAncestorOf(scrollPane)) {
            gamePanel.remove(scrollPane);
            gamePanel.updateGame();
        }
    }
}
    private void customizeScrollBar() {
        scrollBarUI = new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                thumbColor = new ColorUIResource(139, 90, 43);
                trackColor = new ColorUIResource(255, 255, 255);
            }

            @Override
            protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
                g.setColor(thumbColor);
                ((Graphics2D) g).fill(thumbBounds);
            }

            @Override
            protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
                g.setColor(trackColor);
                ((Graphics2D) g).fill(trackBounds);
            }
        };
    
}
 
/*private void appendUserScoresFromDatabase() {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();

        // Retrieve usernames and total easy scores from the database
        String selectQuery = "SELECT Username, TotalEasy FROM BMUACCOUNTS";
        ResultSet rs = st.executeQuery(selectQuery);

        // Create a HashMap to store usernames and scores
        HashMap<Integer, ArrayList<String>> leaderboard = new HashMap<>();

        // Populate the HashMap with usernames and scores
        while (rs.next()) {
            String username = rs.getString("Username");
            int totalEasyScore = rs.getInt("TotalEasy");
            
            // Check if the score already exists in the HashMap
            if (!leaderboard.containsKey(totalEasyScore)) {
                leaderboard.put(totalEasyScore, new ArrayList<>());
            }
            
            // Add the username to the list of usernames with the same score
            leaderboard.get(totalEasyScore).add(username);
        }

        // Sort the HashMap by keys in descending order
        ArrayList<Integer> sortedKeys = new ArrayList<>(leaderboard.keySet());
        Collections.sort(sortedKeys, Collections.reverseOrder());

        // Clear the existing content of the JTextArea
        textArea.setText("");

        // Append usernames and total easy scores to JTextArea
        for (int totalEasyScore : sortedKeys) {
            ArrayList<String> usernames = leaderboard.get(totalEasyScore);
            
            // Append each username with the same score
            for (String username : usernames) {
                textArea.append("      " + username + "                                                                   " + totalEasyScore + "\n\n");
            }
        }
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to retrieve user scores from database!");
        e.printStackTrace();
    }
}*/
    private void appendUserScoresFromDatabase() {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();

        // Retrieve usernames and total easy scores from the database
        String selectQuery = "SELECT Username, TotalEasy FROM BMUACCOUNTS";
        ResultSet rs = st.executeQuery(selectQuery);

        // Create a HashMap to store usernames and scores
        HashMap<Integer, ArrayList<String>> leaderboard = new HashMap<>();

        // Populate the HashMap with usernames and scores
        while (rs.next()) {
            String username = rs.getString("Username");
            int totalEasyScore = rs.getInt("TotalEasy");
            
            // Check if the score already exists in the HashMap
            if (!leaderboard.containsKey(totalEasyScore)) {
                leaderboard.put(totalEasyScore, new ArrayList<>());
            }
            
            // Add the username to the list of usernames with the same score
            leaderboard.get(totalEasyScore).add(username);
        }

        // Sort the HashMap by keys in descending order
        ArrayList<Integer> sortedKeys = new ArrayList<>(leaderboard.keySet());
        Collections.sort(sortedKeys, Collections.reverseOrder());

        // Clear the existing content of the JTextArea
        textArea.setText("");

        // Append usernames and total easy scores to JTextArea
       for (int totalEasyScore : sortedKeys) {
            ArrayList<String> usernames = leaderboard.get(totalEasyScore);
            
            // Append each username with the same score
            for (String username : usernames) {
                // Format the total easy score to have a consistent width using tabs
                String formattedScore = String.format("%-10d", totalEasyScore);
                textArea.append("      " + username + "\t\t\t\t" + formattedScore + "\n\n");
            }
        }
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to retrieve user scores from database!");
        e.printStackTrace();
    }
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
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to retrieve or update total easy score from database!");
        e.printStackTrace();
    }
    return totalEasyScore;
}

}

/*import build.me.up.group.project.Game;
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
import java.util.ArrayList;
import java.util.Random;
import ui.UIbutton;

public class Leaderboard extends State implements Statemethods {

    private MenuButton[] buttons = new MenuButton[3];
    private UIbutton back;
    private BufferedImage backgroundImg;
    private Player player;

   // private ArrayList<Firefly> fireflies;
    public Leaderboard(Game game) {
        super(game);
        uiButtons();
        loadBackgorund();
    }

 
     private void uiButtons() {
        back = new UIbutton(100,580,2,Gamestate.LEADERBOARD);
    }


    private void loadBackgorund() {
        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.LEADERBOARD_BG);
    }
    @Override
    public void update() {
        back.update();
    }
    private boolean isIn(UIbutton b, MouseEvent e) {
		return b.getBounds().contains(e.getX(), e.getY());
    }
    @Override
    public void draw(Graphics g) {
        g.drawImage(backgroundImg, 0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT, null);
        back.draw(g);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
            if (isIn(back,e)) 
                back.setMousePressed(true);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
       if (isIn(back, e)) {
		if (back.isMousePressed()) {			
		Gamestate.state = Gamestate.MENU;
			}
        back.resetBools();
    }
    }
    @Override
    public void mouseMoved(MouseEvent e) {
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
 
}*/