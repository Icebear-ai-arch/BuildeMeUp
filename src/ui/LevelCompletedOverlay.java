package ui;

import audio.AudioPlayer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import gamestates.Gamestate;
import gamestates.Playing;
import build.me.up.group.project.Game;
import build.me.up.group.project.LOGIN;
import entities.Player;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import utilz.LoadSave;
import static utilz.Constants.UI.URMButton.*;

public class LevelCompletedOverlay {

	private Playing playing;
	private UrmButton menu, next;
	private BufferedImage img;
	private int bgX, bgY, bgW, bgH;

	public LevelCompletedOverlay(Playing playing) {
		this.playing = playing;
		initImg();
		initButtons();
	}

	private void initButtons() {
		int menuX = (int) (330 * Game.SCALE);
		int nextX = (int) (445 * Game.SCALE);
		int y = (int) (195 * Game.SCALE)+100;
		next = new UrmButton(nextX, y, URM_SIZE, URM_SIZE, 0);
		menu = new UrmButton(menuX, y, URM_SIZE, URM_SIZE, 2);
	}

	private void initImg() {
		img = LoadSave.GetSpriteAtlas(LoadSave.COMPLETED_IMG);
		bgW = (int) (img.getWidth() * Game.SCALE)-700;
		bgH = (int) (img.getHeight() * Game.SCALE)-420;
		bgX = Game.GAME_WIDTH / 2 - bgW / 2;
		bgY = (int) (75 * Game.SCALE);
	}

