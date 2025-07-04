/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package payroll2;
import java.awt.HeadlessException;
import javax.swing.JOptionPane;
import java.sql.*;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Tables {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       try {
            DbConnection connectionProvider = new DbConnection();
            Connection conn = connectionProvider.getDbConnection();
            
            Statement st = conn.createStatement();
            
            //st.executeUpdate("create table employee_data (name varchar(100),email varchar(100), phoneno varchar(10), address varchar(250),employeeid varchar(10),gender varchar(50),age int,dob varchar(20),doj varchar(20),username varchar(250), password varchar(250));");
             //st.executeUpdate("insert into employee_info (username,password,userrole)values('Admin1','Admin1','admin');");
             //st.executeUpdate("insert into employee_info (username,password,userrole)values('Employee1','Employee1','employee');");
            JOptionPane.showMessageDialog(null, "Table updated");
            
                    
        }
       catch(Exception e){
           JOptionPane.showMessageDialog(null,e);
    }
    
}
}