package Bank_Management;

import java.sql.*;


public class conn {
											
	Connection c;
	Statement s;
	
    public conn() {
												
	try {
	   c = DriverManager.getConnection("jdbc:mysql:/// bankmanagementsystem", "root", "Kartik@9313");
	   s = c.createStatement();											
	}catch(Exception e) {
    	System.out.println(e);
	}
	}

}
