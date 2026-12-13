
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Customer extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4, l5;
    JTextField id, name, phone, email, address;

    JButton add, view, update, delete, search, clear;

    JTable table;
    DefaultTableModel model;

    Customer() {

        setTitle("Customer Management");
        setSize(800, 600);
        setLayout(new BorderLayout());

        JPanel p = new JPanel(new GridLayout(5, 2, 10, 10));

        l1 = new JLabel("Customer ID:");
        id = new JTextField();

        l2 = new JLabel("Customer Name:");
        name = new JTextField();

        l3 = new JLabel("Phone:");
        phone = new JTextField();

        l4 = new JLabel("Email:");
        email = new JTextField();

        l5 = new JLabel("Address:");
        address = new JTextField();

        p.add(l1);
        p.add(id);
        p.add(l2);
        p.add(name);
        p.add(l3);
        p.add(phone);
        p.add(l4);
        p.add(email);
        p.add(l5);
        p.add(address);

        add = new JButton("Add");
        view = new JButton("View");
        update = new JButton("Update");
        delete = new JButton("Delete");
        search = new JButton("Search");
        clear = new JButton("Clear");

        JPanel buttons = new JPanel();

        buttons.add(add);
        buttons.add(view);
        buttons.add(update);
        buttons.add(delete);
        buttons.add(search);
        buttons.add(clear);

        add(p, BorderLayout.NORTH);
        add(buttons, BorderLayout.CENTER);

        model = new DefaultTableModel(
            new String[]{"ID", "Name", "Phone", "Email", "Address"}, 0
        );

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.SOUTH);

        add.addActionListener(this);
        view.addActionListener(this);
        update.addActionListener(this);
        delete.addActionListener(this);
        search.addActionListener(this);
        clear.addActionListener(this);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            Connection con = DBConnection.getConnection();

            if (e.getSource() == add) {

                String sql = "INSERT INTO CUSTOMERS VALUES(?,?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(id.getText()));
                ps.setString(2, name.getText());
                ps.setString(3, phone.getText());
                ps.setString(4, email.getText());
                ps.setString(5, address.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Customer Added!");
            }

            else if (e.getSource() == view) {

                model.setRowCount(0);

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery(
                    "SELECT * FROM CUSTOMERS"
                );

                while (rs.next()) {

                    model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5)
                    });
                }
            }

            else if (e.getSource() == update) {

                String sql = "UPDATE CUSTOMERS SET customer_name=?, phone=?, email=?, address=? WHERE customer_id=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, name.getText());
                ps.setString(2, phone.getText());
                ps.setString(3, email.getText());
                ps.setString(4, address.getText());
                ps.setInt(5, Integer.parseInt(id.getText()));

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Customer Updated!");
            }

            else if (e.getSource() == delete) {

                String sql = "DELETE FROM CUSTOMERS WHERE customer_id=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(id.getText()));

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Customer Deleted!");
            }

            else if (e.getSource() == search) {

                model.setRowCount(0);

                String sql = "SELECT * FROM CUSTOMERS WHERE customer_id=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(id.getText()));

                ResultSet rs = ps.executeQuery();

                while (rs.next()) {

                    model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5)
                    });
                }
            }

            else if (e.getSource() == clear) {

                id.setText("");
                name.setText("");
                phone.setText("");
                email.setText("");
                address.setText("");

                model.setRowCount(0);
            }

            con.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
