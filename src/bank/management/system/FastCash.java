
package bank.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.time.*;

public class FastCash extends JFrame implements ActionListener {

    JButton deposit,withdrawl,ministatement,pinchange,fastcash,balanceenquiry,exit;
    String pinnumber,accountnumber;
    
    FastCash(String pinnumber,String accountnumber)  {
         this.pinnumber = pinnumber;
         this.accountnumber=accountnumber;
         setLayout(null);
         
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(700,700,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        
         JLabel text=new JLabel("SELECT WITHDRAWAL AMOUNT");
         text.setBounds(130, 230, 700, 35);
         text.setForeground(Color.WHITE);
         text.setFont(new Font("System",Font.BOLD,16));
         image.add(text);
       
         deposit = new JButton("Rs 100");
         deposit.setBounds(130, 320, 115, 20);
         deposit.addActionListener(this);
         image.add(deposit);

         withdrawl = new JButton("Rs 500");
         withdrawl.setBounds(250, 320, 150, 20);
         withdrawl.addActionListener(this);
         image.add(withdrawl);

         fastcash = new JButton("Rs 1000");
         fastcash.setBounds(130, 350, 115, 20);
         fastcash.addActionListener(this);
         image.add(fastcash);

         ministatement = new JButton("Rs 2000");
         ministatement.setBounds(250,350,150,20);
         ministatement.addActionListener(this);
         image.add(ministatement);

         pinchange = new JButton("Rs 5000");
         pinchange.setBounds(130, 380, 115, 20);
         pinchange.addActionListener(this);
         image.add(pinchange);

         balanceenquiry = new JButton("Rs 10000");
         balanceenquiry.setBounds(250, 380, 150, 20);
         balanceenquiry.addActionListener(this);
         image.add(balanceenquiry);

         exit = new JButton("BACK");
         exit.setBounds(250, 410, 150, 18);
         exit.addActionListener(this);
         image.add(exit);
         
        setSize(700, 700);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);

  
   }

   public void actionPerformed(ActionEvent ae)  {
         if (ae.getSource() == exit)   {
             setVisible(false);
             new Transactions(pinnumber,accountnumber).setVisible(true);
         } else {
             String amount = ((JButton)ae.getSource()).getText().substring(3); 
             Conn c = new Conn();
             try{
                String query = "select *from bank where cardnumber = '"+accountnumber+"' and pin = '"+pinnumber+"'  order by date_time desc";
                ResultSet rs = c.s.executeQuery(query);
                float balance =0;
                boolean flag=false;
                String currentTotalBalance="";
                if(rs.next()){
                    System.out.println(currentTotalBalance=rs.getString("totalBalance"));
                    balance=Float.parseFloat(currentTotalBalance)-Float.parseFloat(amount);
                        if(balance>=0)flag=true;
                    setVisible(false);
                    new Transactions(pinnumber,accountnumber).setVisible(true);
                } 
            
            if (ae.getSource() != exit && balance <= 0 && flag==false) {
                JOptionPane.showMessageDialog(null, "Insuffient Balance");
                setVisible(false);
                    new Transactions(pinnumber,accountnumber).setVisible(true);
            }else{
            
            LocalDateTime date = LocalDateTime.now();
            query = "insert into bank values('"+pinnumber+"', '"+new java.sql.Timestamp(new java.util.Date().getTime())+"', 'Withdrawal', '"+amount+"','"+accountnumber+"','"+String.valueOf(balance)+"')";
            c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Rs. "+amount+" Debited Successfully");
                
                setVisible(false);
                new Transactions(pinnumber,accountnumber).setVisible(true);
            }
            } catch(Exception e){
                System.out.println(e);
            }
         }
         
   }
    public static void main(String args[])  {
         new FastCash(" "," ");
  }
}

