
import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    JButton room, customer, reservation, payment, reports, logout;

    Dashboard() {

        setTitle("Hotel Reservation System - Dashboard");
        setSize(600, 450);
        setLayout(new GridLayout(4, 2, 15, 15));

        JLabel title = new JLabel("HOTEL MANAGEMENT SYSTEM", JLabel.CENTER);
        add(title);

        room = new JButton("Room Management");
        customer = new JButton("Customer Management");
        reservation = new JButton("Reservations");
        payment = new JButton("Payments");
        reports = new JButton("Reports");
        logout = new JButton("Logout");

        add(room);
        add(customer);
        add(reservation);
        add(payment);
        add(reports);
        add(logout);

        logout.addActionListener(e -> {
            dispose();
            new Login();
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        room.addActionListener(e -> {
        new Room();
         });
         customer.addActionListener(e -> {
        new Customer();
        });
        reservation.addActionListener(e -> {
        new Reservation();
       });
       payment.addActionListener(e -> {
       new Payment();
     });
    reports.addActionListener(e -> new Reports());
        setVisible(true);
    }
}
