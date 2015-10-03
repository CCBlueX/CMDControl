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
import java.io.IOException;
import java.io.InputStream;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Cursor;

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

	/**
	 * Create the frame.
	 */
	public CMDControlFrame() {
		InputStream is = getClass().getResourceAsStream("/cmd.png");
		try{
			setIconImage(ImageIO.read(is));
		}catch (IOException e2) {
			e2.printStackTrace();
		}
		setResizable(false);
		setForeground(Color.GRAY);
		setAlwaysOnTop(true);
		setTitle("CMDControl");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 938, 239);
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
						Wiederholungen_anzeige.setText("Wiederholungen: 0/1");
						try{
							Runtime.getRuntime().exec("cmd /c " + Befehl.getText());
							Wiederholungen_anzeige.setText("Wiederholungen: 1/1");
						}catch (IOException e1){
							e1.printStackTrace();
						}
						bt.setText("Start");
						Wiederholungen_anzeige.setText("Wiederholungen: 0/0");
						setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
						bt.setEnabled(true);
					}else{
						int wo = Integer.parseInt(Wiederholungen.getText());
						int wp = Integer.parseInt(Wiederholungs_pause.getText());
						Wiederholungen_anzeige.setText("Wiederholungen: 0/" + wo);
						setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
						bt.setEnabled(false);
						try{
							for(i = 0; i < wo; i++){
								Runtime.getRuntime().exec("cmd /c " + Befehl.getText());
								Wiederholungen_anzeige.setText("Wiederholungen: " + i + "/" + wo);
								Thread.sleep(wp);
							}
						}catch (IOException | InterruptedException e1){
							e1.printStackTrace();
						}
						bt.setText("Start");
						Wiederholungen_anzeige.setText("Wiederholungen: 0/0");
						setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
						bt.setEnabled(true);
					}
				}
			}
		});
		
		Befehl = new JTextField();
		Befehl.setColumns(10);
		
		JTextPane TXTBefehl = new JTextPane();
		TXTBefehl.setEditable(false);
		TXTBefehl.setText("Befehl: ");
		
		checkbox_Wiederholung = new JCheckBox("Wiederholung");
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
		
		JTextPane TXTWiederholungspause = new JTextPane();
		TXTWiederholungspause.setEditable(false);
		TXTWiederholungspause.setText("Wiederholungs pause (Milli): ");
		
		JTextPane TXTWiederholungen = new JTextPane();
		TXTWiederholungen.setEditable(false);
		TXTWiederholungen.setText("Wiederholungen: ");
		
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
		Wiederholungen_anzeige.setText("Wiederholungen: 0/0 ");
		Wiederholungen_anzeige.setEditable(false);
		
		JTextPane txtpnCmdcontrolByIzuna = new JTextPane();
		txtpnCmdcontrolByIzuna.setText("CMDControl By Izuna Seikatsu\r\nIzuna Seikatsu on YouTube: http://adf.ly/s2nCG");
		txtpnCmdcontrolByIzuna.setEditable(false);
		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(Wiederholungen_anzeige, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addGap(758))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(checkbox_Wiederholung)
							.addContainerGap(784, Short.MAX_VALUE))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING, false)
								.addGroup(gl_contentPane.createSequentialGroup()
									.addComponent(txtpnCmdcontrolByIzuna, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
									.addComponent(btnStart))
								.addGroup(Alignment.LEADING, gl_contentPane.createSequentialGroup()
									.addComponent(TXTBefehl, GroupLayout.PREFERRED_SIZE, 92, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.UNRELATED)
									.addComponent(Befehl))
								.addGroup(Alignment.LEADING, gl_contentPane.createSequentialGroup()
									.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING, false)
										.addComponent(TXTWiederholungen, Alignment.LEADING, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
										.addComponent(TXTWiederholungspause, Alignment.LEADING, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
									.addPreferredGap(ComponentPlacement.RELATED)
									.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
										.addComponent(Wiederholungen)
										.addComponent(Wiederholungs_pause, GroupLayout.DEFAULT_SIZE, 733, Short.MAX_VALUE))))
							.addContainerGap())))
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addComponent(TXTBefehl, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(Befehl, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(checkbox_Wiederholung)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(TXTWiederholungspause, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addComponent(Wiederholungs_pause, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(TXTWiederholungen, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(Wiederholungen_anzeige, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addComponent(Wiederholungen, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
						.addComponent(txtpnCmdcontrolByIzuna, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnStart))
					.addContainerGap(21, Short.MAX_VALUE))
		);
		contentPane.setLayout(gl_contentPane);
	}
}
