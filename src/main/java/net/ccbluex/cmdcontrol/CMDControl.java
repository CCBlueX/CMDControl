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
			CMDControlFrame frame = new CMDControlFrame();
			frame.setVisible(true);
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}