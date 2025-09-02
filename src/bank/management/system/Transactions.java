
package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Transactions extends JFrame implements ActionListener {

    JButton deposit,withdrawl,ministatement,pinchange,fastcash,balanceenquiry,exit;
    String pinnumber,accountnumber;
    
    Transactions(String pinnumber, String accountnumber)  {
         this.pinnumber = pinnumber;
         this.accountnumber=accountnumber;
         setLayout(null);
         
         setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(700,700,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        
         JLabel text=new JLabel("Please select your Transaction");
         text.setBounds(130, 230, 700, 35);
         text.setForeground(Color.WHITE);
         text.setFont(new Font("System",Font.BOLD,16));
         image.add(text);
       
         deposit = new JButton("Deposit");
         deposit.setBounds(130, 320, 115, 20);
         deposit.addActionListener(this);
         image.add(deposit);

         withdrawl = new JButton("Cash Withdrawl");
         withdrawl.setBounds(250, 320, 150, 20);
         withdrawl.addActionListener(this);
         image.add(withdrawl);

         fastcash = new JButton("Fast Cash");
         fastcash.setBounds(130, 350, 115, 20);
         fastcash.addActionListener(this);
         image.add(fastcash);

         ministatement = new JButton("Mini Statement");
         ministatement.setBounds(250,350,150,20);
         ministatement.addActionListener(this);
         image.add(ministatement);

         pinchange = new JButton("Pin Change");
         pinchange.setBounds(130, 380, 115, 20);
         pinchange.addActionListener(this);
         image.add(pinchange);

         balanceenquiry = new JButton("Balance Enquiry");
         balanceenquiry.setBounds(250, 380, 150, 20);
         balanceenquiry.addActionListener(this);
         image.add(balanceenquiry);

         exit = new JButton("Exit");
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
             System.exit(0);
         } else if (ae.getSource() == deposit) {
             setVisible(false);
             new Deposit(pinnumber,accountnumber).setVisible(true);
             
         }else if (ae.getSource() == withdrawl) {
             setVisible(false);
             new Withdrawal(pinnumber,accountnumber).setVisible(true);
             
         }else if (ae.getSource() == fastcash) {
             setVisible(false);
             new FastCash(pinnumber,accountnumber).setVisible(true);
         
         }else if(ae.getSource()==pinchange){
             setVisible(false);
             new PinChange(pinnumber,accountnumber).setVisible(true);
         
         }else if(ae.getSource()==balanceenquiry){
             setVisible(false);
             new BalanceEnquiry(pinnumber,accountnumber).setVisible(true);
         
         }else if(ae.getSource()==ministatement){
            new MiniStatement(pinnumber,accountnumber).setVisible(true);
         }
         
         
   }
    public static void main(String args[])  {
         new Transactions(" "," ");
  }
}

