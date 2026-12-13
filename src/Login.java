
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JLabel l1, l2, title;
    JTextField username;
    JPasswordField password;
    JButton login;

    Login() {

        setTitle("Hotel Reservation System - Login");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        title = new JLabel("HOTEL MANAGEMENT");
        title.setBounds(100, 30, 220, 30);
        add(title);

        l1 = new JLabel("Username:");
        l1.setBounds(50, 90, 100, 25);
        add(l1);

        username = new JTextField();
        username.setBounds(150, 90, 180, 25);
        add(username);

        l2 = new JLabel("Password:");
        l2.setBounds(50, 130, 100, 25);
        add(l2);

        password = new JPasswordField();
        password.setBounds(150, 130, 180, 25);
        add(password);

        login = new JButton("Login");
        login.setBounds(150, 180, 100, 30);
        login.addActionListener(this);
        add(login);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String user = username.getText();
        String pass = new String(password.getPassword());

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM ADMIN WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, user);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                dispose();

               new Dashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
