/**
 * 
 */
package net.ccbluex.cmdcontrol;

/**
 * @author Izuna
 *
 */
public class CMDControl {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		try{
			CMDControlMenu frame = new CMDControlMenu();
			frame.setVisible(true);
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}