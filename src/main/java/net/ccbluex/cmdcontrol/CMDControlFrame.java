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
	private JTextPane Wiederholungen_anzeige;
	@SuppressWarnings("unused")
	private int language;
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
		setResizable(false);
		setForeground(Color.GRAY);
		setAlwaysOnTop(true);
		setTitle("CMDControl 1.1");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 939, 239);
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
						Wiederholungen_anzeige.setText(repeats + ": 0/1");
						try{
							Runtime.getRuntime().exec("cmd /c " + Befehl.getText());
							Wiederholungen_anzeige.setText(repeats + ": 1/1");
						}catch (IOException e1){
							e1.printStackTrace();
						}
						bt.setText("Start");
						Wiederholungen_anzeige.setText(repeats + ": 0/0");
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
		
		Wiederholungen_anzeige = new JTextPane();
		Wiederholungen_anzeige.setText(repeats + ": 0/0 ");
		Wiederholungen_anzeige.setEditable(false);
		
		JTextPane txtpnCmdcontrolByIzuna = new JTextPane();
		txtpnCmdcontrolByIzuna.setText("CMDControl By CCBlueX\r\nCCBlueX Website: https://ccbluex.net/");
		txtpnCmdcontrolByIzuna.setEditable(false);
		
		JSeparator separator = new JSeparator();
		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
								.addComponent(TXTWiederholungspause, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addComponent(TXTWiederholungen, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
							.addGap(18)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
								.addComponent(Wiederholungen, GroupLayout.DEFAULT_SIZE, 750, Short.MAX_VALUE)
								.addComponent(Wiederholungs_pause, GroupLayout.DEFAULT_SIZE, 733, Short.MAX_VALUE)))
						.addComponent(checkbox_Wiederholung)
						.addComponent(Wiederholungen_anzeige, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING, false)
							.addGroup(Alignment.LEADING, gl_contentPane.createSequentialGroup()
								.addComponent(txtpnCmdcontrolByIzuna, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addGap(112)
								.addComponent(separator, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(btnStart))
							.addGroup(Alignment.LEADING, gl_contentPane.createSequentialGroup()
								.addComponent(TXTBefehl, GroupLayout.PREFERRED_SIZE, 92, GroupLayout.PREFERRED_SIZE)
								.addPreferredGap(ComponentPlacement.UNRELATED)
								.addComponent(Befehl, GroupLayout.PREFERRED_SIZE, 673, GroupLayout.PREFERRED_SIZE)
								.addGap(18)
								.addComponent(list, GroupLayout.PREFERRED_SIZE, 115, GroupLayout.PREFERRED_SIZE))))
					.addGap(96))
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addContainerGap()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
								.addComponent(TXTBefehl, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addComponent(Befehl, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
						.addComponent(list))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(checkbox_Wiederholung)
							.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
							.addComponent(TXTWiederholungspause, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addComponent(Wiederholungs_pause, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addComponent(TXTWiederholungen, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(Wiederholungen, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(Wiederholungen_anzeige, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
							.addComponent(txtpnCmdcontrolByIzuna, Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addComponent(separator, GroupLayout.PREFERRED_SIZE, 19, GroupLayout.PREFERRED_SIZE))
						.addComponent(btnStart))
					.addContainerGap())
		);
		contentPane.setLayout(gl_contentPane);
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
