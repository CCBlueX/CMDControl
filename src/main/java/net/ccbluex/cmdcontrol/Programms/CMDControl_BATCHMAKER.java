package net.ccbluex.cmdcontrol.Programms;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import net.ccbluex.cmdcontrol.CMDControlMenu;

import java.awt.Color;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.io.InputStream;
import javax.swing.JButton;
import javax.swing.JTextPane;
import javax.swing.JEditorPane;

public class CMDControl_BATCHMAKER extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Create the frame.
	 */
	public CMDControl_BATCHMAKER() {
		setResizable(false);
		setTitle("CMDControl: BATCHMAKER");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 703, 370);
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				JFrame thisframe = (JFrame) e.getSource();
				if(thisframe.isVisible()){
					thisframe.setVisible(false);
					thisframe.dispose();
					CMDControlMenu menu;
					try{
						menu = new CMDControlMenu();
						menu.setVisible(true);
					}catch(IOException e1){
						e1.printStackTrace();
					}
				}
			}
		});
		
		InputStream is = getClass().getResourceAsStream("/cmd.png");
		try{
			setIconImage(ImageIO.read(is));
		}catch (IOException e2) {
			e2.printStackTrace();
		}
		
		contentPane = new JPanel();
		contentPane.setBackground(Color.LIGHT_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnSaveBatch = new JButton("Save Batch");
		btnSaveBatch.setBounds(580, 297, 97, 23);
		contentPane.add(btnSaveBatch);
		
		JTextPane textPane = new JTextPane();
		textPane.setBounds(10, 226, 560, 94);
		contentPane.add(textPane);
		
		JEditorPane dtrpnNotFinish = new JEditorPane();
		dtrpnNotFinish.setEditable(false);
		dtrpnNotFinish.setText("NOT FINISH!");
		dtrpnNotFinish.setBounds(227, 74, 106, 20);
		contentPane.add(dtrpnNotFinish);
	}
}
