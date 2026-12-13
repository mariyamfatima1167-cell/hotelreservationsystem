
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Payment extends JFrame implements ActionListener {

    JTextField pid, rid, amount;
    JComboBox<String> method;
    JButton fetch, pay, view, clear;

    JTable table;
    DefaultTableModel model;

    Payment() {

        setTitle("Payment Management");
        setSize(800, 550);
        setLayout(new BorderLayout());

        JPanel p = new JPanel(new GridLayout(4, 2, 10, 10));

        p.add(new JLabel("Payment ID:"));
        pid = new JTextField();
        pid.setEditable(false);
        p.add(pid);

        p.add(new JLabel("Reservation ID:"));
        rid = new JTextField();
        p.add(rid);

        p.add(new JLabel("Amount:"));
        amount = new JTextField();
        amount.setEditable(false);
        p.add(amount);

        p.add(new JLabel("Payment Method:"));
        method = new JComboBox<>(
            new String[]{"Cash", "UPI", "Card"}
        );
        p.add(method);

        add(p, BorderLayout.NORTH);

        fetch = new JButton("Fetch Amount");
        pay = new JButton("Make Payment");
        view = new JButton("View Payments");
        clear = new JButton("Clear");

        JPanel buttons = new JPanel();

        buttons.add(fetch);
        buttons.add(pay);
        buttons.add(view);
        buttons.add(clear);

        add(buttons, BorderLayout.CENTER);

        model = new DefaultTableModel(
            new String[]{"Payment ID", "Reservation ID",
            "Amount", "Payment Date", "Status"}, 0
        );

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.SOUTH);

        fetch.addActionListener(this);
        pay.addActionListener(this);
        view.addActionListener(this);
        clear.addActionListener(this);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try (Connection con = DBConnection.getConnection()) {

            if (e.getSource() == fetch) {

                String sql =
                    "SELECT total_amount FROM RESERVATIONS " +
                    "WHERE reservation_id=? AND status='BOOKED'";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(rid.getText()));

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    amount.setText(rs.getString(1));

                } else {

                    JOptionPane.showMessageDialog(this,
                        "Reservation not found or cancelled!");
                }

                rs.close();
                ps.close();
            }

            else if (e.getSource() == pay) {

                if (amount.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                        "Fetch reservation amount first!");
                    return;
                }

                int reservationId =
                    Integer.parseInt(rid.getText());

                // Check whether payment already exists

                String check =
                    "SELECT COUNT(*) FROM PAYMENTS WHERE reservation_id=?";

                PreparedStatement ps = con.prepareStatement(check);

                ps.setInt(1, reservationId);

                ResultSet rs = ps.executeQuery();

                rs.next();

                if (rs.getInt(1) > 0) {

                    JOptionPane.showMessageDialog(this,
                        "Payment already exists for this reservation!");

                    return;
                }

                rs.close();
                ps.close();

                // Generate payment ID

                Statement st = con.createStatement();

                rs = st.executeQuery(
                    "SELECT NVL(MAX(payment_id),0)+1 FROM PAYMENTS"
                );

                rs.next();

                int paymentId = rs.getInt(1);

                rs.close();
                st.close();

                // Insert payment

                String sql = "INSERT INTO PAYMENTS VALUES(?,?,?,?,?)";

                ps = con.prepareStatement(sql);

                ps.setInt(1, paymentId);
                ps.setInt(2, reservationId);
                ps.setDouble(3,
                    Double.parseDouble(amount.getText()));
                ps.setDate(4,
                    new java.sql.Date(System.currentTimeMillis()));
                ps.setString(5, "PAID");

                ps.executeUpdate();

                ps.close();

                pid.setText(String.valueOf(paymentId));

                JOptionPane.showMessageDialog(this,
                    "Payment Successful!\n" +
                    "Payment ID: " + paymentId +
                    "\nMethod: " + method.getSelectedItem());
            }

            else if (e.getSource() == view) {

                model.setRowCount(0);

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery(
                    "SELECT * FROM PAYMENTS"
                );

                while (rs.next()) {

                    model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getInt(2),
                        rs.getDouble(3),
                        rs.getDate(4),
                        rs.getString(5)
                    });
                }

                rs.close();
                st.close();
            }

            else if (e.getSource() == clear) {

                pid.setText("");
                rid.setText("");
                amount.setText("");
                model.setRowCount(0);
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                "Error: " + ex.getMessage());
        }
    }
}