	public void draw(Graphics g) {
		
		g.setColor(new Color(0, 0, 0, 200));
		g.fillRect(0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT);

		g.drawImage(img, bgX, bgY, bgW, bgH, null);
                
                
    g.setColor(Color.BLACK);
    g.setFont(new Font("Arial", Font.BOLD, 40)); // Set font to bold Arial with size 30
    String coinText = ""+ Player.totalCoin;
    String scoreText = "" + Player.TotalScore;

    // Draw coin text
    g.drawString(scoreText,640 - 1, 330 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.WHITE);
    g.drawString(scoreText,640 + 1, 330 + 1); // Draw coin text with yellow shadow
    
    // Draw score text
    g.setColor(Color.BLACK);
    g.drawString(coinText, 640 - 1, 370 - 1); // Draw string with black border, offset by -1 in both x and y
    g.setColor(Color.YELLOW);
    g.drawString(coinText, 640 + 1, 370 + 1); // Draw score text with white shadow
    
		next.draw(g);
		menu.draw(g);
                //EASYLEVELS
                if(Countdown.level == 1){
                 insertScoreIntoDatabaselevel1(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 2){
                 insertScoreIntoDatabaselevel2(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 3){
                 insertScoreIntoDatabaselevel3(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 4){
                 insertScoreIntoDatabaselevel4(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 5){
                 insertScoreIntoDatabaselevel5(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                
                //HARDLEVELS
                if(Countdown.level == 6){
                 insertScoreIntoDatabasehardlevel1(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 7){
                 insertScoreIntoDatabasehardlevel2(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 8){
                 insertScoreIntoDatabasehardlevel3(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 9){
                 insertScoreIntoDatabasehardlevel4(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 10){
                 insertScoreIntoDatabasehardlevel5(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 11){
                 insertScoreIntoDatabasehardlevel6(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 12){
                 insertScoreIntoDatabasehardlevel7(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                
                //EXPERTLEVELS
                if(Countdown.level == 13){
                 insertScoreIntoDatabaseexpertlevel1(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 14){
                 insertScoreIntoDatabaseexpertlevel2(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 15){
                 insertScoreIntoDatabaseexpertlevel3(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 16){
                 insertScoreIntoDatabaseexpertlevel4(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 17){
                 insertScoreIntoDatabaseexpertlevel5(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 18){
                 insertScoreIntoDatabaseexpertlevel6(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 19){
                 insertScoreIntoDatabaseexpertlevel7(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 20){
                 insertScoreIntoDatabaseexpertlevel8(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 21){
                 insertScoreIntoDatabaseexpertlevel9(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                }
                if(Countdown.level == 22){
                 insertScoreIntoDatabaseexpertlevel10(Player.TotalScore);
                 addCoinsToTotal(Player.totalCoin);
                 Armor(Player.currentDef);
                 Countdown.level = 0;
                 
                }
	}

	public void update() {
		next.update();
		menu.update();
	}

	private boolean isIn(UrmButton b, MouseEvent e) {
		return b.getBounds().contains(e.getX(), e.getY());
	}

	public void mouseMoved(MouseEvent e) {
		next.setMouseOver(false);
		menu.setMouseOver(false);

		if (isIn(menu, e))
			menu.setMouseOver(true);
		else if (isIn(next, e))
			next.setMouseOver(true);
	}

	public void mouseReleased(MouseEvent e) {
		if (isIn(menu, e)) {                    
			if (menu.isMousePressed()) {
                                playing.resetAll();
				Gamestate.state = Gamestate.MENU;
                                playing.getGame().getAudioPlayer().playSong(AudioPlayer.BACKGROUNDSOUND );
                                
			}
		} else if (isIn(next, e))
			    if (next.isMousePressed()) {        
                            if(Playing.Easylevel==true){
                            playing.resetAll();
                            playing.setGamestate(Gamestate.EASYLEVELS);
                            Playing.Easylevel = true;
                            }
                            if(Playing.Hardlevel==true){
                            playing.resetAll();
                            playing.setGamestate(Gamestate.HARDLEVELS);
                            Playing.Hardlevel = true;
                            }
                            if(Playing.Expertlevel==true){
                            playing.resetAll();
                            playing.setGamestate(Gamestate.EXPERTLEVELS);
                            Playing.Expertlevel = true;
                            }
                            if(Countdown.level10 == 1){
                            playing.getGame().getAudioPlayer().playSong(AudioPlayer.BACKGROUNDSOUND);   
                            playing.setGamestate(Gamestate.CH6);
                            playing.resetAll();
                            Countdown.level10 = 2;
                            }
			        //playing.loadNextLevel();
				//playing.getGame().getAudioPlayer().setLevelSong(playing.getLevelManager().getLevelIndex());
			}

		menu.resetBools();
		next.resetBools();
	}

	public void mousePressed(MouseEvent e) {
		if (isIn(menu, e))
			menu.setMousePressed(true);
		else if (isIn(next, e))
			next.setMousePressed(true);
	}
        //EASYLEVELS
        //LEVEL 1
        private void insertScoreIntoDatabaselevel1(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Easylevel1Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Easylevel1Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Easylevel1Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Easylevel1Score column!");
    } else {
        System.out.println("no update");
    }
}      
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
}
        //LEVEL 2
        private void insertScoreIntoDatabaselevel2(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Easylevel2Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Easylevel2Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Easylevel2Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Easylevel2Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
}
        //LEVEL 3
        private void insertScoreIntoDatabaselevel3(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Easylevel3Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Easylevel3Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Easylevel3Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Easylevel3Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
}
        //LEVEL 4
        private void insertScoreIntoDatabaselevel4(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Easylevel4Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Easylevel4Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Easylevel4Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Easylevel4Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
}
        //LEVEL 5
        private void insertScoreIntoDatabaselevel5(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Easylevel5Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Easylevel5Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Easylevel5Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Easylevel5Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
}
            
            
            
            
            
            
    //HARDLEVELS
    //LEVEL 1
    private void insertScoreIntoDatabasehardlevel1(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Hardlevel1Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Hardlevel1Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Hardlevel1Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Hardlevel1Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    //LEVEL 2
    private void insertScoreIntoDatabasehardlevel2(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Hardlevel2Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Hardlevel2Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Hardlevel2Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Hardlevel2Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    //LEVEL 3
    private void insertScoreIntoDatabasehardlevel3(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Hardlevel3Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Hardlevel3Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Hardlevel3Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Hardlevel3Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    //LEVEL 4
    private void insertScoreIntoDatabasehardlevel4(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Hardlevel4Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Hardlevel4Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Hardlevel4Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Hardlevel4Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
    //LEVEL 5
    private void insertScoreIntoDatabasehardlevel5(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Hardlevel5Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Hardlevel5Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Hardlevel5Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Hardlevel5Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
    //LEVEL 6
    private void insertScoreIntoDatabasehardlevel6(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Hardlevel6Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Hardlevel6Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Hardlevel6Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Hardlevel6Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
    //LEVEL 7
    private void insertScoreIntoDatabasehardlevel7(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Hardlevel7Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Hardlevel7Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Hardlevel7Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Hardlevel7Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
    
    
    
    
    
    //EXPERTLEVELS
    //LEVEL 1
    private void insertScoreIntoDatabaseexpertlevel1(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Expertlevel1Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Expertlevel1Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Expertlevel1Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Expertlevel1Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
    //LEVEL 2
    private void insertScoreIntoDatabaseexpertlevel2(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Expertlevel2Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Expertlevel2Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Expertlevel2Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Expertlevel2Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
    //LEVEL 3
    private void insertScoreIntoDatabaseexpertlevel3(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Expertlevel3Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Expertlevel3Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Expertlevel3Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Expertlevel3Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
    //LEVEL 4
    private void insertScoreIntoDatabaseexpertlevel4(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Expertlevel4Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Expertlevel4Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Expertlevel4Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Expertlevel4Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
    //LEVEL 5
    private void insertScoreIntoDatabaseexpertlevel5(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Expertlevel5Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Expertlevel5Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Expertlevel5Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Expertlevel5Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
    //LEVEL 6
    private void insertScoreIntoDatabaseexpertlevel6(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Expertlevel6Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Expertlevel6Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Expertlevel6Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Expertlevel6Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
    //LEVEL 7
    private void insertScoreIntoDatabaseexpertlevel7(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Expertlevel7Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Expertlevel7Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Expertlevel7Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Expertlevel7Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
    //LEVEL 8
    private void insertScoreIntoDatabaseexpertlevel8(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Expertlevel8Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Expertlevel8Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Expertlevel8Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Expertlevel8Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
    //LEVEL 9
    private void insertScoreIntoDatabaseexpertlevel9(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Expertlevel9Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Expertlevel9Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Expertlevel9Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Expertlevel9Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
    //LEVEL 10
    private void insertScoreIntoDatabaseexpertlevel10(int score) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();
        String selectQuery = "SELECT Expertlevel10Score FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);
        if (rs.next()) {
    int existingScore = rs.getInt("Expertlevel10Score");
    if (score > existingScore || existingScore == 0) {
        String updateQuery = "UPDATE BMUACCOUNTS SET Expertlevel10Score = " + score + " WHERE Username = '" + LOGIN.username + "'";
        st.executeUpdate(updateQuery);
        System.out.println("Score updated in Expertlevel10Score column!");
    } else {
        System.out.println("no update");
    }
}
        rs.close();
        con.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Failed to update score in database!");
        e.printStackTrace();
    }
    
}
    
 
    //TOTAL COINS
    private void addCoinsToTotal(int coinsEarned) {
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
    private void Armor(float armor) {
    try {
        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
        Statement st = con.createStatement();

        // Retrieve the current total coins for the user
        String selectQuery = "SELECT Armor FROM BMUACCOUNTS WHERE Username = '" + LOGIN.username + "'";
        ResultSet rs = st.executeQuery(selectQuery);

        if (rs.next()) {
      //      int existingArmor = rs.getInt("Armor");
            float newTotalArmor = armor;

            // Update the total coins
            String updateQuery = "UPDATE BMUACCOUNTS SET Armor = " + newTotalArmor + " WHERE Username = '" + LOGIN.username + "'";
            st.executeUpdate(updateQuery);
            System.out.println("Total armor updated in database!");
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

}



