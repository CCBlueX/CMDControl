package net.ccbluex.cmdcontrol;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import net.ccbluex.cmdcontrol.Programms.CMDControl_BATCHMAKER;
import net.ccbluex.cmdcontrol.Programms.CMDControl_CONSOLE;

import javax.imageio.ImageIO;
import javax.swing.AbstractListModel;
import javax.swing.JButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import javax.swing.ListSelectionModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextPane;
import java.awt.Font;
import javax.swing.SwingConstants;

@SuppressWarnings("unused")
public class CMDControlMenu extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton CONSOLE;
	private JFrame frame;
	private CMDControl_CONSOLE cmdcc;
	private CMDControl_BATCHMAKER cmdcbm;
	private JButton BATCHMAKER;

	/**
	 * Create the frame.
	 * @throws IOException 
	 */
	public CMDControlMenu() throws IOException {
		setResizable(false);
		InputStream is = getClass().getResourceAsStream("/cmd.png");
		try{
			setIconImage(ImageIO.read(is));
		}catch(IOException e2){
			e2.printStackTrace();
		}
		setTitle("CMDControl: Menu");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 317, 187);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		frame = this;
		
		CONSOLE = new JButton("Start: CONSOLE");
		CONSOLE.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e){
				try{
					cmdcc = new CMDControl_CONSOLE(new String[]{"Command:", "Repeat:", "Repeat pause (Milliseconds):", "Repeats:"});
					cmdcc.setVisible(true);
					frame.setVisible(false);
				}catch (IOException e1){
					e1.printStackTrace();
				}
			}
		});
		CONSOLE.setBounds(10, 11, 291, 23);
		contentPane.add(CONSOLE);
		
		BATCHMAKER = new JButton("Start: BATCHMAKER");
		BATCHMAKER.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e){
				cmdcbm = new CMDControl_BATCHMAKER();
				cmdcbm.setVisible(true);
				frame.setVisible(false);
			}
		});
		BATCHMAKER.setBounds(10, 45, 291, 23);
		contentPane.add(BATCHMAKER);
		
		JTextPane txtpnMakedByCcbluex = new JTextPane();
		txtpnMakedByCcbluex.setEditable(false);
		txtpnMakedByCcbluex.setText("                                 MAKED By CCBlueX");
		txtpnMakedByCcbluex.setBounds(10, 127, 291, 20);
		contentPane.add(txtpnMakedByCcbluex);
	}
}