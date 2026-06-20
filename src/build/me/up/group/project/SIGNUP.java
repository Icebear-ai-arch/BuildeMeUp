
/*package build.me.up.group.project;

import javax.swing.JFrame;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.*;
import java.sql.SQLException;
import java.sql.Statement;


public class SIGNUP extends JFrame {
    JFrame frame = new JFrame();
    JPanel panel = new JPanel();
    JLabel nicknameLabel = new JLabel("Nickname:");
    JTextField nicknameField = new JTextField();
    JLabel ageLabel = new JLabel("Age:");
    JTextField ageField = new JTextField();
    JLabel usernameLabel = new JLabel("Username:");
    JTextField usernameField = new JTextField();
    JLabel passwordLabel = new JLabel("Password:");
    JPasswordField passwordField = new JPasswordField();
    JButton signupButton = new JButton("Sign Up");
    JLabel Already = new JLabel("Already have an Account? ");
    JButton Login = new JButton("Login");
    JLabel Bg,character;
    JButton backButton = new JButton("Back");
    public static String nickname;
    public static int age;
    public static String username;
    public static String password;
    
    public SIGNUP() {
        
        ImageIcon characterImage = new ImageIcon("C:\\Users\\justf\\Downloads\\character_normal.gif"); // Change "your_image_path.jpg" to the path of your image
        character = new JLabel(characterImage);
        character.setBounds(700, 300, 300, 300);
        add(character);
        ImageIcon backgroundImage = new ImageIcon("C:\\Users\\justf\\Downloads\\SIGNUP_BG.png"); // Change the path to your image
        Bg = new JLabel(backgroundImage);
        Bg.setBounds(0, 0, 1248,672);
        add(Bg);
       
        
        Font font = new Font("Arial", Font.BOLD, 15);
        Font font1 = new Font("Arial", Font.BOLD, 10);
       

        nicknameLabel.setBounds(450, 200, 100, 30);
        nicknameLabel.setFont(font);
        Bg.add(nicknameLabel);

        nicknameField.setBounds(550, 200, 200, 30);
       Bg.add(nicknameField);

        ageLabel.setBounds(450, 250, 100, 30);
        ageLabel.setFont(font);
        Bg.add(ageLabel);

        ageField.setBounds(550, 250, 200, 30);
        Bg.add(ageField);

        usernameLabel.setBounds(450, 300, 100, 30);
        usernameLabel.setFont(font);
        Bg.add(usernameLabel);

        usernameField.setBounds(550, 300, 200, 30);
        Bg.add(usernameField);

        passwordLabel.setBounds(450, 350, 100, 30);
        passwordLabel.setFont(font);
        Bg.add(passwordLabel);

        passwordField.setBounds(550, 350, 200, 30);
        Bg.add(passwordField);

        signupButton.setBounds(600, 400, 100, 30);
       signupButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == signupButton) {
            nickname = nicknameField.getText();
            // Validate and parse age text to an integer
            int ageValue;
            try {
                ageValue = Integer.parseInt(ageField.getText());
                if (ageValue < 13) {
                    JOptionPane.showMessageDialog(frame, "You must be 13 years or older to sign up.");
                    return; // Stop further execution
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid age (numeric value).");
                return; // Stop further execution
            }
            username = usernameField.getText();
            password = String.valueOf(passwordField.getPassword());
            
            try {
                Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");
                
              //  String User = "INSERT INTO BMUACCOUNTS(Nickname,Age,Username,Password) values ('"+ nickname +"', "+ ageValue +", '"+ username +"', '"+ password +"')";
               String User = "INSERT INTO BMUACCOUNTS(Nickname,Age,Username,Password,TotalEasy,TotalHard,TotalExpert,TotalCoin,"
            + "EasyLevel2,EasyLevel3,EasyLevel4,EasyLevel5,"
            + "HardLevel2,HardLevel3,HardLevel4,HardLevel5,HardLevel6,HardLevel7,"
            + "ExpertLevel2,ExpertLevel3,ExpertLevel4,ExpertLevel5,ExpertLevel6,ExpertLevel7,ExpertLevel8,ExpertLevel9,ExpertLevel10,"
            + "EasyLevel1Score,EasyLevel2Score,EasyLevel3Score,EasyLevel4Score,EasyLevel5Score,"
            + "HardLevel1Score,HardLevel2Score,HardLevel3Score,HardLevel4Score,HardLevel5Score,HardLevel6Score,HardLevel7Score,"
            + "ExpertLevel1Score,ExpertLevel2Score,ExpertLevel3Score,ExpertLevel4Score,ExpertLevel5Score,"
            + "ExpertLevel6Score,ExpertLevel7Score,ExpertLevel8Score,ExpertLevel9Score,ExpertLevel10Score,Armor) "
            + "VALUES ('"+ nickname +"', "+ ageValue +", '"+ username +"', '"+ password +"',"
            + "0, 0, 0, 0,"  // For numeric fields representing TotalEasy,TotalHard,TotalExpert,TotalCoin
            + "'false', 'false', 'false', 'false',"  // For boolean EasyLevel2,EasyLevel3,EasyLevel4,EasyLevel5
            + "'false', 'false', 'false', 'false', 'false', 'false',"  // For other boolean HardLevel2,HardLevel3,HardLevel4,HardLevel5,HardLevel6,HardLevel7
            + "'false', 'false', 'false', 'false', 'false', 'false', 'false', 'false', 'false',"  // For other boolean ExpertLevel2,ExpertLevel3,ExpertLevel4,ExpertLevel5,ExpertLevel6,ExpertLevel7,ExpertLevel8,ExpertLevel9,ExpertLevel10
            + "0, 0, 0, 0, 0,"  // For other numeric fields representing EasyLevel1Score,EasyLevel2Score,EasyLevel3Score,EasyLevel4Score,EasyLevel5Score
            + "0, 0, 0, 0, 0, 0, 0, "  // For other numeric fields representing HardLevel1Score,HardLevel2Score,HardLevel3Score,HardLevel4Score,HardLevel5Score,HardLevel6Score,HardLevel7Score
            + "0, 0, 0, 0, 0, 0, 0, 0, 0, 0,"  // For other numeric fields representing Expert1Score,ExpertLevel2Score,ExpertLevel3Score,ExpertLevel4Score,ExpertLevel5Score,ExpertLevel6Score,ExpertLevel7Score,ExpertLevel8Score,ExpertLevel9Score,ExpertLevel10Score
            + "0)";  // For the last numeric representing ARMOR

                Statement st = con.createStatement();
                st.executeUpdate(User);
                
                con.close();
                st.close(); 
                System.out.println(nickname+ " " + ageValue + " " + username + " " + password );
                System.out.println("Connection Success!");
                
            } catch(SQLException e) {
                System.out.println("Connection Failed!");
                e.printStackTrace();
            }
        }
        dispose();
        new LOGIN();
    }
});

        Bg.add(signupButton);
        
        Already.setBounds(455,445,200,20);
        Already.setFont(font1);
        Bg.add(Already);
        
        Login.setBounds(610,445,80,25);
        Bg.add(Login);
        Login.addActionListener(e -> {
            dispose();
            new LOGIN();
            
        
        });
        backButton.setBounds(580, 500, 80, 30); 
        backButton.setFocusable(false); 
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); 
            }
        });
        Bg.add(backButton);

        panel.setBackground(Color.white);
        panel.setSize(1248, 672);
        add(panel);

        setSize(backgroundImage.getIconWidth(), backgroundImage.getIconHeight());
        setSize(1248, 672);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setVisible(true);
    }

   // public static void main(String[] args) {
      //  new SIGNUP();
    //}
}*/
package build.me.up.group.project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.Period;

