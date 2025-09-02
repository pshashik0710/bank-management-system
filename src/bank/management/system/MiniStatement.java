
package bank.management.system;
import java.awt.Color;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame{
    
    MiniStatement(String pinnumber,String accountNumber){
        setTitle("Mini Statement");
        setLayout(null);
        
        JLabel mini = new JLabel();
        add(mini);
        
        JLabel bank = new JLabel("Indian Bank");
        bank.setFont(new Font("Raleway", Font.BOLD, 16));
        bank.setBounds(150, 20, 100, 20);
        add(bank);
        
        JLabel card = new JLabel();
        card.setBounds(20, 80, 300, 20);
        add(card);
        
        JLabel balance = new JLabel();
        balance.setBounds(20, 110, 300, 20);
        add(balance);
        
        try{
           Conn c = new Conn();
          String query = "select *from bank where cardnumber = '"+accountNumber+"' and pin = '"+pinnumber+"'  order by date_time desc";
            
            ResultSet rs = c.s.executeQuery(query);
          while(rs.next()){
              card.setText("Card Number:" + rs.getString("cardnumber").substring(0, 4) + "xxxxxxxx" + rs.getString("cardnumber").substring(12));
          }
        }catch(Exception e){
            System.out.println(e);
        }
        float count=0;
        try{
            float bal = 0;
            Conn c = new Conn();
            String query = "select *from bank where cardnumber = '"+accountNumber+"' and pin = '"+pinnumber+"'  order by date_time desc";
            
            ResultSet rs = c.s.executeQuery(query);
            if(rs.next()){
                bal= Float.parseFloat(rs.getString("totalBalance"));
                System.out.println(balance);
            }
             balance.setText("Your Current Account balance is Rs. " + bal);
            rs = c.s.executeQuery(query);
            while(rs.next()){count++;
                mini.setText(mini.getText() + "<html>" + rs.getString("date_time") + "&nbsp&nbsp;" + rs.getString("type") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("amount") + "<br><br><html>");
            }
        }catch(Exception e){
            System.out.println(e);
        }
        
        System.out.println(Math.round(count/6));
        mini.setBounds(20, 160, 400, 200*(Math.round(count/6)));
        
        setSize(400, 800);
        setLocation(20, 20);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }
    
    public static void main(String args[]){
        new MiniStatement("","");
    } 
}
