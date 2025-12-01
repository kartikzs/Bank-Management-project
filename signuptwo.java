package Bank_Management;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.awt.event.*;

public class signuptwo extends JFrame implements ActionListener { 
	JTextField panTextField, aadharTextField, StateTextField, PincodeTextField;
	JButton next;
	JRadioButton syes, sno, eyes, eno;
	JComboBox religion1, category1, income1, edu1, occ1;
	JLabel religion,category, additionaldetails;
	String formno;
	 
	
	 signuptwo(String formno) {
		 this.formno = formno;
		 
	setTitle("APPLICATION FORM: ");
	setLayout(null);
	
	
	additionaldetails = new JLabel("Page 2: Additional Details");
	additionaldetails.setFont(new Font("Raleway", Font.BOLD, 22));
	additionaldetails.setBounds(250, 50, 400, 30);
	add( additionaldetails);
	
	religion = new JLabel("Religion :");
	religion.setFont(new Font("Raleway", Font.BOLD, 22));
	religion.setBounds(90, 150, 100, 30);
	add(religion);
	
	String valreligion[] ={"Hindu","Muslim", "Christian", "sikh", "others"};
    religion1 = new JComboBox(valreligion);
    religion1.setFont(new Font("Raleway",Font.BOLD, 18));
    religion1.setBounds(300, 150, 400, 30);
    religion1.setBackground(Color.WHITE);
	add(religion1);
	
	category = new JLabel(" Category :");
	category.setFont(new Font("Raleway", Font.BOLD, 22));
	category.setBounds(90, 200, 200, 30);
	add(category);
	
	String valcategory[] = {"General", "OBC", "SC", "Others"};
	category1 = new JComboBox(valcategory);
	category1.setFont(new Font("Raleway",Font.BOLD, 18));
	category1.setBounds(300, 200, 400, 30);
	category1.setBackground(Color.WHITE);
	add(category1);
	
	JLabel income = new JLabel("Income :");
	income.setFont(new Font("Raleway", Font.BOLD, 22));
	income.setBounds(90, 250, 200, 30);
	add(income);
	
	String incomecategory[] = {"NULL", "< 1,50,000", "<3,00,000", "upto 5,00,000"};
	income1 = new JComboBox(incomecategory);
	income1.setFont(new Font("Raleway",Font.BOLD, 18));
	income1.setBounds(300, 250, 200, 20);
	income1.setBackground(Color.WHITE);
	add(income1);
	
	JLabel educational = new JLabel("Educational");
	educational.setFont(new Font("Raleway", Font.BOLD, 22));
	educational.setBounds(90, 300, 200, 30);
	add(educational);
	
	JLabel qualification = new JLabel("Qualification :");
	qualification.setFont(new Font("Raleway", Font.BOLD, 22));
	qualification.setBounds(90, 325, 200, 30);
	add(qualification);
	
	String edu[] = {"Graduate", "NON-Graduate", "Post-Graduate", "Others"};
	edu1 = new JComboBox(edu);
	edu1.setFont(new Font("Raleway",Font.BOLD, 18));
	edu1.setBounds(300, 310, 200, 30);
	edu1.setBackground(Color.WHITE);
	add(edu1);
	
	JLabel occupation = new JLabel("Occupation :");
	occupation.setFont(new Font("Raleway", Font.BOLD, 22));
	occupation.setBounds(90, 370, 200, 30);
	add(occupation);
	
	String occ[] = {"Salaried", "Self-Employed", "Businesss-Man", "Others"};
	occ1 = new JComboBox(occ);
	occ1.setFont(new Font("Raleway",Font.BOLD, 18));
	occ1.setBounds(300, 370, 200, 30);
	occ1.setBackground(Color.WHITE);
	add(occ1);
	
	JLabel pan = new JLabel("PAN number:");
	pan.setFont(new Font("Raleway", Font.BOLD, 22));
	pan.setBounds(90, 450, 200, 30);
	add(pan);
	
	panTextField = new JTextField();
	panTextField.setFont(new Font("Raleway",Font.BOLD, 18));
	panTextField.setBounds(300, 450, 400, 30);
	add(panTextField);
	
	JLabel aadhar = new JLabel("Aadhar Number :");
	aadhar.setFont(new Font("Raleway", Font.BOLD, 22));
	aadhar.setBounds(90, 500, 200, 30);
	add(aadhar);
	
	aadharTextField = new JTextField();
	aadharTextField.setFont(new Font("Raleway",Font.BOLD, 18));
	aadharTextField.setBounds(300, 500, 400, 30);
	add(aadharTextField);
	
	JLabel citizen = new JLabel("Senior Citizen :");
	citizen.setFont(new Font("Raleway", Font.BOLD, 22));
	citizen.setBounds(90, 550, 200, 30);
	add(citizen);
	  
	syes = new JRadioButton("Yes");
	syes.setFont(new Font("Raleway", Font.BOLD, 22));
	syes.setBounds(300, 550, 150, 20);
	add(syes);
	
	sno = new JRadioButton("No");
	sno.setFont(new Font("Raleway", Font.BOLD, 22));
	sno.setBounds(500, 550, 150, 20);
	add(sno);
	
	ButtonGroup citizen1 = new ButtonGroup();
	citizen1.add(syes);
	citizen1.add(sno);
	
	JLabel acc = new JLabel("Existing Account :");
	acc.setFont(new Font("Raleway", Font.BOLD, 22));
	acc.setBounds(90, 600, 200, 30);
	add(acc);
	
	eyes = new JRadioButton("Yes");
	eyes.setFont(new Font("Raleway", Font.BOLD, 22));
	eyes.setBounds(300, 600, 150, 20);
	add(eyes);
	
	eno = new JRadioButton("No");
	eno.setFont(new Font("Raleway", Font.BOLD, 22));
	eno.setBounds(500, 600, 150, 20);
	add(eno);
	
	ButtonGroup acc1 = new ButtonGroup();
	acc1.add(eyes);
	acc1.add(eno);
	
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
			String religion = (String) religion1.getSelectedItem();
			String category = (String) category1.getSelectedItem();
			String income = (String) income1.getSelectedItem();
			String education = (String) edu1.getSelectedItem();
			String occupation = (String) occ1.getSelectedItem();
			String citizen = null;
			if(syes.isSelected()) {
				citizen ="Yes";
			}else if(sno.isSelected()) {
				citizen ="No";
			}
			
			String acc = null;
			if(eyes.isSelected()) {
				acc ="Yes";
			}else if(eno.isSelected()) {
				acc ="No";
			} 
			
			String span = panTextField.getText();
			String aadhar = aadharTextField.getText();
			
			try {
			    	  conn c = new conn();
					  String query = "insert into signuptwo values('"+formno+"','"+religion+"','"+category+"','"+income+"','"+education+"','"+occupation+"','"+span+"','"+aadhar+"','"+citizen+"','"+acc+"')";
					  c.s.executeUpdate(query);
					  
					  setVisible(false);
					  new signupthree(formno).setVisible(true);;
			     
			} catch(Exception e) {
				System.out.println(e);
			}
			}
	public static void main(String args[]) {
	    
		new signuptwo(""); 
	}
	
	}
