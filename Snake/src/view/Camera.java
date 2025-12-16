package view;


import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import model.Game;
import resources.Settings;
import resources.Settings.Colors;
import java.awt.Font;
import java.awt.BasicStroke;

public class Camera extends JPanel {
	private static final long serialVersionUID = 1L;
	
	/**
	 * Draw the different components into the screen
	 */
	public void paintComponent(Graphics g) {
		Graphics2D g2d = (Graphics2D)g;

		g2d.drawImage(Ground.imgTerrain, 0,0, null);
		g2d.drawImage(Ground.imgTerrain, 0,0, null);

		for (Display d : Display.displayableMap.values()) {
			d.animationLoop();
			d.display(g2d);
		}
		
		//Draw the menu
		g2d.setColor(Colors.MENU.value);
		g2d.fillRect(0,0,Settings.W*Settings.SIZE_CASE, (int)(1*Settings.SIZE_CASE));
		g2d.setColor(Colors.MENU_DARKER.value);
		g2d.fillRect(0,(int)(1*Settings.SIZE_CASE)-2,Settings.W*Settings.SIZE_CASE, 2);
		g2d.setColor(Colors.TRANSPARENT_SHADOW.value);
		g2d.fillRect(0, (int)(1*Settings.SIZE_CASE),Settings.W*Settings.SIZE_CASE, 5);
		g2d.drawImage(Settings.Images.MENU_APPLE.value,(int)2,(int)4,(int)28,(int)22,null);
		g2d.setColor(Settings.Colors.FONT_DARK.value);
		g.setFont(Settings.f);
		g.drawString(String.valueOf(Game.score), 32,23);
		g2d.setColor(Settings.Colors.FONT.value);
		g.drawString(String.valueOf(Game.score), 32,21);
		//Draw the menu message
		g.drawImage(Menu.menuDisplayed.value, 0, 0, Settings.W * Settings.SIZE_CASE, Settings.H * Settings.SIZE_CASE,null);		
		if (Menu.menuDisplayed == Menu.Display.YOULOOSE) {
            int gameWidth = Settings.W * Settings.SIZE_CASE;
            int gameHeight = Settings.H * Settings.SIZE_CASE;
            
            // Thiết lập font và stroke cho nút
            g.setFont(Settings.f.deriveFont(Font.PLAIN, 30f)); 
            g2d.setStroke(new BasicStroke(3));
            
            int btnWidth = 300;
            int btnHeight = 60;
            int padding = 30;
            
            // 1. NÚT RESTART (R)
            String restartText = "RESTART (R)";
            int restartX = (gameWidth - btnWidth) / 2;
            int restartY = gameHeight / 2 + 150; // Vị trí nằm dưới chữ "YOU LOOSE"
            
            // Vẽ hình chữ nhật nền
            g2d.setColor(Settings.Colors.MENU_DARKER.value);
            g2d.fillRect(restartX, restartY, btnWidth, btnHeight);
            
            // Vẽ viền
            g2d.setColor(Settings.Colors.FONT_DARK.value);
            g2d.drawRect(restartX, restartY, btnWidth, btnHeight);
            
            // Vẽ chữ
            g2d.setColor(Settings.Colors.FONT.value);
            int restartTextWidth = g2d.getFontMetrics().stringWidth(restartText);
            int restartTextX = restartX + (btnWidth - restartTextWidth) / 2;
            int restartTextY = restartY + btnHeight / 2 + g2d.getFontMetrics().getAscent() / 2 - 3;
            g.drawString(restartText, restartTextX, restartTextY);
            
            // 2. NÚT EXIT (E)
            String exitText = "EXIT (E)";
            int exitX = (gameWidth - btnWidth) / 2;
            int exitY = restartY + btnHeight + padding;
            
            // Vẽ hình chữ nhật nền
            g2d.setColor(Settings.Colors.MENU_DARKER.value);
            g2d.fillRect(exitX, exitY, btnWidth, btnHeight);
            
            // Vẽ viền
            g2d.setColor(Settings.Colors.FONT_DARK.value);
            g2d.drawRect(exitX, exitY, btnWidth, btnHeight);
            
            // Vẽ chữ
            g2d.setColor(Settings.Colors.FONT.value);
            int exitTextWidth = g2d.getFontMetrics().stringWidth(exitText);
            int exitTextX = exitX + (btnWidth - exitTextWidth) / 2;
            int exitTextY = exitY + btnHeight / 2 + g2d.getFontMetrics().getAscent() / 2 - 3;
            g.drawString(exitText, exitTextX, exitTextY);
        }
	}

	
}
