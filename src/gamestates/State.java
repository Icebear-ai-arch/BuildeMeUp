
package gamestates;

import audio.AudioPlayer;
import build.me.up.group.project.Game;
import choices.ChoiceA1;
import choices.ChoiceHard;
import choices.ExpertChoices;
import java.awt.event.*;
import ui.MenuButton;
import ui.DifficultyButton;
import ui.EasylevelBT;
import ui.ExpertlevelBT;
import ui.HardlevelBT;
import ui.MenuStartBT;
import ui.NB_Button;
import ui.UIbutton;
import ui.ExitButton;



public class State {
    
    protected Game game;
    public State(Game game){
        this.game = game;
    }
    public boolean isIn(MouseEvent e, MenuButton mb){
        return mb.getBounds().contains(e.getX(), e.getY());
    }
     public boolean isIn(MouseEvent e, ExitButton xb){
        return xb.getBounds().contains(e.getX(), e.getY());
    }
    public boolean isIn(MouseEvent e, UIbutton ub){
        return ub.getBounds().contains(e.getX(), e.getY());
    }
    public boolean isIn(MouseEvent e, ChoiceA1 cb){
        return cb.getBounds().contains(e.getX(), e.getY());
    }
     public boolean isIn(MouseEvent e, ChoiceHard hcb){
        return hcb.getBounds().contains(e.getX(), e.getY());
    }
     public boolean isIn(MouseEvent e, ExpertChoices ecb){
        return ecb.getBounds().contains(e.getX(), e.getY());
    }
      public boolean isIn(MouseEvent e, DifficultyButton db){
        return db.getBounds().contains(e.getX(), e.getY());
    }
       public boolean isIn(MouseEvent e, NB_Button nb){
        return nb.getBounds().contains(e.getX(), e.getY());
    }
       public boolean isIn(MouseEvent e, EasylevelBT eb){
        return eb.getBounds().contains(e.getX(), e.getY());
    }
       public boolean isIn(MouseEvent e, HardlevelBT hb){
        return hb.getBounds().contains(e.getX(), e.getY());
    }     
        public boolean isIn(MouseEvent e, ExpertlevelBT xb){
        return xb.getBounds().contains(e.getX(), e.getY());
    }
       public boolean isIn(MouseEvent e, MenuStartBT msb){
        return msb.getBounds().contains(e.getX(), e.getY());
    }

    public Game getGame(){
        return game;
    }
    
    public void setGamestate(Gamestate state) {
		switch (state) {
		case MENU:
                game.getAudioPlayer().playSong(AudioPlayer.BACKGROUNDSOUND);
                break;
                case PLAYING:
                game.getAudioPlayer().playSong(AudioPlayer.MENU_1);  
                break;
		}

		Gamestate.state = state;
	}
    
}
