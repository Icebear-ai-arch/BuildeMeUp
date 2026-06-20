package build.me.up.group.project;

import gamestates.Gamestate;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class LOGIN extends JFrame implements ActionListener, ItemListener {

    JFrame Frame = new JFrame();
    JPanel Panel = new JPanel();
    JLabel Username = new JLabel("Username:");
    JTextField usernameField = new JTextField();
    JLabel Password = new JLabel("Password:");
    JPasswordField passwordField = new JPasswordField();
    JCheckBox showPasswordCheckBox = new JCheckBox("Show Password");
    JButton loginButton = new JButton("Login");
    JButton createAccountButton = new JButton("Create Account");
    JLabel Bg,character;
    JButton backButton = new JButton("Back");
    public static String username;
    public static String password;

    public LOGIN() {
        ImageIcon characterImage = new ImageIcon("C:\\Users\\justf\\Downloads\\character_armored.gif"); // Change "your_image_path.jpg" to the path of your image
        character = new JLabel(characterImage);
        character.setBounds(700, 300, 300, 300);
        add(character);
        ImageIcon backgroundImage = new ImageIcon("C:\\Users\\justf\\Downloads\\LOGIN_BG(1).png"); // Change "your_image_path.jpg" to the path of your image
        Bg = new JLabel(backgroundImage);
        Bg.setBounds(0, 0, 1248, 672);
        add(Bg);
        
        
        
        Font font = new Font("Arial", Font.BOLD, 15);

        Username.setBounds(450, 200, 300, 100);
        Username.setFont(font);
        Username.setForeground(Color.black);
        Bg.add(Username);

        usernameField.setBounds(550, 235, 200, 30);
        usernameField.setBackground(Color.WHITE);
        Bg.add(usernameField);

        Password.setBounds(450, 250, 300, 100);
        Password.setFont(font);
        Password.setForeground(Color.black);
        Bg.add(Password);

        passwordField.setBounds(550, 285, 200, 30);
        Bg.add(passwordField);

        showPasswordCheckBox.setBounds(550, 320, 150, 25);
        showPasswordCheckBox.addItemListener(this); // Add ItemListener
        showPasswordCheckBox.setOpaque(false);
        Bg.add(showPasswordCheckBox);

        loginButton.setBounds(480, 370, 80, 30);
        loginButton.setFocusable(false); 
        loginButton.addActionListener(this); // Adding ActionListener
        Bg.add(loginButton);

        createAccountButton.setBounds(630, 370, 130, 30);
        createAccountButton.setFocusable(false); 
        createAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            new SIGNUP();
            dispose();
            }
        });
        Bg.add(createAccountButton);
        
        backButton.setBounds(580, 500, 80, 30); 
        backButton.setFocusable(false); 
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); 
            }
        });
        Bg.add(backButton);
        
       
        
        setSize(backgroundImage.getIconWidth(), backgroundImage.getIconHeight());
        Panel.setBackground(Color.white);
        Panel.setSize(1248, 672);
        add(Panel);

        setSize(1248, 672);
        setDefaultCloseOperation(EXIT_ON_CLOSE); // Changed from Frame.EXIT_ON_CLOSE
        setLocationRelativeTo(null);
        setLayout(null);
        setVisible(true);
    }
      

    @Override
   public void actionPerformed(ActionEvent e) {
    if (e.getSource() == loginButton) {
        username = usernameField.getText();
        password = String.valueOf(passwordField.getPassword());

        // Check if the username and password match an existing account in the database
        try {
            Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");

            String query = "SELECT * FROM BMUACCOUNTS WHERE Username='" + username + "' AND Password='" + password + "'";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            if (rs.next()) {
                // Login successful
                System.out.println("Login successful!");
                Gamestate.state = Gamestate.MENU;
           } else {
                    // Login failed
                        JOptionPane.showMessageDialog(this, "     Incorrect username or password. \n "
                                                               + "Create an account first or Please try again.");          
                }


            // Close the database connection and resources
            rs.close();
            st.close();
            con.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            // Handle database connection errors
        }
        
        // Close the login window after processing the login attempt
        dispose();
    } else if (e.getSource() == createAccountButton) {
        // Open the create account window or dialog here
        new SIGNUP();
        dispose();
    }
}

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getSource() == showPasswordCheckBox) {
            if (showPasswordCheckBox.isSelected()) {
                passwordField.setEchoChar((char) 0); // Show characters
            } else {
                passwordField.setEchoChar('*'); // Mask characters
            }
        }
    }

   /* public static void main(String[] args) {
        new LOGIN();
    }*/
}
