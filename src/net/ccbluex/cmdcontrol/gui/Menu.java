package net.ccbluex.cmdcontrol.gui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import net.ccbluex.cmdcontrol.CMDControl;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.awt.event.ActionEvent;

public class Menu extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	private Menu menu;
	
	private Console console;
	private Obfuscator obfuscator;
	
	/**
	 * Create the frame.
	 */
	public Menu() {
		this.menu = this;
		
		setResizable(false);
		setTitle("CMDControl");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 215, 120);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		/* Icon */
		try{
			setIconImage(ImageIO.read(CMDControl.icon));
		}catch(IOException e1) {
			e1.printStackTrace();
		}
		
		JLabel lblCmdcontrol = new JLabel("CMDControl");
		lblCmdcontrol.setHorizontalAlignment(SwingConstants.CENTER);
		lblCmdcontrol.setBounds(10, 1, 189, 14);
		contentPane.add(lblCmdcontrol);
		
		JButton btnConsole = new JButton("Console");
		btnConsole.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				console = new Console();
				console.setVisible(true);
				menu.setVisible(false);
			}
		});
		btnConsole.setBounds(10, 26, 189, 23);
		contentPane.add(btnConsole);
		
		JButton btnObfuscater = new JButton("Obfuscater");
		btnObfuscater.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				obfuscator = new Obfuscator();
				obfuscator.setVisible(true);
				menu.setVisible(false);
			}
		});
		btnObfuscater.setBounds(10, 60, 189, 23);
		contentPane.add(btnObfuscater);
	}
}