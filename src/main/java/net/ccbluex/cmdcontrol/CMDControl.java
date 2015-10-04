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
			new CMDControlFrame();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}