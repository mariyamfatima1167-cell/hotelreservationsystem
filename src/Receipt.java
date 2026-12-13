
import java.sql.*;
import java.io.*;

public class Receipt {

    public static void generateReceipt(int reservationId) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT C.customer_name, R.room_no, " +
                         "R.check_in, R.check_out, R.total_amount, P.payment_status " +
                         "FROM RESERVATIONS R " +
                         "JOIN CUSTOMERS C ON R.customer_id = C.customer_id " +
                         "JOIN PAYMENTS P ON R.reservation_id = P.reservation_id " +
                         "WHERE R.reservation_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, reservationId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                File folder = new File("receipts");
                folder.mkdirs();

                FileWriter fw = new FileWriter(
                    "receipts/Receipt_" + reservationId + ".txt"
                );

                BufferedWriter bw = new BufferedWriter(fw);

                bw.write("       HOTEL RESERVATION RECEIPT");
                bw.newLine();
                bw.write("----------------------------------");
                bw.newLine();
                bw.write("Reservation ID: " + reservationId);
                bw.newLine();
                bw.write("Customer Name: " + rs.getString("customer_name"));
                bw.newLine();
                bw.write("Room Number: " + rs.getInt("room_no"));
                bw.newLine();
                bw.write("Check-in: " + rs.getDate("check_in"));
                bw.newLine();
                bw.write("Check-out: " + rs.getDate("check_out"));
                bw.newLine();
                bw.write("Total Amount: Rs. " + rs.getDouble("total_amount"));
                bw.newLine();
                bw.write("Payment Status: " + rs.getString("payment_status"));
                bw.newLine();
                bw.write("----------------------------------");
                bw.newLine();
                bw.write("       Thank you for visiting!");

                bw.close();
                con.close();

                System.out.println("Receipt generated successfully!");
            } else {
                System.out.println("Payment or reservation not found.");
                con.close();
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
