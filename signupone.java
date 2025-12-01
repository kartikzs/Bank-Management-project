package Bank_Management;

import javax.swing.*;
import com.toedter.calendar.JDateChooser;
import java.awt.*;
import java.util.*;
import java.awt.event.*;

public class signupone extends JFrame implements ActionListener {
	long random;  
	JTextField nameTextField, fnameTextField, emailTextField, AddressTextField, CityTextField, StateTextField, PincodeTextField;
	JButton next;
	JRadioButton Married, UnMarried, Male, FMale;
	JDateChooser DateChooser;
	 
	
	 signupone() {
		 
	setTitle("signup Form ");
	setLayout(null);
	
	Random ran = new Random();
	random = Math.abs((ran.nextLong() % 900L) +100L);
	
	JLabel formno = new JLabel("APPLICATION NO." +random);
	formno.setFont(new Font("Raleway", Font.BOLD, 32));
	formno.setBounds(200, 10, 400, 100);
	add(formno);
	
	JLabel PersonalDetails = new JLabel("Page 1: Personal Details");
	 PersonalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
	 PersonalDetails.setBounds(50, 100, 400, 30);
	add( PersonalDetails);
	
	JLabel name = new JLabel("Name :");
	name.setFont(new Font("Raleway", Font.BOLD, 22));
	name.setBounds(90, 150, 100, 30);
	add(name);
	
	nameTextField = new JTextField();
	nameTextField.setFont(new Font("Raleway",Font.BOLD, 18));
	nameTextField.setBounds(300, 150, 400, 30);
	add(nameTextField);
	
	JLabel fname = new JLabel(" Father's Name :");
	fname.setFont(new Font("Raleway", Font.BOLD, 22));
	fname.setBounds(90, 200, 200, 30);
	add(fname);
	
	fnameTextField = new JTextField();
	fnameTextField.setFont(new Font("Raleway",Font.BOLD, 18));
	fnameTextField.setBounds(300, 200, 400, 30);
	add(fnameTextField);
	
	JLabel dob = new JLabel("Date of Birth :");
	dob.setFont(new Font("Raleway", Font.BOLD, 22));
	dob.setBounds(90, 250, 200, 30);
	add(dob);
	
	DateChooser = new JDateChooser();
	DateChooser.setFont(new Font("Raleway", Font.BOLD, 18));
	DateChooser.setBounds(300, 250, 150, 20);
	add(DateChooser);
	
	JLabel Gender = new JLabel("Gender :");
	Gender.setFont(new Font("Raleway", Font.BOLD, 22));
	Gender.setBounds(90, 300, 200, 30);
	add(Gender);
	
	Male = new JRadioButton("Male");
	Male.setFont(new Font("Raleway", Font.BOLD, 22));
	Male.setBounds(300, 300, 150, 20);
	add(Male);
	
	FMale = new JRadioButton("Female");
	FMale.setFont(new Font("Raleway", Font.BOLD, 22));
	FMale.setBounds(500, 300, 150, 20);
	add(FMale);
	
	ButtonGroup Gendergroup = new ButtonGroup();
	Gendergroup.add(Male);
	Gendergroup.add(FMale);
	
	JLabel Email = new JLabel("E-Mail :");
	Email.setFont(new Font("Raleway", Font.BOLD, 22));
	Email.setBounds(90, 350, 200, 30);
	add(Email);
	
	emailTextField = new JTextField();
	emailTextField.setFont(new Font("Raleway",Font.BOLD, 18));
	emailTextField.setBounds(300, 350, 400, 30);
	add(emailTextField);
	
	JLabel Status = new JLabel("Martial Status :");
	Status.setFont(new Font("Raleway", Font.BOLD, 22));
	Status.setBounds(90, 400, 200, 30);
	add(Status);
	
	Married = new JRadioButton("Married");
	Married.setFont(new Font("Raleway", Font.BOLD, 22));
	Married.setBounds(300, 400, 150, 20);
	add(Married);
	
	UnMarried = new JRadioButton("UnMarried");
	UnMarried.setFont(new Font("Raleway", Font.BOLD, 22));
	UnMarried.setBounds(500, 400, 150, 20);
	add(UnMarried);
	
	ButtonGroup Statusgroup = new ButtonGroup();
	Statusgroup.add(Married);
	Statusgroup.add(UnMarried);
	
	 
	JLabel Address = new JLabel("Address :");
	Address.setFont(new Font("Raleway", Font.BOLD, 22));
	Address.setBounds(90, 450, 200, 30);
	add(Address);
	
	AddressTextField = new JTextField();
	AddressTextField.setFont(new Font("Raleway",Font.BOLD, 18));
	AddressTextField.setBounds(300, 450, 400, 30);
	add(AddressTextField);
	
	JLabel City = new JLabel("City :");
	City.setFont(new Font("Raleway", Font.BOLD, 22));
	City.setBounds(90, 500, 200, 30);
	add(City);
	
	CityTextField = new JTextField();
	CityTextField.setFont(new Font("Raleway",Font.BOLD, 18));
	CityTextField.setBounds(300, 500, 400, 30);
	add(CityTextField);
	
	JLabel State = new JLabel("State :");
	State.setFont(new Font("Raleway", Font.BOLD, 22));
	State.setBounds(90, 550, 200, 30);
	add(State);
	
	StateTextField = new JTextField();
	StateTextField.setFont(new Font("Raleway",Font.BOLD, 18));
	StateTextField.setBounds(300, 550, 400, 30);
	add(StateTextField);
	
	
	JLabel Pincode = new JLabel("Pincode :");
	Pincode.setFont(new Font("Raleway", Font.BOLD, 22));
	Pincode.setBounds(90, 600, 200, 30);
	add(Pincode);
	
	PincodeTextField = new JTextField();
	PincodeTextField.setFont(new Font("Raleway",Font.BOLD, 18));
    PincodeTextField.setBounds(300, 600, 400, 30);
	add(PincodeTextField);
	
	next = new JButton("NEXT");
	next.setBackground(Color.BLACK);
	next.setForeground(Color.WHITE);
	next.setFont(new Font("Raleway", Font.BOLD, 22));
	next.setBounds(400, 650, 100, 40);
	next.addActionListener(this);
	add(next);
	
	
	getContentPane().setBackground(Color.WHITE);
	
	setSize(800, 800);
	setLocation(200, 10);
	setVisible(true);
	 
}
		public void actionPerformed(ActionEvent ae) {
			String formno = "", random;
			String name = nameTextField.getText();
			String fname = fnameTextField.getText();
			String dob = ((JTextField) DateChooser.getDateEditor().getUiComponent()).getText();
			String Gender = null;
			if(Male.isSelected()) {
				Gender ="Male";
			}else if(FMale.isSelected()) {
				Gender ="FeMale";
			}
			
			String Email = emailTextField.getText();
			String Status = null;
			if(Married.isSelected()) {
				Status ="Married";
			}else if(UnMarried.isSelected()) {
				 Status ="UnMarried";
			}
			String Address = AddressTextField.getText();
			String City = CityTextField.getText();
			String State = StateTextField.getText();
			String Pincode = PincodeTextField.getText();
			
			try {
			     if(name.equals("")) {
			    	 JOptionPane.showMessageDialog(null, "Name is required");
			     }else {
			    	  conn c = new conn();
					  String query = "insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+Gender+"','"+Email+"','"+Status+"','"+Address+"','"+City+"','"+State+"','"+Pincode+"')";
					  c.s.executeUpdate(query);
					  
					  setVisible(false);
					 new signuptwo(formno).setVisible(true);
			     }
			     
			}catch(Exception e) {
				System.out.println(e);
			}
			
		}
	public static void main(String args[]) {
	    
		new signupone(); 
	}
	
	}
