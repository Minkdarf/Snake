package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.util.LinkedList;

import model.Player;
import model.Player.Length;
import resources.Calculs;
import resources.Settings;
import resources.Settings.Colors;
import resources.Settings.Direction;

public class DisplaySnakeMethod {
	static final int SIZE = (int)(20*(Settings.SIZE_CASE/30.0));
	static final int border = (int)(0*(Settings.SIZE_CASE/30.0));
	static final int eyeSize = (int)(8*(Settings.SIZE_CASE/30.0));
	static final int eyeRoundSize = (int)(5*(Settings.SIZE_CASE/30.0));
	static final int pupilSize = (int)(4*(Settings.SIZE_CASE/30.0));
	static final int refletSize = (int)(2*(Settings.SIZE_CASE/30.0));
	static final int directionSize = (int)(3*(Settings.SIZE_CASE/30.0));
	static final int space_eye = (int)(0*(Settings.SIZE_CASE/30.0));
	static final int distance_eye = (int)(5*(Settings.SIZE_CASE/30.0));
	static final int lengthshadow = (int)(6*(Settings.SIZE_CASE/30.0));
	static final double distance_naseau = 3*(Settings.SIZE_CASE/30.0);
	static final int dist2nas = (int)(5*(Settings.SIZE_CASE/30.0));
	static final int distreflecteye = (int)(2*(Settings.SIZE_CASE/30.0));
	

	public static void display(Graphics2D g, int tpx, int tpy, int lengthSnake, LinkedList<Player.Length> listlength, int animeat, boolean eyeclosed, double speedEating) {
		setBrush(g);

		g.setColor(Settings.Colors.SHADOW.value);
		double[] result = drawBody(false,lengthshadow,lengthSnake,tpx,tpy,listlength,g,animeat,eyeclosed, speedEating);
		drawEyeBall(g,(int)result[0],(int)result[2],(int)result[1],(int)result[3], lengthshadow);

		drawBody(true,0,lengthSnake,tpx,tpy,listlength,g,animeat,eyeclosed, speedEating);
		g.setColor(Settings.Colors.SNAKEEYEROUND.value);
		drawEyeBall(g,(int)result[0],(int)result[2],(int)result[1],(int)result[3], 0);
		drawEyes(g,(int)result[0],(int)result[2],(int)result[1],(int)result[3],(int)result[4],(int)result[5],eyeclosed);
	}


	public static void setBrush(Graphics2D g) {
		BasicStroke st2 = (new BasicStroke(SIZE-border*2,BasicStroke.CAP_ROUND,BasicStroke.JOIN_MITER));
		g.setStroke(st2);
	}
	

	public static void changeColor(boolean action, Graphics2D g, int lpDrawX, int lpDrawY, int lengthSnake, int lengthAct, Length l, int npDrawX, int npDrawY) {
		if (action) {
			GradientPaint gp = new GradientPaint(lpDrawX, lpDrawY, Calculs.calculColorGradient(lengthSnake, lengthAct-l.getLength(), Colors.SNAKE1.value, Colors.SNAKE2.value), npDrawX, npDrawY,
					Calculs.calculColorGradient(lengthSnake, lengthAct, Colors.SNAKE1.value, Colors.SNAKE2.value), true);
			g.setPaint(gp);
		}
	}
	

	public static double[] drawBody(boolean changeColor, int lns, int lengthSnake, int tailPositionX, int tailPositionY, LinkedList<Player.Length> listLength, Graphics2D g, int animeat, boolean eyeclosed, double speedEating) {
		int lpDrawX = tailPositionX;
		int lpDrawY =  tailPositionY;
		int npDrawX = tailPositionX;
		int npDrawY =  tailPositionY;

		int lengthAct = 0;
		for (Length l : listLength) {
			
			lengthAct+=l.getLength();
			npDrawX = Calculs.addByDirection(l.getDirection(), Direction.LEFT, lpDrawX, l.getLength());
			npDrawY = Calculs.addByDirection(l.getDirection(), Direction.UP, lpDrawY, l.getLength());

			changeColor(changeColor,g,lpDrawX,lpDrawY,lengthSnake,lengthAct,l,npDrawX,npDrawY);

			g.drawLine((int)lpDrawX, (int)lpDrawY+lns, (int)(npDrawX), (int)(npDrawY)+lns);

			if (animeat!=-1 && lengthAct-l.getLength()<=lengthSnake-animeat && lengthSnake-animeat<=lengthAct) {
				displayAnimEat(lns, lengthAct,l.getLength(),lengthSnake, lpDrawX, lpDrawY, npDrawX, npDrawY,g,speedEating,animeat);
			}
			
			lpDrawX=npDrawX;
			lpDrawY=npDrawY;
		}
		

		Direction d = listLength.get(listLength.size()-1).getDirection();
		double xb=Calculs.addByDirection(d, npDrawX, -distance_eye,-(eyeSize+space_eye),-1,1);
		double yb=Calculs.addByDirection(d, npDrawY, -(eyeSize+space_eye),-distance_eye,1,-1);
		double x2b=Calculs.addByDirection(d, npDrawX, -distance_eye,(eyeSize+space_eye),-1,1);
		double y2b=Calculs.addByDirection(d, npDrawY, (eyeSize+space_eye),-distance_eye,1,-1);
		int dirX = Calculs.addByDirection(d,Direction.LEFT,0,directionSize);
		int dirY = Calculs.addByDirection(d,Direction.UP,0,directionSize);
		
		return new double[] {xb,yb,x2b,y2b,dirX,dirY};

	}

