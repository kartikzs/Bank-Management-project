package Bank_Management;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener{
	
	
	JButton login, clear, signup;
	JTextField IdTextField;
	JPasswordField PassTextField;
	private JButton Signup;
	
	Login() {
	
	setTitle("bank");
	
	setLayout(null);
	
	ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("image/bnk.png"));
	Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
	ImageIcon i3 = new ImageIcon(i2);
	JLabel lable = new JLabel(i3);
	lable.setBounds(70, 10, 100, 100);
	add(lable);
	
	JLabel text = new JLabel ("WELCOME");
	text.setFont(new Font("Osward", Font.BOLD, 30));
	text.setBounds(200, 30, 400, 70);
	add(text);
	
	JLabel ID = new JLabel ("LOGIN ID:");
	ID.setFont(new Font("Raleway", Font.BOLD, 20));
	ID.setBounds(120, 150, 150, 70);
	add(ID);
	
    IdTextField = new JTextField();
	IdTextField.setBounds(300, 170, 250, 30);
	IdTextField.setFont(new Font("Arial", Font.BOLD, 14));
	add(IdTextField);
	 
	JLabel PASS = new JLabel ("PASSWORD:");
	PASS.setFont(new Font("Raleway", Font.BOLD, 20));
	PASS.setBounds(120, 200, 150, 70);
	add(PASS);
	
	PassTextField = new JPasswordField();
	PassTextField.setBounds(300, 220, 250, 30);
	add(PassTextField);

	login = new JButton("LOGIN");
	login.setBounds(300, 280, 100, 50);
	login.setBackground(Color.BLACK);
	login.setForeground(Color.WHITE);
	login.addActionListener(this);
	add(login);
	
	clear = new JButton("CLEAR");
	clear.setBounds(450, 280, 100, 50);
	clear.setBackground(Color.BLACK);                                  
	clear.setForeground(Color.WHITE);
	clear.addActionListener(this);
	add(clear);
	
	Signup = new JButton("Signup");
	Signup.setBounds(300, 350, 250, 50);
	Signup.setBackground(Color.BLACK);
	Signup.setForeground(Color.WHITE);
	Signup.addActionListener(this);
	add(Signup);
	
	
	getContentPane().setBackground(Color.WHITE);
	
	setSize(800, 450);
	setVisible(true);
	setLocation(200, 150 );
	
	}
		
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource() == clear) {
			IdTextField.setText("");
			PassTextField.setText("");
			
		}else if(ae.getSource() == login){
			conn conn = new conn();
			String cardnumber = IdTextField.getText();
			String pinnumber = PassTextField.getText();
			String query = "select *from login where cardnumber ='"+cardnumber+"'and pin ='"+pinnumber+"'";
			try {
				ResultSet rs = conn.s.executeQuery(query);
				if(rs.next()) {
					setVisible(false);
					new Transaction(pinnumber).setVisible(true);
				}else {
					JOptionPane.showMessageDialog(null, "Incorrect Card Number or Pin");
				}
			}catch(Exception e){
				System.out.println(e);
			}
			
		}else if(ae.getSource() == Signup) {
			setVisible(false);
			new signupone().setVisible(true);
		}
		
	}
public static void main(String args[]) {
	new Login();
}
}
