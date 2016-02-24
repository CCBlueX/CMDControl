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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CMDControl_BATCHMAKER extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextPane BatchText;
	private JButton btnSaveBatch;

	/**
	 * Create the frame.
	 */
	public CMDControl_BATCHMAKER() {
		setAutoRequestFocus(false);
		setResizable(false);
		setTitle("CMDControl: BATCHMAKER");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 1000, 565);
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
		
		btnSaveBatch = new JButton("Save Batch");
		btnSaveBatch.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e){
				
			}
		});
		btnSaveBatch.setBounds(10, 495, 974, 30);
		contentPane.add(btnSaveBatch);
		
		BatchText = new JTextPane();
		BatchText.setText("@echo off\r\necho Hello!");
		BatchText.setBounds(0, 0, 994, 484);
		contentPane.add(BatchText);
	}
}