	public static void drawEyeBall(Graphics2D g, int xb, int x2b, int yb, int y2b, int lns) {
		g.fillOval((int)xb-eyeSize,(int)yb-eyeSize+lns,eyeSize*2,eyeSize*2);
		g.fillOval((int)x2b-eyeSize,(int)y2b-eyeSize+lns,eyeSize*2,eyeSize*2);
	}
	

	public static void drawEyes(Graphics2D g, int xb, int x2b,int yb, int y2b, int dirX, int dirY, boolean eyeclosed) {
		if (!eyeclosed) {
			g.setColor(Color.white);
			g.fillOval((int)xb-eyeRoundSize,(int)yb-eyeRoundSize,eyeRoundSize*2,eyeRoundSize*2);
			g.fillOval((int)x2b-eyeRoundSize,(int)y2b-eyeRoundSize,eyeRoundSize*2,eyeRoundSize*2);
			g.setColor(Settings.Colors.PUPILLE.value);
			g.fillOval((int)xb+dirX-pupilSize,(int)yb+dirY-pupilSize,pupilSize*2,pupilSize*2);
			g.fillOval((int)x2b+dirX-pupilSize,(int)y2b+dirY-pupilSize,pupilSize*2,pupilSize*2);
			g.setColor(Color.white);
			g.fillOval((int)xb+dirX,(int)yb+dirY-refletSize,refletSize,refletSize);
			g.fillOval((int)x2b+dirX,(int)y2b+dirY-refletSize,refletSize,refletSize);
		}
		else {
			g.setColor(Settings.Colors.EYELID.value);
			g.setStroke(new BasicStroke(2,BasicStroke.CAP_ROUND,BasicStroke.JOIN_MITER));
			g.drawLine((int)xb-eyeSize/2, (int)yb-eyeSize/2, (int)xb+eyeSize/2, (int)yb+eyeSize/2);
			g.drawLine((int)xb+eyeSize/2, (int)yb-eyeSize/2, (int)xb-eyeSize/2, (int)yb+eyeSize/2);
			g.drawLine((int)x2b-eyeSize/2, (int)y2b-eyeSize/2, (int)x2b+eyeSize/2, (int)y2b+eyeSize/2);
			g.drawLine((int)x2b+eyeSize/2, (int)y2b-eyeSize/2, (int)x2b-eyeSize/2, (int)y2b+eyeSize/2);
		}
		g.setColor(Settings.Colors.NASEAU.value);
		g.fillOval((int)xb+(int)(dirX*distance_naseau)+(dirY==0?0:dist2nas),(int)yb+(int)(dirY*distance_naseau)+(dirX==0?0:dist2nas),1*2,1*2);
		g.fillOval((int)x2b+(int)(dirX*distance_naseau)+(dirY==0?0:-dist2nas),(int)y2b+(int)(dirY*distance_naseau)+(dirX==0?0:-dist2nas),1*2,1*2);
	}
	public static void displayAnimEat(int lns, int lengthTot, int lengthAct, int length, int x1, int y1, int x2, int y2, Graphics2D g, double speedEating, int animeat) {
		int sizeball = SIZE + (int)(animeat*(length-animeat)*speedEating);
		int dy = lns;
		int dx = 0;
		
		if (y1==y2) {
			dy+=-sizeball/2;
		}
		if (x1==x2) {
			dx+=-sizeball/2;
		}				
		g.fillOval((int)(x2+(x1-x2)*((double)(lengthTot-(length-animeat))/(double)(lengthAct)))+dx, (int)(y2+(y1-y2)*((double)(lengthTot-(length-animeat))/(double)(lengthAct)))+lns+dy, sizeball, sizeball);
			
	}
}
