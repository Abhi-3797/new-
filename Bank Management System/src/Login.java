import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;


public class Login extends JFrame implements ActionListener
{
    JButton login,singup,clear;
    JTextField cardTextField;
    JPasswordField pinTextField;
    //constructer
    Login()
    {
        setTitle("AUTOMATED TELLER MACHINE");

        setLayout(null);

        ImageIcon i1 =new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 =new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(70,10, 100,100);
        add(label);

        JLabel text =new JLabel("Welcome to ATM");
        text.setFont( new Font("Raleway",Font.BOLD,28));
        text.setBounds(200,40,400,40);
        add(text);

        JLabel cardno =new JLabel("Card NO:");
        cardno.setFont( new Font("Raleway",Font.BOLD,28));
        cardno.setBounds(120,150,150,30);
        add(cardno);

        cardTextField =new JTextField();
        cardTextField.setBounds(300,150,230,30);
        cardTextField.setFont(new Font("Arial" , Font.BOLD,14));
        add(cardTextField);

        JLabel pin  =new JLabel("PIN:");
        pin.setFont( new Font("Raleway",Font.BOLD,28));
        pin.setBounds(120,220,250,30);
        add(pin);

        pinTextField =new JPasswordField();
        pinTextField.setBounds(300,220,230,30);
        pinTextField.setFont(new Font("Arial" , Font.BOLD,14));
        add(pinTextField);

        login =new JButton("SIGN IN");
        login.setBounds(300,300,100,30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);

         clear =new JButton("CLEAR");
        clear.setBounds(430,300,100,30);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);

        singup =new JButton("SING UP");
        singup.setBounds(300,350,230,30);
        singup.setBackground(Color.BLACK);
        singup.setForeground(Color.WHITE);
        singup.addActionListener(this);
        add(singup);

        getContentPane().setBackground(Color.WHITE);

        setSize(800,480);//define lenght and breth in frame
        setVisible(true);
        setLocation(350,200);
    }
    @Override
    public void actionPerformed(ActionEvent e)
    {
      if(e.getSource()==clear)
      {
         cardTextField.setText("");
         pinTextField.setText("");
      }

      else if (e.getSource()==login)
      {
         conn c=new conn();
         String cardnumber=cardTextField.getText();
         String pinnumber=pinTextField.getText();
         String query="select * from login where cardnumber = '"+cardnumber+"' and pin ='"+pinnumber+"' ";
         try{
             ResultSet rs = c.s.executeQuery(query);
             if(rs.next())
             {
                 setVisible(false);
                 new Transaction(pinnumber).setVisible(true);
             }else {
                 JOptionPane.showMessageDialog(null,"Incorrect Card Number or Pin");
             }
         }catch (Exception ae)
         {
             System.out.println(ae);
         }
      }
      else if (e.getSource()==singup)
      {
         setVisible(false);
         new SignupOne().setVisible(true);
      }
    }
    public static void main(String arg[])
    {
        new Login();
    }

}
