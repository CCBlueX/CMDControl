/**
 * 
 */
package net.ccbluex.cmdcontrol;

import java.io.InputStream;

import net.ccbluex.cmdcontrol.gui.Menu;

/**
 * @author Izuna
 *
 */
public class CMDControl {
	
	public static InputStream icon;
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		new CMDControl().start();
	}
	
	public void start() {
		icon = getClass().getResourceAsStream("/cmd.png");
		try{
			Menu menu = new Menu();
			menu.setVisible(true);
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}