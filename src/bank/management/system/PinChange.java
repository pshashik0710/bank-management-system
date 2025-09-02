
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PinChange extends JFrame implements ActionListener {
    JPasswordField pin, repin;
    JButton change, back;
    String pinnumber,accountNumber;
    
    PinChange(String pinnumber,String accountNumber) {
        this.pinnumber=pinnumber;
        this.accountNumber=accountNumber;
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(700,700,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        
        JLabel text = new JLabel("CHANGE YOUR PIN");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(190, 220, 500, 25);
        image.add(text);
        
        JLabel pintext = new JLabel("New PIN:");
        pintext.setForeground(Color.WHITE);
        pintext.setFont(new Font("System", Font.BOLD, 16));
        pintext.setBounds(130, 250, 180, 25);
        image.add(pintext);
        
        pin = new JPasswordField();
        pin.setFont(new Font("Raleway", Font.BOLD, 25));
        pin.setBounds(230, 255, 170, 18 );
        image.add(pin);
        
        JLabel repintext = new JLabel("Re-Enter PIN:");                               
        repintext.setForeground(Color.WHITE);
        repintext.setFont(new Font("System", Font.BOLD, 16));
        repintext.setBounds(130, 300, 180, 25);
        image.add(repintext);
        
        repin = new JPasswordField();
        repin.setFont(new Font("Raleway", Font.BOLD, 25));
        repin.setBounds(280, 305, 118, 18 );
        image.add(repin);
        
        change = new JButton("CHANGE");
        change.setBounds(295, 375, 110, 20 );
        change.addActionListener(this);
        image.add(change);
        
        back = new JButton("BACK");
        back.setBounds(295, 405, 110, 20 );
        back.addActionListener(this);
        image.add(back);
        
        setSize(700, 700);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==change){
          try {
            String npin=pin.getText();
            String rpin=repin.getText();
                
            
            System.out.println("npin:-"+npin);
            System.out.println("npin:-"+rpin);
            if(npin.equals("")){
                   JOptionPane.showMessageDialog(null, "Please enter new PIN");
                   return;
                } else if(rpin.equals("")){
                   JOptionPane.showMessageDialog(null, "Please re-enter new PIN");
                   return;
                }else if(!npin.equals(rpin)){
                   JOptionPane.showMessageDialog(null, "Entered PIN doesn't match");
                   return;
                } 
            
                Conn c=new Conn();
                String query1="update bank set pin='"+rpin+"' where cardnumber = '"+accountNumber+"'";
                String query2="update login set pin='"+rpin+"' where cardnumber = '"+accountNumber+"'";
                String query3="update signupthree set pin='"+rpin+"' where cardnumber = '"+accountNumber+"'";
                
                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);
                c.s.executeUpdate(query3);
                
                JOptionPane.showMessageDialog(null, "PIN changed successfully");
                
                setVisible(false);
                new Transactions(String.valueOf(rpin),accountNumber).setVisible(true);
               
             }catch(Exception e){
               System.out.println(e);
           }
        } else{
            setVisible(false);
            new Transactions(pinnumber,accountNumber).setVisible(true);
        }
    }
    public static void main(String args[]) {
        new PinChange("","").setVisible(true);
    }
}
