
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservation extends JFrame implements ActionListener {

    JTextField rid, cid, room, checkin, checkout, amount;

    JButton book, view, search, cancel, clear;

    JTable table;
    DefaultTableModel model;

    Reservation() {

        setTitle("Reservation Management");
        setSize(900, 650);
        setLayout(new BorderLayout());

        JPanel p = new JPanel(new GridLayout(6, 2, 10, 10));

        p.add(new JLabel("Reservation ID:"));
        rid = new JTextField();
        p.add(rid);

        p.add(new JLabel("Customer ID:"));
        cid = new JTextField();
        p.add(cid);

        p.add(new JLabel("Room Number:"));
        room = new JTextField();
        p.add(room);

        p.add(new JLabel("Check-in (YYYY-MM-DD):"));
        checkin = new JTextField();
        p.add(checkin);

        p.add(new JLabel("Check-out (YYYY-MM-DD):"));
        checkout = new JTextField();
        p.add(checkout);

        p.add(new JLabel("Total Amount:"));
        amount = new JTextField();
        amount.setEditable(false);
        p.add(amount);

        add(p, BorderLayout.NORTH);

        book = new JButton("Book Room");
        view = new JButton("View");
        search = new JButton("Search");
        cancel = new JButton("Cancel Booking");
        clear = new JButton("Clear");

        JPanel buttons = new JPanel();

        buttons.add(book);
        buttons.add(view);
        buttons.add(search);
        buttons.add(cancel);
        buttons.add(clear);

        add(buttons, BorderLayout.CENTER);

        model = new DefaultTableModel(
            new String[]{"Reservation ID", "Customer ID",
            "Room No", "Check-in", "Check-out",
            "Amount", "Status"}, 0
        );

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.SOUTH);

        book.addActionListener(this);
        view.addActionListener(this);
        search.addActionListener(this);
        cancel.addActionListener(this);
        clear.addActionListener(this);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try (Connection con = DBConnection.getConnection()) {

            if (e.getSource() == book) {

                int customerId = Integer.parseInt(cid.getText());
                int roomNo = Integer.parseInt(room.getText());

                LocalDate in = LocalDate.parse(checkin.getText());
                LocalDate out = LocalDate.parse(checkout.getText());

                if (!out.isAfter(in)) {
                    JOptionPane.showMessageDialog(this,
                        "Check-out must be after check-in!");
                    return;
                }

                // Check room availability

                String check = "SELECT COUNT(*) FROM RESERVATIONS " +
                    "WHERE room_no=? AND status='BOOKED' " +
                    "AND check_in < ? AND check_out > ?";

                PreparedStatement ps = con.prepareStatement(check);

                ps.setInt(1, roomNo);
                ps.setDate(2, Date.valueOf(out));
                ps.setDate(3, Date.valueOf(in));

                ResultSet rs = ps.executeQuery();

                rs.next();

                if (rs.getInt(1) > 0) {

                    JOptionPane.showMessageDialog(this,
                        "Room is already booked for these dates!");

                    return;
                }

                rs.close();
                ps.close();

                // Get room price

                String priceQuery =
                    "SELECT price_per_day FROM ROOMS " +
                    "WHERE room_no=? AND status='ACTIVE'";

                ps = con.prepareStatement(priceQuery);
                ps.setInt(1, roomNo);

                rs = ps.executeQuery();

                if (!rs.next()) {

                    JOptionPane.showMessageDialog(this,
                        "Room does not exist or is inactive!");

                    return;
                }

                double price = rs.getDouble(1);

                rs.close();
                ps.close();

                // Calculate amount

                long days = ChronoUnit.DAYS.between(in, out);

                double total = days * price;

                amount.setText(String.valueOf(total));

                // Generate reservation ID

                Statement st = con.createStatement();

                rs = st.executeQuery(
                    "SELECT NVL(MAX(reservation_id),0)+1 FROM RESERVATIONS"
                );

                rs.next();

                int reservationId = rs.getInt(1);

                rs.close();
                st.close();

                // Insert reservation

                String sql = "INSERT INTO RESERVATIONS " +
                    "VALUES(?,?,?,?,?,?,?)";

                ps = con.prepareStatement(sql);

                ps.setInt(1, reservationId);
                ps.setInt(2, customerId);
                ps.setInt(3, roomNo);
                ps.setDate(4, Date.valueOf(in));
                ps.setDate(5, Date.valueOf(out));
                ps.setDouble(6, total);
                ps.setString(7, "BOOKED");

                ps.executeUpdate();

                ps.close();

                rid.setText(String.valueOf(reservationId));

                JOptionPane.showMessageDialog(this,
                    "Room Booked Successfully!\nReservation ID: "
                    + reservationId +
                    "\nTotal Amount: Rs. " + total);
            }

            else if (e.getSource() == view) {

                model.setRowCount(0);

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery(
                    "SELECT * FROM RESERVATIONS"
                );

                while (rs.next()) {

                    model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getInt(2),
                        rs.getInt(3),
                        rs.getDate(4),
                        rs.getDate(5),
                        rs.getDouble(6),
                        rs.getString(7)
                    });
                }

                rs.close();
                st.close();
            }

            else if (e.getSource() == search) {

                model.setRowCount(0);

                String sql =
                    "SELECT * FROM RESERVATIONS WHERE reservation_id=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(rid.getText()));

                ResultSet rs = ps.executeQuery();

                while (rs.next()) {

                    model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getInt(2),
                        rs.getInt(3),
                        rs.getDate(4),
                        rs.getDate(5),
                        rs.getDouble(6),
                        rs.getString(7)
                    });
                }

                rs.close();
                ps.close();
            }

            else if (e.getSource() == cancel) {

                String sql =
                    "UPDATE RESERVATIONS SET status='CANCELLED' " +
                    "WHERE reservation_id=? AND status='BOOKED'";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(rid.getText()));

                int result = ps.executeUpdate();

                if (result > 0) {
                    JOptionPane.showMessageDialog(this,
                        "Reservation Cancelled!");
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Reservation not found or already cancelled!");
                }

                ps.close();
            }

            else if (e.getSource() == clear) {

                rid.setText("");
                cid.setText("");
                room.setText("");
                checkin.setText("");
                checkout.setText("");
                amount.setText("");

                model.setRowCount(0);
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                "Error: " + ex.getMessage());
        }
    }
}
