package net.ccbluex.cmdcontrol.gui;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import net.ccbluex.cmdcontrol.CMDControl;
import net.ccbluex.cmdcontrol.util.ConsoleTypes;

import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextPane;
import javax.swing.JCheckBox;
import javax.swing.JSpinner;
import javax.swing.JButton;
import javax.swing.JProgressBar;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SpinnerNumberModel;
import javax.swing.JScrollPane;

@SuppressWarnings({"rawtypes", "unchecked"})
public class Console extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	private JTextField command;
	private JComboBox type;
	private JLabel lblType;
	private JLabel lblCommand;
	private JCheckBox chckbxRepeat;
	private JSpinner repeats;
	private JLabel lblRepeats;
	private JTextPane output;
	private JButton btnStart;
	private JProgressBar progressBar;
	private JScrollPane outputscrollPane;
	private JLabel lblRepeatWait;
	private JSpinner repeattime;

	/**
	 * Create the frame.
	 */
	public Console() {
		setTitle("CMDControl: Console");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 800, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		command = new JTextField();
		command.setBounds(10, 25, 764, 20);
		contentPane.add(command);
		command.setColumns(10);
		
		lblCommand = new JLabel("Command:");
		lblCommand.setBounds(10, 11, 764, 14);
		contentPane.add(lblCommand);
		
		type = new JComboBox();
		type.setModel(new DefaultComboBoxModel(ConsoleTypes.values()));
		type.setBounds(10, 65, 85, 20);
		contentPane.add(type);
		
		lblType = new JLabel("Type:");
		lblType.setBounds(10, 51, 46, 14);
		contentPane.add(lblType);
		
		chckbxRepeat = new JCheckBox("Repeat");
		chckbxRepeat.setBounds(10, 92, 768, 23);
		contentPane.add(chckbxRepeat);
		
		repeats = new JSpinner();
		repeats.setModel(new SpinnerNumberModel(1, 1, 10000, 1));
		repeats.setBounds(10, 130, 215, 20);
		contentPane.add(repeats);
		
		lblRepeats = new JLabel("Repeats:");
		lblRepeats.setBounds(10, 115, 46, 14);
		contentPane.add(lblRepeats);
		
		btnStart = new JButton("Start");
		btnStart.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Thread run = new Thread(new Runnable() {
					
					@Override
					public void run() {
						output.setText(output.getText() + "\n" + "Command: Start");
						progressBar.setMaximum(chckbxRepeat.isSelected() ? Integer.parseInt(String.valueOf(repeats.getValue())) : 1);
						progressBar.setValue(0);
						for(int i = 0; i < (chckbxRepeat.isSelected() ? Integer.parseInt(String.valueOf(repeats.getValue())) : 1); i++) {
							try{
								Process pro = Runtime.getRuntime().exec(type.getSelectedItem() + " /c " + command.getText());
								//INPUT
								InputStream in = pro.getInputStream();
								InputStreamReader inr = new InputStreamReader(in);
								BufferedReader inbuff = new BufferedReader(inr);
								//ERROR INPUT
								InputStream inerror = pro.getErrorStream();
								InputStreamReader inerrorr = new InputStreamReader(inerror);
								BufferedReader inerrorbuff = new BufferedReader(inerrorr);
								
								String line;
								while((line = inbuff.readLine()) != null)
									output.setText(output.getText() + "\n" + line);
								
								while((line = inerrorbuff.readLine()) != null)
									output.setText(output.getText() + "\n" + line);
								
								progressBar.setValue(i);
							}catch(IOException e1) {
								output.setText(output.getText() + "\n" + "The command can not run.\n" + e1.getMessage());
							}
							if(chckbxRepeat.isSelected()) {
								try{
									Thread.sleep(Integer.parseInt(String.valueOf(repeattime.getValue())));
								}catch(NumberFormatException | InterruptedException e) {
									e.printStackTrace();
								}
							}
						}
						progressBar.setValue(0);
						output.setText(output.getText() + "\n" + "Command: Finish");
					}
				}, "Run");
				run.start();
			}
		});
		btnStart.setBounds(646, 150, 128, 23);
		contentPane.add(btnStart);
		
		progressBar = new JProgressBar();
		progressBar.setStringPainted(true);
		progressBar.setBounds(10, 153, 626, 20);
		contentPane.add(progressBar);
		
		output = new JTextPane();
		output.setEditable(false);
		output.setBounds(1, 1, 762, 2);
		contentPane.add(output);
		outputscrollPane = new JScrollPane(output);
		outputscrollPane.setBounds(10, 184, 764, 166);
		contentPane.add(outputscrollPane);
		
		repeattime = new JSpinner();
		repeattime.setBounds(233, 130, 215, 20);
		contentPane.add(repeattime);
		
		lblRepeatWait = new JLabel("Repeat wait:");
		lblRepeatWait.setBounds(233, 115, 85, 14);
		contentPane.add(lblRepeatWait);
		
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