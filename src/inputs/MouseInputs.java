
package inputs;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import build.me.up.group.project.GamePanel;
import gamestates.Gamestate;

public class MouseInputs implements MouseListener, MouseMotionListener{
    
    private GamePanel gamePanel;
    public MouseInputs(GamePanel gamePanel){
        this.gamePanel = gamePanel;
    }
    @Override
    public void mouseDragged(MouseEvent e) {
        switch(Gamestate.state){
     
            case PLAYING:
                gamePanel.getGame().getPlaying().mouseDragged(e);
                break;
            case OPTIONS:
                gamePanel.getGame().getGameOptions().mouseDragged(e);
                break;
            default:
                break;
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
       switch(Gamestate.state){
           case MENUSTART:
                gamePanel.getGame().getMenuStart().mouseMoved(e);
                break;
           case HELPSTART:;
                gamePanel.getGame().getHelp().mouseMoved(e);
                break;
           case ABOUT:
               gamePanel.getGame().getAbout().mouseMoved(e);
               break;
            case MENU:
                gamePanel.getGame().getMenu().mouseMoved(e);
                break;
            case OPTIONS:
                gamePanel.getGame().getGameOptions().mouseMoved(e);
                break;
            case DIFFICULTY:
                gamePanel.getGame().getDifficulty().mouseMoved(e);
                break;
            case LEADERBOARD:
                gamePanel.getGame().getLeaderboard().mouseMoved(e);
                break;
            case HLEADERBOARD:
                gamePanel.getGame().getHLeaderboard().mouseMoved(e);
                break;
            case ELEADERBOARD:
                gamePanel.getGame().getELeaderboard().mouseMoved(e);
                break;
            case SHOP:
                gamePanel.getGame().getShop().mouseMoved(e);
                break;
            case PROFILE:
                gamePanel.getGame().getProfile().mouseMoved(e);
                break;
            case CH1:
                gamePanel.getGame().getCH1().mouseMoved(e);
                break;
            case CH2:
                gamePanel.getGame().getCH2().mouseMoved(e);
                break;
            case CH3:
                gamePanel.getGame().getCH3().mouseMoved(e);
                break;
            case CH4:
                gamePanel.getGame().getCH4().mouseMoved(e);
                break;
            case CH5:
                gamePanel.getGame().getCH5().mouseMoved(e);
                break;
            case CH6:
                gamePanel.getGame().getCH6().mouseMoved(e);
                break;
            case CH7:
                gamePanel.getGame().getCH7().mouseMoved(e);
                break;
            case CH8:
                gamePanel.getGame().getCH8().mouseMoved(e);
                break;
            case EASYLEVELS:
                gamePanel.getGame().getEasyLevel().mouseMoved(e);
                break;
            case HARDLEVELS:
                gamePanel.getGame().getHardLevel().mouseMoved(e);
                break;
            case EXPERTLEVELS:
                gamePanel.getGame().getExpertLevel().mouseMoved(e);
                break;
            case PLAYING:
                gamePanel.getGame().getPlaying().mouseMoved(e);
                break;
            case EXIT:
                gamePanel.getGame().getExit().mouseMoved(e);
                break;
            case EXITSTART:
                gamePanel.getGame().getExitStart().mouseMoved(e);
                break;
            default:
                break;
        }
    }
    @Override
    public void mouseClicked(MouseEvent e) {
      //  if (e.getButton() == MouseEvent.BUTTON1)
        //    gamePanel.getGame().getPlayer().setAttacking(true);
        switch(Gamestate.state){
            case PLAYING:
                gamePanel.getGame().getPlaying().mouseClicked(e);
                break;
            default:
                break;
        }
    }
    @Override
    public void mousePressed(MouseEvent e) {
     switch(Gamestate.state){
            case MENUSTART:
                gamePanel.getGame().getMenuStart().mousePressed(e);
                break;
            case HELPSTART:;
                gamePanel.getGame().getHelp().mousePressed(e);
                break;
            case ABOUT:
                gamePanel.getGame().getAbout().mousePressed(e);
                break;
            case MENU:
                gamePanel.getGame().getMenu().mousePressed(e);
                break;
            case OPTIONS:
                gamePanel.getGame().getGameOptions().mousePressed(e);
                break;
            case LEADERBOARD:
                gamePanel.getGame().getLeaderboard().mousePressed(e);
                break;
            case HLEADERBOARD:
                gamePanel.getGame().getHLeaderboard().mousePressed(e);
                break;
            case ELEADERBOARD:
                gamePanel.getGame().getELeaderboard().mousePressed(e);
                break;
            case SHOP:
                gamePanel.getGame().getShop().mousePressed(e);
                break;
            case PROFILE:
                gamePanel.getGame().getProfile().mousePressed(e);
                break;
            case DIFFICULTY:
                gamePanel.getGame().getDifficulty().mousePressed(e);
                break;
            case CH1:
                gamePanel.getGame().getCH1().mousePressed(e);
                break;
            case CH2:
                gamePanel.getGame().getCH2().mousePressed(e);
                break;
            case CH3:
                gamePanel.getGame().getCH3().mousePressed(e);
                break;
            case CH4:
                gamePanel.getGame().getCH4().mousePressed(e);
                break;
            case CH5:
                gamePanel.getGame().getCH5().mousePressed(e);
                break;
            case CH6:
                gamePanel.getGame().getCH6().mousePressed(e);
                break;
            case CH7:
                gamePanel.getGame().getCH7().mousePressed(e);
                break;
            case CH8:
                gamePanel.getGame().getCH8().mousePressed(e);
                break;
            case EASYLEVELS:
                gamePanel.getGame().getEasyLevel().mousePressed(e);
                break;
            case HARDLEVELS:
                gamePanel.getGame().getHardLevel().mousePressed(e);
                break;
            case EXPERTLEVELS:
                gamePanel.getGame().getExpertLevel().mousePressed(e);
                break;
            case PLAYING:
                gamePanel.getGame().getPlaying().mousePressed(e);
                break;
            case EXIT:
                gamePanel.getGame().getExit().mousePressed(e);
                break;
            case EXITSTART:
                gamePanel.getGame().getExitStart().mousePressed(e);
                break;
            default:
                break;
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
           switch(Gamestate.state){
            case MENUSTART:
                gamePanel.getGame().getMenuStart().mouseReleased(e);
                break;
            case HELPSTART:;
                gamePanel.getGame().getHelp().mouseReleased(e);
                break;
            case ABOUT:
                gamePanel.getGame().getAbout().mouseReleased(e);
                break;
            case MENU:
                gamePanel.getGame().getMenu().mouseReleased(e);
                break;
             case OPTIONS:
                gamePanel.getGame().getGameOptions().mouseReleased(e);
                break;
            case LEADERBOARD:
                gamePanel.getGame().getLeaderboard().mouseReleased(e);
                break;
            case HLEADERBOARD:
                gamePanel.getGame().getHLeaderboard().mouseReleased(e);
                break;
            case ELEADERBOARD:
                gamePanel.getGame().getELeaderboard().mouseReleased(e);
                break;
            case SHOP:
                gamePanel.getGame().getShop().mouseReleased(e);
                break;
            case PROFILE:
                gamePanel.getGame().getProfile().mouseReleased(e);
                break;
            case DIFFICULTY:
                gamePanel.getGame().getDifficulty().mouseReleased(e);
                break;
            case CH1:
                gamePanel.getGame().getCH1().mouseReleased(e);
                break;
            case CH2:
                gamePanel.getGame().getCH2().mouseReleased(e);
                break;
            case CH3:
                gamePanel.getGame().getCH3().mouseReleased(e);
                break;
            case CH4:
                gamePanel.getGame().getCH4().mouseReleased(e);
                break;
            case CH5:
                gamePanel.getGame().getCH5().mouseReleased(e);
                break;
            case CH6:
                gamePanel.getGame().getCH6().mouseReleased(e);
                break;
            case CH7:
                gamePanel.getGame().getCH7().mouseReleased(e);
                break;
            case CH8:
                gamePanel.getGame().getCH8().mouseReleased(e);
                break;
            case EASYLEVELS:
                gamePanel.getGame().getEasyLevel().mouseReleased(e);
                break;
            case HARDLEVELS:
                gamePanel.getGame().getHardLevel().mouseReleased(e);
                break;
            case EXPERTLEVELS:
                gamePanel.getGame().getExpertLevel().mouseReleased(e);
                break;
            case PLAYING:
                gamePanel.getGame().getPlaying().mouseReleased(e);
                break;
            case EXIT:
                gamePanel.getGame().getExit().mouseReleased(e);
                break;
            case EXITSTART:
                gamePanel.getGame().getExitStart().mouseReleased(e);
                break;
            default:
                break;
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
      
    }

    @Override
    public void mouseExited(MouseEvent e) {
        
    }

    
    
}

    

