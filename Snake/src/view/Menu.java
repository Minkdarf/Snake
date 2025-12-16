package view;
import java.awt.Image;
import model.Game;
import resources.Settings;

/**
 * Handle the menu of the game
 *
 */
public class Menu {
	/**
	 * Enum of the different values possible for the menu
	 *
	 */
	public static enum Display {
		CLICKTOPLAY(Settings.Images.CLICKTOPLAY),YOULOOSE(Settings.Images.YOULOOSE), NULL(null);
		public Image value;
		private Display(Settings.Images v) {
			if (v!=null) {
				value = v.value;
			}
			else {
				value=null;
			}
		}
	}
	//Timer of the "You loose" menu
	
	static int timer = 0;
	
	public static Display menuDisplayed = Display.CLICKTOPLAY;
	
	/**
	 * Handle the event related to the menu (here, it's mainly for the YOULOOSE menu that doesn't stay a long 
	 * time on the screen
	 */
	public static void handleMenu() {
		if (menuDisplayed == Display.YOULOOSE) ;
			
		}
	}
