/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.Statement;

/**
 *
 * @author ACER
 */
public class Tables {
    public static void main (String[] args){
    try{
       Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            st.executeUpdate("CREATE TABLE appuser1(appuser_pk int AUTO_INCREMENT primary key, userRole varchar(200), name varchar(200), dob varchar(50), mobileNumber varchar(50), email varchar(200), username varchar(200), password varchar(50), address varchar(200))");
            st.executeUpdate("INSERT INTO appuser1 (userRole, name, dob, mobileNumber, email, username, password, address) VALUES ('Admin', 'Admin', '1992-12-16', '07746563256', 'admin@email.com', 'admin', 'admin', 'srilanka')");
            JOptionPane.showMessageDialog(null, "Table Created successfully");
    }
   catch(Exception e) {
            JOptionPane.showMessageDialog(null, e);
            e.printStackTrace(); // This will print the full error stack trace to the console
    }
    }
}
