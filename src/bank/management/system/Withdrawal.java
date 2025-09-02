
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.sql.*;

public class Withdrawal extends JFrame implements ActionListener {

    JTextField amount;
    JButton withdraw, back;
    String pinnumber,accountnumber;
    

    Withdrawal(String pinnumber,String accountnumber)  {

         this.pinnumber = pinnumber;
          this.accountnumber=accountnumber;
         
         setLayout(null);
         
         
         ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
         Image i2=i1.getImage().getScaledInstance(700,700,Image.SCALE_DEFAULT);
         ImageIcon i3=new ImageIcon(i2);
         JLabel image=new JLabel(i3);
         image.setBounds(0,0,700,700);
         add(image);

         JLabel text=new JLabel("Enter the amount you want to Withdraw");
         text.setForeground(Color.WHITE);
         text.setFont(new Font("System",Font.BOLD,14));
         text.setBounds(130,230,700,20);
         image.add(text);

         amount=new JTextField();
         amount.setFont(new Font("Raleway",Font.BOLD,22));
         amount.setBounds(130,260,260,25);
         image.add(amount);

         withdraw = new JButton("Withdraw");
         withdraw.setBounds(250, 380, 150, 20);
         withdraw.addActionListener(this);
         image.add(withdraw);

         back = new JButton("Back");
         back.setBounds(250, 410, 150, 18);
         back.addActionListener(this);
         image.add(back);


         setSize(700, 700);
         setLocation(300,0 );
         setVisible(true);
   }

   public void actionPerformed(ActionEvent ae)  {
         if (ae.getSource() == withdraw)   {
               String number = amount.getText();
               LocalDateTime date = LocalDateTime.now();
               System.out.println();
               float balance=0;
               boolean flag=false;
               if(number.equals("")) {
                    JOptionPane.showMessageDialog(null, "Please Enter the Amount You Want to Withdraw");
               } else {
                    try {
                        Conn conn = new Conn();
                        String query = "select *from bank where cardnumber = '"+accountnumber+"' and pin = '"+pinnumber+"'  order by date_time desc";
            
                        ResultSet rs = conn.s.executeQuery(query);
                    String currentTotalBalance="";
                if(rs.next()){
                    System.out.println(currentTotalBalance=rs.getString("totalBalance"));
                    balance=Float.parseFloat(currentTotalBalance)-Float.parseFloat(number);
                    if(balance>=0)flag=true;
                    setVisible(false);
                    new Transactions(pinnumber,accountnumber).setVisible(true);
                } 
                System.out.println(balance);
                     if (balance <= 0 && flag==false) {
                    JOptionPane.showMessageDialog(null, "Insuffient Balance");
                    setVisible(false);
                    new Transactions(pinnumber,accountnumber).setVisible(true);
                    }else{
                         query = "insert into bank values('"+pinnumber+"', '"+new java.sql.Timestamp(new java.util.Date().getTime())+"', 'Withdrawal', '"+number+"','"+accountnumber+"','"+String.valueOf(balance)+"')";
                        conn.s.executeUpdate(query);
                        JOptionPane.showMessageDialog(null, "Rs "+number+" Withdrawed Successfully");
                        setVisible(false);
                        new Transactions(pinnumber,accountnumber).setVisible(true);
                     }
                        
                    } catch (Exception e) {
                        System.out.println(e);
                    }
              }
         } else if (ae.getSource() == back) {
               setVisible(false);
               new Transactions(pinnumber,accountnumber).setVisible(true);

         }
  }

  
  public static void main(String args[])  {
         new Withdrawal(" ", " ");
  }
}