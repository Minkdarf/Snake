package controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashMap;
import model.Game;
import view.Menu;

/**
 * This class handles the way the player controls the game
 *
 */
public class Controller implements KeyListener {

	HashMap<Integer, Boolean> keyPressed = new HashMap<>();
	public Controller() {
		keyPressed.put(KeyEvent.VK_LEFT, false); 
		keyPressed.put(KeyEvent.VK_UP, false);   
		keyPressed.put(KeyEvent.VK_RIGHT, false); 
		keyPressed.put(KeyEvent.VK_DOWN, false);
		keyPressed.put(KeyEvent.VK_A, false); 
		keyPressed.put(KeyEvent.VK_W, false); 
		keyPressed.put(KeyEvent.VK_D, false); 
		keyPressed.put(KeyEvent.VK_S, false);
		
	}
	
	/**
	 * Change the press state of a key
	 * @param key, a number representing a key
	 * @param pressed, the value
	 */
	public void setPressState(int key, boolean pressed) {
		if (keyPressed.containsKey(key))
		keyPressed.put(key, pressed);
	}
	
	/**
	 * Return the state of the key
	 * @param key, a number representing a key
	 * @return a boolean telling if the key is currently pressed or not
	 */
	public boolean getStatePressed(int key) {
		return keyPressed.get(key);
	}

	/**
	 * Key pressed event
	 */
	@Override
	public void keyPressed(KeyEvent e) {
		if (Menu.menuDisplayed == Menu.Display.CLICKTOPLAY) {
			Game.end = false;
			Menu.menuDisplayed = Menu.Display.NULL;
		}
		if (Menu.menuDisplayed == Menu.Display.YOULOOSE) {
            int keyCode = e.getKeyCode();
            if (keyCode == KeyEvent.VK_R) { // Phím R
                // Restart game
                Menu.menuDisplayed = Menu.Display.CLICKTOPLAY;
                Game.reinitialisation();
            } else if (keyCode == KeyEvent.VK_E) { // Phím E
                // Exit game
                Game.exitGame();
            }
        }
		setPressState(e.getKeyCode(), true);
	}

	public void keyReleased(KeyEvent e) {
		setPressState(e.getKeyCode(), false);
	}

	public void keyTyped(KeyEvent e) {		
	}
}
