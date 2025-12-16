package view;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import resources.Settings;
import resources.Settings.Direction;

public class Ground {
	public static BufferedImage imgTerrain;
	public static void generateTerrain(int size_case, int w, int h) {
		imgTerrain = new BufferedImage(size_case*w, size_case*h, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = (Graphics2D)imgTerrain.getGraphics();	
		g.setColor(Settings.Colors.BACKGROUND.value);
		g.fillRect(0, 0, w*size_case, h*size_case);
		for (int i = 0; i<w; i++) {
			for (int j = 0; j<h; j++) {
				if ((i+j)%2==0) {
					g.setColor(Settings.Colors.BACKGROUND_DARKER.value);
					g.fillRect(i*size_case, j*size_case, size_case, size_case);	
				}
			}
		}
	}
	}
