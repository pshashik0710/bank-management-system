
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.sql.*;


public class Deposit extends JFrame implements ActionListener {

    JTextField amount;
    JButton deposit, back;
    String pinnumber,cardnumber;
    

    Deposit(String pinnumber, String cardnumber)  {

         this.pinnumber = pinnumber;
         this.cardnumber=cardnumber;
         setLayout(null);
         
         ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
         Image i2=i1.getImage().getScaledInstance(700,700,Image.SCALE_DEFAULT);
         ImageIcon i3=new ImageIcon(i2);
         JLabel image=new JLabel(i3);
         image.setBounds(0,0,700,700);
         add(image);
         

         JLabel text=new JLabel("Enter the amount you want to Deposit");
         text.setForeground(Color.WHITE);
         text.setFont(new Font("System",Font.BOLD,14));
         text.setBounds(130,230,700,20);
         image.add(text);

         amount=new JTextField();
         amount.setFont(new Font("Raleway",Font.BOLD,22));
         amount.setBounds(130,260,260,25);
         image.add(amount);

         deposit = new JButton("Deposit");
         deposit.setBounds(250, 380, 150, 20);
         deposit.addActionListener(this);
         image.add(deposit);

         back = new JButton("Back");
         back.setBounds(250, 410, 150, 18);
         back.addActionListener(this);
         image.add(back);


         setSize(700, 700);
         setLocation(300, 0);
         setVisible(true);
   }

   public void actionPerformed(ActionEvent ae)  {
         if (ae.getSource() == deposit)   {
               String number = amount.getText();
               System.out.println(number);
               LocalDateTime date = LocalDateTime.now();
               
               float balance=0;
               
               System.out.println(new java.sql.Timestamp(new java.util.Date().getTime()));
               if(number.equals("")) {
                    JOptionPane.showMessageDialog(null, "Please Enter the Amount You Want to Deposit");
               } else {
                    try {
                        Conn conn = new Conn();
                        
               
                        String query = "select *from bank where cardnumber = '"+cardnumber+"' and pin = '"+pinnumber+"'  order by date_time desc";
            
                        ResultSet rs = conn.s.executeQuery(query);
                    String currentTotalBalance="";
                if(rs.next()){
                    System.out.println(currentTotalBalance=rs.getString("totalBalance"));
                    balance=Float.parseFloat(number)+Float.parseFloat(currentTotalBalance);
                    setVisible(false);
                    new Transactions(pinnumber,cardnumber).setVisible(true);
                } else {
                    balance=Float.parseFloat(number);
                    setVisible(false);
                    new Transactions(pinnumber,cardnumber).setVisible(true);
                }
          
               query = "insert into bank values('"+pinnumber+"', '"+new java.sql.Timestamp(new java.util.Date().getTime())+"', 'Deposit', '"+number+"','"+cardnumber+"','"+String.valueOf(balance)+"')";
                        conn.s.executeUpdate(query);
                        JOptionPane.showMessageDialog(null, "Rs "+number+" Deposited Successfully");
                        setVisible(false);
                        new Transactions(pinnumber,cardnumber).setVisible(true);
                    } catch (Exception e) {
                        System.out.println(e);
                    }
              }
         } else if (ae.getSource() == back) {
               setVisible(false);
               new Transactions(pinnumber,cardnumber).setVisible(true);

         }
  }

  
  public static void main(String args[])  {
         new Deposit(" ", " ");
  }
}

