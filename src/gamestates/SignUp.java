
package gamestates;

import build.me.up.group.project.Game;
import build.me.up.group.project.LOGIN;
import build.me.up.group.project.SIGNUP;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.*;
import ui.MenuStartBT;
import utilz.LoadSave;
import entities.Player;


public class SignUp extends State implements Statemethods {

    public SignUp(Game game) {
        super(game);
        
    }

    // Method to show the login window
    public void showLoginWindow() {
        // Show the login window within the game frame
        SwingUtilities.invokeLater(() -> {
            // Create and display the login dialog
           SIGNUP signup = new SIGNUP(); 
           signup.setVisible(true);
            System.out.println("2");
        });
    }

    // Method to handle user input and perform actions
    public void handleInput() {
        // Handle user input (e.g., login button clicked)
        // Perform necessary actions (e.g., validate credentials)
    }

    // Implement other methods as needed

    @Override
    public void update() {
        // Update method for handling game logic
        handleInput(); // Check for user input and perform actions
    }

    @Override
    public void draw(Graphics g) {
        // Draw method for rendering graphics
        // You may not need to draw anything for the login screen,
        // as it's usually handled by the LOGIN class itself
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void mousePressed(MouseEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void keyPressed(KeyEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void keyReleased(KeyEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

  


}

