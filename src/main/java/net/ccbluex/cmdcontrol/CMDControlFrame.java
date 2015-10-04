package net.ccbluex.cmdcontrol;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.JTextPane;
import javax.imageio.ImageIO;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Cursor;
import javax.swing.JSeparator;
import javax.swing.JList;
import javax.swing.AbstractListModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SpringLayout;
import javax.swing.JEditorPane;
import javax.swing.JProgressBar;

public class CMDControlFrame extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField Befehl;
	private JTextField Wiederholungs_pause;
	private JTextField Wiederholungen;
	private JCheckBox checkbox_Wiederholung;
	private JProgressBar pbs;
	String command = "programm start string load";
	String repeat = "programm start string load";
	String repeatpause = "programm start string load";
	String repeats = "programm start string load";

	/**
	 * Create the frame.
	 * @throws IOException 
	 */
	@SuppressWarnings({ "unchecked", "rawtypes", "serial" })
	public CMDControlFrame() throws IOException {
		final JList list = new JList();
		list.setModel(new AbstractListModel() {
			String[] values = new String[] {"English", "German"};
			public int getSize() {
				return values.length;
			}
			public Object getElementAt(int index) {
				return values[index];
			}
		});
		list.setSelectedIndex(0);
		if(list.getSelectedIndex() == 0){
			String messages = "";
			Reader is = new InputStreamReader(getClass().getResourceAsStream("/eng.lang"));
	    	BufferedReader in = new BufferedReader(is);
			for(String s; (s = in.readLine()) != null;){
				messages = messages + "\n" + s;
			}
			in.close();
	    	is.close();
	    	String[] mess = messages.split("\n");
	    	command = mess[1];
	    	repeat = mess[2];
	    	repeatpause = mess[3];
	    	repeats = mess[4];
		}
		
		InputStream is = getClass().getResourceAsStream("/cmd.png");
		try{
			setIconImage(ImageIO.read(is));
		}catch (IOException e2) {
			e2.printStackTrace();
		}
		setForeground(Color.GRAY);
		setAlwaysOnTop(true);
		setTitle("CMDControl 1.2");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 970, 250);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		JButton btnStart = new JButton("Start");
		btnStart.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e){
				JButton bt = (JButton)e.getSource();
				int i;
				if(bt.getText().equalsIgnoreCase("Start")){
					if(!checkbox_Wiederholung.isSelected()){
						bt.setEnabled(false);
						setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
						bt.setText("Stop");
						pbs.setValue(0);
						pbs.setMaximum(1);
						try{
							Runtime.getRuntime().exec("cmd /c " + Befehl.getText());
							pbs.setValue(1);
						}catch (IOException e1){
							e1.printStackTrace();
						}
						bt.setText("Start");
						pbs.setValue(0);
						pbs.setM
						setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
						bt.setEnabled(true);
					}else{
						int wo = Integer.parseInt(Wiederholungen.getText());
						int wp = Integer.parseInt(Wiederholungs_pause.getText());
						Wiederholungen_anzeige.setText(repeats + ": 0/" + wo);
						setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
						bt.setEnabled(false);
						try{
							for(i = 0; i < wo; i++){
								Runtime.getRuntime().exec("cmd /c " + Befehl.getText());
								Wiederholungen_anzeige.setText(repeats + ": " + i + "/" + wo);
								Thread.sleep(wp);
							}
						}catch (IOException | InterruptedException e1){
							e1.printStackTrace();
						}
						bt.setText("Start");
						Wiederholungen_anzeige.setText(repeats + ": 0/0");
						setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
						bt.setEnabled(true);
					}
				}
			}
		});
		
		Befehl = new JTextField();
		Befehl.setColumns(10);
		
		final JTextPane TXTBefehl = new JTextPane();
		TXTBefehl.setEditable(false);
		TXTBefehl.setText(command + ": ");
		
		checkbox_Wiederholung = new JCheckBox(repeat);
		checkbox_Wiederholung.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JCheckBox box = (JCheckBox)e.getSource();
				if(box.isSelected()){
					Wiederholungen.setEnabled(true);
					Wiederholungs_pause.setEnabled(true);
				}else{
					Wiederholungen.setEnabled(false);
					Wiederholungs_pause.setEnabled(false);
				}
			}
		});
		
		Wiederholungs_pause = new JTextField();
		Wiederholungs_pause.setText("0");
		Wiederholungs_pause.setEnabled(false);
		Wiederholungs_pause.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
              char c = e.getKeyChar();      
              if (!((Character.isDigit(c) ||
                 (c == KeyEvent.VK_BACK_SPACE) ||
                 (c == KeyEvent.VK_DELETE)))) {
                   getToolkit().beep();
                   e.consume();
              }
            }
          });
		Wiederholungs_pause.setColumns(10);
		
		final JTextPane TXTWiederholungspause = new JTextPane();
		TXTWiederholungspause.setEditable(false);
		TXTWiederholungspause.setText(repeatpause + ": ");
		
		final JTextPane TXTWiederholungen = new JTextPane();
		TXTWiederholungen.setEditable(false);
		TXTWiederholungen.setText(repeats + ": ");
		
		Wiederholungen = new JTextField();
		Wiederholungen.setText("0");
		Wiederholungen.setEnabled(false);
		Wiederholungen.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
              char c = e.getKeyChar();      
              if(!((Character.isDigit(c) | (c == KeyEvent.VK_BACK_SPACE) | (c == KeyEvent.VK_DELETE)))) {
                   getToolkit().beep();
                   e.consume();
              }
            }
          });
		Wiederholungen.setColumns(10);
		
		JTextPane txtpnCmdcontrolByIzuna = new JTextPane();
		txtpnCmdcontrolByIzuna.setText("CMDControl By CCBlueX\r\nCCBlueX Website: https://ccbluex.net/");
		txtpnCmdcontrolByIzuna.setEditable(false);
		
		JSeparator separator = new JSeparator();
		SpringLayout sl_contentPane = new SpringLayout();
		sl_contentPane.putConstraint(SpringLayout.SOUTH, TXTBefehl, -150, SpringLayout.SOUTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.NORTH, checkbox_Wiederholung, 6, SpringLayout.SOUTH, TXTBefehl);
		sl_contentPane.putConstraint(SpringLayout.WEST, checkbox_Wiederholung, 0, SpringLayout.WEST, TXTWiederholungspause);
		sl_contentPane.putConstraint(SpringLayout.EAST, btnStart, 0, SpringLayout.EAST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.WEST, txtpnCmdcontrolByIzuna, 0, SpringLayout.WEST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.SOUTH, txtpnCmdcontrolByIzuna, 0, SpringLayout.SOUTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.WEST, TXTBefehl, 0, SpringLayout.WEST, TXTWiederholungspause);
		sl_contentPane.putConstraint(SpringLayout.EAST, TXTBefehl, 107, SpringLayout.WEST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.NORTH, list, 5, SpringLayout.NORTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.WEST, list, 808, SpringLayout.WEST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.EAST, list, 923, SpringLayout.WEST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.NORTH, Befehl, 16, SpringLayout.NORTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.WEST, Befehl, 117, SpringLayout.WEST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.EAST, Befehl, 790, SpringLayout.WEST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.NORTH, separator, 172, SpringLayout.NORTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.WEST, separator, 336, SpringLayout.WEST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.SOUTH, separator, 191, SpringLayout.NORTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.NORTH, Wiederholungs_pause, 82, SpringLayout.NORTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.WEST, Wiederholungs_pause, 173, SpringLayout.WEST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.EAST, Wiederholungs_pause, 923, SpringLayout.WEST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.NORTH, Wiederholungen, 108, SpringLayout.NORTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.WEST, Wiederholungen, 173, SpringLayout.WEST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.EAST, Wiederholungen, 923, SpringLayout.WEST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.NORTH, TXTWiederholungen, 108, SpringLayout.NORTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.WEST, TXTWiederholungen, 15, SpringLayout.WEST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.NORTH, TXTWiederholungspause, 82, SpringLayout.NORTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.WEST, TXTWiederholungspause, 15, SpringLayout.WEST, contentPane);
		contentPane.setLayout(sl_contentPane);
		contentPane.add(TXTWiederholungspause);
		contentPane.add(TXTWiederholungen);
		contentPane.add(Wiederholungen);
		contentPane.add(Wiederholungs_pause);
		contentPane.add(checkbox_Wiederholung);
		contentPane.add(txtpnCmdcontrolByIzuna);
		contentPane.add(separator);
		contentPane.add(btnStart);
		contentPane.add(TXTBefehl);
		contentPane.add(Befehl);
		contentPane.add(list);
		
		pbs = new JProgressBar();
		sl_contentPane.putConstraint(SpringLayout.EAST, pbs, 0, SpringLayout.EAST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.SOUTH, btnStart, -6, SpringLayout.NORTH, pbs);
		sl_contentPane.putConstraint(SpringLayout.SOUTH, pbs, -10, SpringLayout.SOUTH, contentPane);
		contentPane.add(pbs);
		
		list.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(list.getSelectedIndex() == 0){
					String messages = "";
					Reader is = new InputStreamReader(getClass().getResourceAsStream("/eng.lang"));
			    	BufferedReader in = new BufferedReader(is);
					try {
						for(String s; (s = in.readLine()) != null;){
							messages = messages + "\n" + s;
						}
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					try {
						in.close();
					} catch (IOException e2) {
						// TODO Auto-generated catch block
						e2.printStackTrace();
					}
			    	try {
						is.close();
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
			    	String[] mess = messages.split("\n");
			    	command = mess[1];
			    	repeat = mess[2];
			    	repeatpause = mess[3];
			    	repeats = mess[4];
				}else if(list.getSelectedIndex() == 1){
					String messages = "";
					Reader is = new InputStreamReader(getClass().getResourceAsStream("/ger.lang"));
			    	BufferedReader in = new BufferedReader(is);
					try {
						for(String s; (s = in.readLine()) != null;){
							messages = messages + "\n" + s;
						}
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					try {
						in.close();
					} catch (IOException e2) {
						// TODO Auto-generated catch block
						e2.printStackTrace();
					}
			    	try {
						is.close();
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
			    	String[] mess = messages.split("\n");
			    	command = mess[1];
			    	repeat = mess[2];
			    	repeatpause = mess[3];
			    	repeats = mess[4];
				}
				TXTBefehl.setText(command + ": ");
				TXTWiederholungspause.setText(repeatpause + ": ");
				TXTWiederholungen.setText(repeats + ": ");
				checkbox_Wiederholung.setText(repeat);
				Wiederholungen_anzeige.setText(repeats + ": 0/0 ");
			}
		});
		setVisible(true);
	}
}
