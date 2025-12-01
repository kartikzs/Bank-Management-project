package Bank_Management;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class signupthree extends JFrame implements ActionListener {
	JRadioButton r1,r2,r3,r4;
	JCheckBox c1,c2,c3,c4,c5,c6,c7;
	JButton Submit, Cancel;
	String formno;
	
	signupthree( String formno){
		this.formno = formno;
		setLayout(null);
		
		JLabel l1 = new JLabel ("Page 3: Account details");
		l1.setFont(new Font("Railway", Font.BOLD, 22));
		l1.setBounds(270, 10, 250, 50);
		l1.setBackground(Color.WHITE);
		add(l1);
		
		JLabel type= new JLabel ("Account Type");
		type.setFont(new Font("Railway", Font.BOLD, 22));
		type.setBounds(100, 50, 200, 50);
		add(type);
		
		r1= new JRadioButton("Saving Account");
		r1.setFont(new Font("Railway", Font.BOLD,16));
		r1.setBounds(100, 90, 200, 50);
		add(r1);
		
		r2= new JRadioButton("Fixed Deposit");
		r2.setFont(new Font("Railway", Font.BOLD,16));
		r2.setBounds(300, 90, 200, 50);
		add(r2);
		
		r3= new JRadioButton("Current Account");
		r3.setFont(new Font("Railway", Font.BOLD,16));
		r3.setBounds(100, 130, 200, 50);
		add(r3);
		
		r4= new JRadioButton("Reoccuring Deposit");
		r4.setFont(new Font("Railway", Font.BOLD,16));
		r4.setBounds(300, 130, 200, 50);
		add(r4);
		
		ButtonGroup groupaccount = new ButtonGroup();
		groupaccount.add(r1);
		groupaccount.add(r2);
		groupaccount.add(r3);
		groupaccount.add(r4);
		
		JLabel card= new JLabel ("Card Number");
		card.setFont(new Font("Railway", Font.BOLD, 22));
		card.setBounds(100, 200, 200, 50);
		add(card);
		
		JLabel number= new JLabel ("XXXX-XXXX-XXXX-2134");
		number.setFont(new Font("Railway", Font.BOLD, 22));
		number.setBounds(350, 200, 300, 50);
		add(number);
		
		JLabel detail= new JLabel ("Enter 16 Digit Number");
		detail.setFont(new Font("Railway", Font.BOLD, 14));
		detail.setBounds(100, 240, 400, 30);
		add(detail);
		
		JLabel pin= new JLabel ("PIN:");
		pin.setFont(new Font("Railway", Font.BOLD, 22));
		pin.setBounds(100, 270, 200, 50);
		add(pin);
		
		JLabel pnumber= new JLabel ("XXXX");
		pnumber.setFont(new Font("Railway", Font.BOLD, 22));
		pnumber.setBounds(350, 270, 200, 50);
		add(pnumber);
		
		JLabel pdetail= new JLabel ("enter 4 Digit Password");
		pdetail.setFont(new Font("Railway", Font.BOLD, 14));
		pdetail.setBounds(100, 300, 400, 70);
		add(pdetail);
		
		JLabel service= new JLabel ("Services Required:");
		service.setFont(new Font("Railway", Font.BOLD, 22));
		service.setBounds(100, 340, 200, 70);
		add(service);
		
		c1 = new JCheckBox("ATM CARD");
		c1.setBackground(Color.WHITE);
		c1.setFont(new Font("Raleway",Font.BOLD, 16));
		c1.setBounds(100, 390, 200, 30);
		add(c1);
		
		c2 = new JCheckBox("Internet Banking");
		c2.setBackground(Color.WHITE);
		c2.setFont(new Font("Raleway",Font.BOLD, 16));
		c2.setBounds(300, 390, 200, 30);
		add(c2);
		
		c3 = new JCheckBox("Mobile Banking");
		c3.setBackground(Color.WHITE);
		c3.setFont(new Font("Raleway",Font.BOLD, 16));
		c3.setBounds(100, 440, 200, 30);
		add(c3);
		
		c4 = new JCheckBox("EMAIL & SMS Alerts");
		c4.setBackground(Color.WHITE);
		c4.setFont(new Font("Raleway",Font.BOLD, 16));
		c4.setBounds(300, 440, 200, 30);
		add(c4);
		
		c5 = new JCheckBox("Cheque Book  ");
		c5.setBackground(Color.WHITE);
		c5.setFont(new Font("Raleway",Font.BOLD, 16));
		c5.setBounds(100, 490, 200, 30);
		add(c5);
		
		c6 = new JCheckBox("E-statement");
		c6.setBackground(Color.WHITE);
		c6.setFont(new Font("Raleway",Font.BOLD, 16));
		c6.setBounds(300, 490, 200, 30);
		add(c6);
		
		c7 = new JCheckBox("I hereby declares that above entered details are correct");
		c7.setBackground(Color.WHITE);
		c7.setFont(new Font("Raleway",Font.BOLD, 14));
		c7.setBounds(100, 520, 650, 30);
		add(c7);
		
		Submit = new JButton("SUBMIT");
		Submit.setBackground(Color.BLACK);
		Submit.setForeground(Color.WHITE);
		Submit.setFont(new Font("Raleway",Font.BOLD, 18));
		Submit.setBounds(300, 600, 150, 50);
		Submit.addActionListener(this);
		add(Submit);
		
		Cancel = new JButton("Cancel");
		Cancel.setBackground(Color.BLACK);
		Cancel.setForeground(Color.WHITE);
		Cancel.setFont(new Font("Raleway",Font.BOLD, 18));
		Cancel.setBounds(450, 600, 150, 50);
		Cancel.addActionListener(this);
		add(Cancel);
		
		getContentPane().setBackground(Color.WHITE);
		
		setSize(900,850);
		setLocation(350,0);
		setVisible(true);
	
	}
	public void actionPerformed (ActionEvent ae) {
	if(ae.getSource()== Submit) {
		String accountType = null;
		if(r1.isSelected()){
			accountType ="Saving Account";
		}else if(r2.isSelected()) {
			accountType ="Fixed Deposit Account";
		}else if(r3.isSelected()) {
			accountType ="Current Account";
		}else if(r4.isSelected()) {
			accountType ="Reoccuring Deposit Account";
		}
		Random random = new Random();
		String cardnumber = ""+ Math.abs ((random.nextLong()% 90000000L) + 5040936000000000L);
		String pinnumber = ""+ Math.abs((random.nextLong() %9000L) + 1000L);
		
		String facility ="";
		if (c1.isSelected()) {
			facility = facility +"ATM Card";
		}else if(c2.isSelected()) {
			facility = facility +"Internet Banking";
		}else if (c3.isSelected()) {
			facility = facility +"Mobile Banking";
		}else if (c4.isSelected()) {
			facility = facility +"EMAIL & SMS Alerts";
		}else if (c5.isSelected()) {
			facility = facility +"Cheque Book";
		}else if (c6.isSelected()) {
			facility = facility +"E-Statement";
		}
		try {
			if(accountType.equals("")) {
				JOptionPane.showMessageDialog(null,"AccountType is required");
			}
			else {
				conn conn = new conn();
				String query1 ="insert into signupthree values('"+formno+"','"+accountType+"','"+cardnumber+"','"+pinnumber+"','"+facility+"')";
				String query2 ="insert into Login values('"+formno+"','"+cardnumber+"','"+pinnumber+"')";
				conn.s.executeUpdate(query1);
				conn.s.executeUpdate(query2);
				JOptionPane.showMessageDialog(null,"Card Number: "+ cardnumber + "\n Pin: "+ pinnumber);
			}
			
			setVisible (false);
			new Deposit(pinnumber).setVisible(false);
			
		}catch(Exception e){
			System.out.println(e);
		}
		
	}else if(ae.getSource()== Cancel) {
		setVisible(false);
		new Login().setVisible(true);
	}
	}

   public static void main(String args[]) {
	new signupthree("");
}
}