public class SIGNUP extends JFrame {
    JFrame frame = new JFrame();
    JPanel panel = new JPanel();
    JLabel nicknameLabel = new JLabel("Nickname:");
    JTextField nicknameField = new JTextField();
    JLabel birthdateLabel = new JLabel("Birthdate:");
    JComboBox<String> monthComboBox;
    JComboBox<Integer> dayComboBox;
    JComboBox<Integer> yearComboBox;
    JLabel usernameLabel = new JLabel("Username:");
    JTextField usernameField = new JTextField();
    JLabel passwordLabel = new JLabel("Password:");
    JPasswordField passwordField = new JPasswordField();
    JButton signupButton = new JButton("Sign Up");
    JLabel Already = new JLabel("Already have an Account? ");
    JButton Login = new JButton("Login");
    JLabel Bg, character;
    JButton backButton = new JButton("Back");
    public static String nickname;
    public static int age;
    public static String username;
    public static String password;

    public SIGNUP() {

        ImageIcon characterImage = new ImageIcon("C:\\Users\\justf\\Downloads\\character_normal.gif"); // Change "your_image_path.jpg" to the path of your image
        character = new JLabel(characterImage);
        character.setBounds(700, 300, 300, 300);
        add(character);
        ImageIcon backgroundImage = new ImageIcon("C:\\Users\\justf\\Downloads\\SIGNUP_BG.png"); // Change the path to your image
        Bg = new JLabel(backgroundImage);
        Bg.setBounds(0, 0, 1248, 672);
        add(Bg);

        Font font = new Font("Arial", Font.BOLD, 15);
        Font font1 = new Font("Arial", Font.BOLD, 10);

        nicknameLabel.setBounds(450, 200, 100, 30);
        nicknameLabel.setFont(font);
        Bg.add(nicknameLabel);

        nicknameField.setBounds(550, 200, 200, 30);
        Bg.add(nicknameField);

        birthdateLabel.setBounds(450, 250, 100, 30);
        birthdateLabel.setFont(font);
        Bg.add(birthdateLabel);

        String[] months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        monthComboBox = new JComboBox<>(months);
        monthComboBox.setBounds(550, 250, 100, 30);
        Bg.add(monthComboBox);

        dayComboBox = new JComboBox<>();
        dayComboBox.setBounds(660, 250, 50, 30);
        Bg.add(dayComboBox);

        yearComboBox = new JComboBox<>();
        for (int year = LocalDate.now().getYear(); year >= 1900; year--) {
            yearComboBox.addItem(year);
        }
        yearComboBox.setBounds(720, 250, 80, 30);
        Bg.add(yearComboBox);

        monthComboBox.addActionListener(e -> updateDays());
        yearComboBox.addActionListener(e -> updateDays());

        updateDays();

        usernameLabel.setBounds(450, 300, 100, 30);
        usernameLabel.setFont(font);
        Bg.add(usernameLabel);

        usernameField.setBounds(550, 300, 200, 30);
        Bg.add(usernameField);

        passwordLabel.setBounds(450, 350, 100, 30);
        passwordLabel.setFont(font);
        Bg.add(passwordLabel);

        passwordField.setBounds(550, 350, 200, 30);
        Bg.add(passwordField);

        signupButton.setBounds(600, 400, 100, 30);
        signupButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                if (ae.getSource() == signupButton) {
                    nickname = nicknameField.getText();

                    int birthYear = (int) yearComboBox.getSelectedItem();
                    int birthMonth = monthComboBox.getSelectedIndex() + 1;
                    int birthDay = (int) dayComboBox.getSelectedItem();

                    LocalDate birthdate = LocalDate.of(birthYear, birthMonth, birthDay);
                    LocalDate currentDate = LocalDate.now();
                    age = Period.between(birthdate, currentDate).getYears();

                    if (age < 13) {
                        JOptionPane.showMessageDialog(frame, "You must be 13 years or older to sign up.");
                        return; // Stop further execution
                    }

                    username = usernameField.getText();
                    password = String.valueOf(passwordField.getPassword());

                    try {
                        Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/BMUACCOUNTS", "just", "just");

                        String User = "INSERT INTO BMUACCOUNTS(Nickname, Age, Username, Password, TotalEasy, TotalHard, TotalExpert, TotalCoin,"
                                + "EasyLevel2, EasyLevel3, EasyLevel4, EasyLevel5,"
                                + "HardLevel2, HardLevel3, HardLevel4, HardLevel5, HardLevel6, HardLevel7,"
                                + "ExpertLevel2, ExpertLevel3, ExpertLevel4, ExpertLevel5, ExpertLevel6, ExpertLevel7, ExpertLevel8, ExpertLevel9, ExpertLevel10,"
                                + "EasyLevel1Score, EasyLevel2Score, EasyLevel3Score, EasyLevel4Score, EasyLevel5Score,"
                                + "HardLevel1Score, HardLevel2Score, HardLevel3Score, HardLevel4Score, HardLevel5Score, HardLevel6Score, HardLevel7Score,"
                                + "ExpertLevel1Score, ExpertLevel2Score, ExpertLevel3Score, ExpertLevel4Score, ExpertLevel5Score,"
                                + "ExpertLevel6Score, ExpertLevel7Score, ExpertLevel8Score, ExpertLevel9Score, ExpertLevel10Score, Armor) "
                                + "VALUES ('" + nickname + "', " + age + ", '" + username + "', '" + password + "',"
                                + "0, 0, 0, 0,"
                                + "'false', 'false', 'false', 'false',"
                                + "'false', 'false', 'false', 'false', 'false', 'false',"
                                + "'false', 'false', 'false', 'false', 'false', 'false', 'false', 'false', 'false',"
                                + "0, 0, 0, 0, 0,"
                                + "0, 0, 0, 0, 0, 0, 0, "
                                + "0, 0, 0, 0, 0, 0, 0, 0, 0, 0,"
                                + "0)";

                        Statement st = con.createStatement();
                        st.executeUpdate(User);

                        con.close();
                        st.close();
                        System.out.println(nickname + " " + age + " " + username + " " + password);
                        System.out.println("Connection Success!");

                    } catch (SQLException e) {
                        System.out.println("Connection Failed!");
                        e.printStackTrace();
                    }
                }
                dispose();
                new LOGIN();
            }
        });

        Bg.add(signupButton);

        Already.setBounds(455, 445, 200, 20);
        Already.setFont(font1);
        Bg.add(Already);

        Login.setBounds(610, 445, 80, 25);
        Bg.add(Login);
        Login.addActionListener(e -> {
            dispose();
            new LOGIN();
        });

        backButton.setBounds(580, 500, 80, 30);
        backButton.setFocusable(false);
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        Bg.add(backButton);

        panel.setBackground(Color.white);
        panel.setSize(1248, 672);
        add(panel);

        setSize(backgroundImage.getIconWidth(), backgroundImage.getIconHeight());
        setSize(1248, 672);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setVisible(true);
    }

    private void updateDays() {
        int selectedMonth = monthComboBox.getSelectedIndex() + 1;
        int selectedYear = (int) yearComboBox.getSelectedItem();
        int daysInMonth;

        switch (selectedMonth) {
            case 4:
            case 6:
            case 9:
            case 11:
                daysInMonth = 30;
                break;
            case 2:
                daysInMonth = (selectedYear % 4 == 0 && (selectedYear % 100 != 0 || selectedYear % 400 == 0)) ? 29 : 28;
                break;
            default:
                daysInMonth = 31;
                break;
        }

        dayComboBox.removeAllItems();
        for (int i = 1; i <= daysInMonth; i++) {
            dayComboBox.addItem(i);
        }
    }

    /* public static void main(String[] args) {
        new SIGNUP();
    } */
}

