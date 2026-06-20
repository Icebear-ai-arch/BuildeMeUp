
package build.me.up.group.project;


import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
import javax.swing.JFrame;

public class GameWindow {
   private JFrame Jframe;
   public GameWindow(GamePanel gamePanel){
       Jframe = new JFrame();
       
       
      
       Jframe.setDefaultCloseOperation(Jframe.EXIT_ON_CLOSE);
       Jframe.add(gamePanel);
       Jframe.setResizable(false);
       Jframe.pack();
       Jframe.setVisible(true);
       Jframe.setLocationRelativeTo(null);
       Jframe.addWindowFocusListener(new WindowFocusListener(){
           @Override
           public void windowLostFocus(WindowEvent e) {
           gamePanel.getGame().windowFocusLost();
           }
           @Override
           public void windowGainedFocus(WindowEvent e) {
              
           }


           
       });
   } 
}
