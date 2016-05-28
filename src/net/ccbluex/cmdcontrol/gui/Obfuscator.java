package net.ccbluex.cmdcontrol.gui;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import net.ccbluex.cmdcontrol.CMDControl;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;

public class Obfuscator extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField input;
	private JTextField output;
	private JLabel lblInput;
	private JLabel lblOutput;
	private JButton btnObfuscate;

	/**
	 * Create the frame.
	 */
	public Obfuscator() {
		setTitle("CMDControl: Obfuscator");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 450, 160);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		input = new JTextField();
		input.setBounds(10, 15, 414, 20);
		contentPane.add(input);
		input.setColumns(10);
		
		lblInput = new JLabel("Input");
		lblInput.setBounds(10, 0, 414, 14);
		contentPane.add(lblInput);
		
		output = new JTextField();
		output.setColumns(10);
		output.setBounds(10, 61, 414, 20);
		contentPane.add(output);
		
		lblOutput = new JLabel("Output");
		lblOutput.setBounds(10, 46, 414, 14);
		contentPane.add(lblOutput);
		
		btnObfuscate = new JButton("Obfuscate");
		btnObfuscate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try{
					File input_ = new File(input.getText());
					File output_ = new File(output.getText());
					if(!input_.exists()) {
						JOptionPane.showMessageDialog(contentPane, "The Input file exist not.", "ERROR!", JOptionPane.ERROR_MESSAGE);
						return;
					}
//					if(!output_.exists())
//						output_.createNewFile();
					/* Reading */
					String input_string = "";
				    FileReader fr = new FileReader(input_);
				    BufferedReader br = new BufferedReader(fr);
				    String line;
				    while((line = br.readLine()) != null)
						input_string = input_string + line + "\n";
				    br.close();
				    /* Obfuscation */
				    String string_obfuscate = input_string; // CURRENT IN WORKING...
				    /* Saving */
					FileWriter fw = new FileWriter(output_);
					fw.write(string_obfuscate);
					fw.close();
					JOptionPane.showMessageDialog(contentPane, "The file is now obfuscated.", "Finish!", JOptionPane.INFORMATION_MESSAGE);
				}catch(Exception e1) {
					e1.printStackTrace();
					JOptionPane.showMessageDialog(contentPane, "The file can not obfuscate!", "ERROR!", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnObfuscate.setBounds(10, 87, 414, 23);
		contentPane.add(btnObfuscate);
		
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
}