package net.ccbluex.cmdcontrol.gui;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.security.SecureRandom;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import net.ccbluex.cmdcontrol.CMDControl;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JFileChooser;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Obfuscator extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField input;
	private JLabel lblInput;
	private JButton btnObfuscate;

	/**
	 * Create the frame.
	 */
	public Obfuscator() {
		setTitle("CMDControl: Obfuscator");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 450, 115);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		
		input = new JTextField();
		input.setBounds(10, 15, 300, 20);
		contentPane.add(input);
		input.setColumns(10);
		
		lblInput = new JLabel("Input");
		lblInput.setBounds(10, 0, 414, 14);
		contentPane.add(lblInput);
		
		btnObfuscate = new JButton("Obfuscate");
		btnObfuscate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try{
					File input_ = new File(input.getText());
					if(!input_.exists()) {
						JOptionPane.showMessageDialog(contentPane, "The Input file exist not.", "ERROR!", JOptionPane.ERROR_MESSAGE);
						return;
					};
					/* Reading */
					String input_string = "";
				    FileReader fr = new FileReader(input_);
				    BufferedReader br = new BufferedReader(fr);
				    String line;
				    while((line = br.readLine()) != null)
						input_string = input_string + line + "\n";
				    br.close();
				    /* Obfuscation */
				    input_string.replace("\n", "");
				    String string_obfuscate = "";
				    for(char c : input_string.toCharArray()) {
				    	string_obfuscate = string_obfuscate + "%" + randomString(5) + "%" + c;
				    }
				    /* Saving */
				    JFileChooser jFileChooser = new JFileChooser();
				    int backvalue = jFileChooser.showSaveDialog(null);
				    if(backvalue == JFileChooser.APPROVE_OPTION) {
						FileWriter fw = new FileWriter(jFileChooser.getSelectedFile());
						fw.write(string_obfuscate);
						fw.close();
						JOptionPane.showMessageDialog(contentPane, "The file is now obfuscated.", "Finish!", JOptionPane.INFORMATION_MESSAGE);
				    }
				}catch(Exception e1) {
					e1.printStackTrace();
					JOptionPane.showMessageDialog(contentPane, "The file can not obfuscate!", "ERROR!", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnObfuscate.setBounds(10, 40, 414, 23);
		contentPane.add(btnObfuscate);
		
		JButton btnSelect = new JButton("Select");
		btnSelect.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			    JFileChooser jFileChooser = new JFileChooser();
			    int backvalue = jFileChooser.showOpenDialog(null);
			    if(backvalue == JFileChooser.APPROVE_OPTION) {
					input.setText(jFileChooser.getSelectedFile().getPath());
			    }
			}
		});
		btnSelect.setBounds(320, 14, 104, 23);
		contentPane.add(btnSelect);
		
		/* Menu open if closing */
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				JFrame thisframe = (JFrame)e.getSource();
				if(thisframe.isVisible()) {
					thisframe.setVisible(false);
					thisframe.dispose();
					Menu menu = new Menu();
					menu.setVisible(true);
				}
			}
		});
		
		/* Icon */
		try{
			setIconImage(ImageIO.read(CMDControl.icon));
		}catch(IOException e1) {
			e1.printStackTrace();
		}
	}
	
	static final String AB = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
	static SecureRandom rnd = new SecureRandom();
	
	private String randomString(int len) {
		StringBuilder sb = new StringBuilder( len );
		for(int i = 0; i < len; i++ )
			sb.append(AB.charAt(rnd.nextInt(AB.length())));
		return sb.toString();
	}
}