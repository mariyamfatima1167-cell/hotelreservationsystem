
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class Reports extends JFrame {

    JTextArea area;

    Reports() {

        setTitle("Hotel Reports");
        setSize(500, 450);
        setLayout(new BorderLayout());

        area = new JTextArea();
        area.setFont(new Font("Monospaced", Font.PLAIN, 15));
        area.setEditable(false);

        JButton generate = new JButton("Generate Report");

        add(new JScrollPane(area), BorderLayout.CENTER);
        add(generate, BorderLayout.SOUTH);

        generate.addActionListener(e -> generateReport());

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    void generateReport() {

        ArrayList<String> reports = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String[] queries = {
                "SELECT COUNT(*) FROM ROOMS",
                "SELECT COUNT(*) FROM CUSTOMERS",
                "SELECT COUNT(*) FROM RESERVATIONS",
                "SELECT COUNT(*) FROM RESERVATIONS WHERE status='BOOKED'",
                "SELECT COUNT(*) FROM RESERVATIONS WHERE status='CANCELLED'",
                "SELECT NVL(SUM(amount),0) FROM PAYMENTS WHERE payment_status='PAID'"
            };

            String[] labels = {
                "Total Rooms",
                "Total Customers",
                "Total Reservations",
                "Booked Reservations",
                "Cancelled Reservations",
                "Total Payments Received (Rs.)"
            };

            for (int i = 0; i < queries.length; i++) {

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(queries[i]);

                if (rs.next()) {
                    reports.add(labels[i] + " : " + rs.getString(1));
                }

                rs.close();
                st.close();
            }

            con.close();

            area.setText("       HOTEL MANAGEMENT REPORT\n");
            area.append("--------------------------------------\n\n");

            for (String report : reports) {
                area.append(report + "\n\n");
            }

            area.append("--------------------------------------\n");
            area.append("          END OF REPORT");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.toString());
        }
    }

    public static void main(String[] args) {
        new Reports();
    }
}
