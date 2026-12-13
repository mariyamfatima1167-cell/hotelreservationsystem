
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Room extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4;
    JTextField roomNo, roomType, price, status;
    JButton add, view, update, delete, search, clear;
    JTable table;
    DefaultTableModel model;

    Room() {

        setTitle("Room Management");
        setSize(800, 600);
        setLayout(new BorderLayout());

        JPanel p = new JPanel(new GridLayout(5, 2, 10, 10));

        l1 = new JLabel("Room Number:");
        roomNo = new JTextField();

        l2 = new JLabel("Room Type:");
        roomType = new JTextField();

        l3 = new JLabel("Price Per Day:");
        price = new JTextField();

        l4 = new JLabel("Status:");
        status = new JTextField();

        p.add(l1);
        p.add(roomNo);
        p.add(l2);
        p.add(roomType);
        p.add(l3);
        p.add(price);
        p.add(l4);
        p.add(status);

        add = new JButton("Add");
        view = new JButton("View");
        update = new JButton("Update");
        delete = new JButton("Delete");
        search = new JButton("Search");
        clear = new JButton("Clear");

        p.add(add);
        p.add(view);

        JPanel buttons = new JPanel();
        buttons.add(update);
        buttons.add(delete);
        buttons.add(search);
        buttons.add(clear);

        add(p, BorderLayout.NORTH);
        add(buttons, BorderLayout.CENTER);

        model = new DefaultTableModel(
            new String[]{"Room No", "Room Type", "Price", "Status"}, 0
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

                String sql = "INSERT INTO ROOMS VALUES(?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(roomNo.getText()));
                ps.setString(2, roomType.getText());
                ps.setDouble(3, Double.parseDouble(price.getText()));
                ps.setString(4, status.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Room Added!");
            }

            else if (e.getSource() == view) {

                model.setRowCount(0);

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery("SELECT * FROM ROOMS");

                while (rs.next()) {

                    model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getDouble(3),
                        rs.getString(4)
                    });
                }
            }

            else if (e.getSource() == update) {

                String sql = "UPDATE ROOMS SET room_type=?, price_per_day=?, status=? WHERE room_no=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, roomType.getText());
                ps.setDouble(2, Double.parseDouble(price.getText()));
                ps.setString(3, status.getText());
                ps.setInt(4, Integer.parseInt(roomNo.getText()));

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Room Updated!");
            }

            else if (e.getSource() == delete) {

                String sql = "DELETE FROM ROOMS WHERE room_no=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(roomNo.getText()));

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Room Deleted!");
            }

            else if (e.getSource() == search) {

                model.setRowCount(0);

                String sql = "SELECT * FROM ROOMS WHERE room_no=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(roomNo.getText()));

                ResultSet rs = ps.executeQuery();

                while (rs.next()) {

                    model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getDouble(3),
                        rs.getString(4)
                    });
                }
            }

            else if (e.getSource() == clear) {

                roomNo.setText("");
                roomType.setText("");
                price.setText("");
                status.setText("");
                model.setRowCount(0);
            }

            con.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
