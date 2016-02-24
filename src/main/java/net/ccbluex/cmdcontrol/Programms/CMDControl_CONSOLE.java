package net.ccbluex.cmdcontrol.Programms;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import net.ccbluex.cmdcontrol.CMDControlMenu;

import javax.swing.JTextPane;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Console;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Frame;

import javax.swing.JSeparator;
import javax.swing.JOptionPane;
import javax.swing.JProgressBar;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JMenuItem;
import java.awt.List;
import javax.swing.JMenu;
import javax.swing.JPopupMenu;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import net.ccbluex.cmdcontrol.list.ConsoleTypes;
import javax.swing.JTextArea;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;

import java.awt.Button;

@SuppressWarnings({ "rawtypes", "unchecked" , "unused"})
public class CMDControl_CONSOLE extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public static CMDControl_CONSOLE maintance;
	public JPanel contentPane;
	public JTextField Command;
	public JTextField Repeat_pause;
	public JTextField Repeats;
	public JCheckBox checkbox_Repeat;
	public JProgressBar pbrc;
	public JTextPane TXTRepeatpause;
	public JTextPane TXTRepeats;
	public JTextPane TXTCommand;
	public JComboBox ConsoleTypeList;
	public JButton btnStop;
	public JButton btnStart;
	private Thread thr;
	private Boolean isRunning = false;
	private JTextPane Console;
	

	/**
	 * Create the frame.
	 * @throws IOException 
	 */
	public CMDControl_CONSOLE(String[] lang) throws IOException {
		try{
			maintance = this;
			setResizable(false);
			setVisible(true);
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
			setForeground(Color.WHITE);
			setTitle("CMDControl: CONSOLE");
			setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
			setBounds(100, 100, 853, 420);
			contentPane = new JPanel();
			contentPane.setBackground(Color.LIGHT_GRAY);
			contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
			setContentPane(contentPane);
			
			btnStart = new JButton("Start");
			btnStart.setBounds(759, 120, 78, 23);
			btnStart.addActionListener(new ActionListener() {
				@SuppressWarnings("deprecation")
				public void actionPerformed(ActionEvent e){
					JButton bt = (JButton)e.getSource();
					if(isRunning == false){
						thr = new Thread(new Runnable() {
							
							@Override
							public void run() {
								try{
									if(!checkbox_Repeat.isSelected()){
										btnStop.setVisible(true);
										btnStart.setVisible(false);
										pbrc.setMaximum(1);
										pbrc.setValue(0);
										isRunning = true;
										Console.setText(Console.getText() + "\n" + "Command: Start");
										try{
											Process pro = Runtime.getRuntime().exec(ConsoleTypeList.getSelectedItem() + " /c " + Command.getText());
											//INPUT
											InputStream in = pro.getInputStream();
											InputStreamReader inr = new InputStreamReader(in);
											BufferedReader inbuff = new BufferedReader(inr);
											//ERROR INPUT
											InputStream inerror = pro.getErrorStream();
											InputStreamReader inerrorr = new InputStreamReader(inerror);
											BufferedReader inerrorbuff = new BufferedReader(inerrorr);
											
											String line;
											while((line = inbuff.readLine()) != null){
												Console.setText(Console.getText() + "\n" + line);
											}
											
											while((line = inerrorbuff.readLine()) != null){
												Console.setText(Console.getText() + "\n" + line);
											}	
											pbrc.setValue(1);
										}catch(IOException e1){
											JOptionPane.showMessageDialog(CMDControl_CONSOLE.maintance, "ERROR: The command can not run!", "ERROR!", JOptionPane.ERROR_MESSAGE);
											Console.setText(Console.getText() + "\n" + "Command: ERROR");
										}
										pbrc.setMaximum(100);
										pbrc.setValue(0);
										btnStop.setVisible(false);
										btnStart.setVisible(true);
										isRunning = false;
										Console.setText(Console.getText() + "\n" + "Command: Finish");
									}else{
										try{
											int wo = Integer.parseInt(Repeats.getText());
											int wp = Integer.parseInt(Repeat_pause.getText());
											btnStop.setVisible(true);
											btnStart.setVisible(false);
											pbrc.setMaximum(wo);
											pbrc.setValue(0);
											isRunning = true;
											Console.setText(Console.getText() + "\n" + "Command: Start");
											try{
												for(int i = 0; i < wo; i++){
													Process pro = Runtime.getRuntime().exec(ConsoleTypeList.getSelectedItem() + " /c " + Command.getText());
													//INPUT
													InputStream in = pro.getInputStream();
													InputStreamReader inr = new InputStreamReader(in);
													BufferedReader inbuff = new BufferedReader(inr);
													//ERROR INPUT
													InputStream inerror = pro.getErrorStream();
													InputStreamReader inerrorr = new InputStreamReader(inerror);
													BufferedReader inerrorbuff = new BufferedReader(inerrorr);
													
													String line;
													while((line = inbuff.readLine()) != null){
														Console.setText(Console.getText() + "\n" + line);
													}
														
													while((line = inerrorbuff.readLine()) != null){
														Console.setText(Console.getText() + "\n" + line);
													}
														
													pbrc.setValue(i);
													Thread.sleep(wp);
												}
											}catch(IOException | InterruptedException e1){
												JOptionPane.showMessageDialog(CMDControl_CONSOLE.maintance, "ERROR: The command can not run!","ERROR!", JOptionPane.ERROR_MESSAGE);
												Console.setText(Console.getText() + "\n" + "Command: ERROR");
											}
											pbrc.setMaximum(100);
											pbrc.setValue(0);
											btnStop.setVisible(false);
											btnStart.setVisible(true);
											isRunning = false;
											Console.setText(Console.getText() + "\n" + "Command: Finish");
										}catch(NumberFormatException ne){
											JOptionPane.showMessageDialog(CMDControl_CONSOLE.maintance, "Set all Numbers if you use Repeat!", "ERROR!", JOptionPane.ERROR_MESSAGE);
										}
									}
								}catch(Exception e){
									e.printStackTrace();
								}
							}
						});
						thr.start();
					}else{
						pbrc.setMaximum(100);
						pbrc.setValue(0);
						btnStop.setVisible(false);
						btnStart.setVisible(true);
						Console.setText(Console.getText() + "\n" + "Command: Stop");
						thr.stop();
					}
				}
			});
			
			Command = new JTextField();
			Command.setBackground(Color.WHITE);
			Command.setBounds(173, 11, 664, 20);
			Command.setColumns(10);
			
			TXTCommand = new JTextPane();
			TXTCommand.setBackground(Color.LIGHT_GRAY);
			TXTCommand.setBounds(10, 11, 62, 20);
			TXTCommand.setEditable(false);
			TXTCommand.setText(lang[0]);
			
			checkbox_Repeat = new JCheckBox(lang[1]);
			checkbox_Repeat.setBackground(Color.LIGHT_GRAY);
			checkbox_Repeat.setBounds(10, 38, 73, 23);
			checkbox_Repeat.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					JCheckBox box = (JCheckBox)e.getSource();
					if(box.isSelected()){
						Repeats.setEnabled(true);
						Repeat_pause.setEnabled(true);
					}else{
						Repeats.setEnabled(false);
						Repeat_pause.setEnabled(false);
					}
				}
			});
			
			Repeat_pause = new JTextField();
			Repeat_pause.setBackground(Color.WHITE);
			Repeat_pause.setBounds(115, 68, 722, 20);
			Repeat_pause.setText("0");
			Repeat_pause.setEnabled(false);
			Repeat_pause.addKeyListener(new KeyAdapter() {
				public void keyTyped(KeyEvent e) {
	            	char c = e.getKeyChar();      
	            	if(!((Character.isDigit(c) || (c == KeyEvent.VK_BACK_SPACE) || (c == KeyEvent.VK_DELETE)))) {
	            		getToolkit().beep();
	            		e.consume();
	            	}
	            }
			});
			Repeat_pause.setColumns(10);
			
			TXTRepeatpause = new JTextPane();
			TXTRepeatpause.setBackground(Color.LIGHT_GRAY);
			TXTRepeatpause.setBounds(15, 68, 90, 20);
			TXTRepeatpause.setEditable(false);
			TXTRepeatpause.setText(lang[2]);
			
			TXTRepeats = new JTextPane();
			TXTRepeats.setBackground(Color.LIGHT_GRAY);
			TXTRepeats.setBounds(15, 89, 57, 20);
			TXTRepeats.setEditable(false);
			TXTRepeats.setText(lang[3]);
			
			Repeats = new JTextField();
			Repeats.setBackground(Color.WHITE);
			Repeats.setBounds(77, 89, 760, 20);
			Repeats.setText("0");
			Repeats.setEnabled(false);
			Repeats.addKeyListener(new KeyAdapter() {
				public void keyTyped(KeyEvent e) {
	            	char c = e.getKeyChar();      
	            	if(!((Character.isDigit(c) || (c == KeyEvent.VK_BACK_SPACE) || (c == KeyEvent.VK_DELETE)))) {
	            		getToolkit().beep();
	            		e.consume();
	            	}
	            }
			});
			Repeats.setColumns(10);
			
			pbrc = new JProgressBar();
			pbrc.setStringPainted(true);
			pbrc.setBounds(15, 120, 734, 25);
			contentPane.setLayout(null);
			contentPane.add(TXTRepeatpause);
			contentPane.add(TXTRepeats);
			contentPane.add(Repeat_pause);
			contentPane.add(Repeats);
			contentPane.add(checkbox_Repeat);
			contentPane.add(TXTCommand);
			contentPane.add(Command);
			contentPane.add(pbrc);
			contentPane.add(btnStart);
			
			ConsoleTypeList = new JComboBox();
			ConsoleTypeList.setModel(new DefaultComboBoxModel(ConsoleTypes.values()));
			ConsoleTypeList.setSelectedIndex(0);
			ConsoleTypeList.setBounds(82, 11, 81, 20);
			contentPane.add(ConsoleTypeList);
			
			btnStop = new JButton("Stop");
			btnStop.setBounds(759, 120, 78, 23);
			btnStop.setVisible(false);
			contentPane.add(btnStop);
			
			Console = new JTextPane();
			Console.setText("CONSOLE:\r\n");
			Console.setBounds(15, 156, 822, 224);
			contentPane.add(Console);
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private static void addPopup(Component component, final JPopupMenu popup) {
		component.addMouseListener(new MouseAdapter() {
			public void mousePressed(MouseEvent e) {
				if (e.isPopupTrigger()) {
					showMenu(e);
				}
			}
			public void mouseReleased(MouseEvent e) {
				if (e.isPopupTrigger()) {
					showMenu(e);
				}
			}
			private void showMenu(MouseEvent e) {
				popup.show(e.getComponent(), e.getX(), e.getY());
			}
		});
	}
}
