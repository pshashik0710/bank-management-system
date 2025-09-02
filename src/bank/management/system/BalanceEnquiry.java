
package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class BalanceEnquiry extends JFrame implements ActionListener {
    JButton back;
    String pinnumber,accountNumber;
    
    BalanceEnquiry(String pinnumber, String accountNumber){
        this.pinnumber=pinnumber;
        this.accountNumber=accountNumber;
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(700,700,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        
        back = new JButton("Back");
        back.setBounds(305, 410, 100, 20);
        back.addActionListener(this);
        image.add(back);
        
        Conn c=new Conn();
        float balance=0;
        try{
            String query = "select *from bank where cardnumber = '"+accountNumber+"' and pin = '"+pinnumber+"'  order by date_time desc";
            
            ResultSet rs = c.s.executeQuery(query);
            if(rs.next()){
                balance= Float.parseFloat(rs.getString("totalBalance"));
                System.out.println(balance);
            }else{System.out.println("error");}
        }catch(Exception e){
            System.out.println(e);
        }
        
        JLabel text = new JLabel("Your Current Account balance is Rs. " +  balance);
        text.setForeground(Color.WHITE);
        text.setBounds(135, 220, 400, 30);
        image.add(text);
       
        setSize(700, 700);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        new Transactions(pinnumber,accountNumber).setVisible(true);
                 
    }
  public static void main(String args[]){
      new BalanceEnquiry(" ", " ");
  }
    
}
