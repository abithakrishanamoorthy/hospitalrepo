import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class AddUser {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Username: ");
            String username = sc.nextLine().trim();
            if (username.isEmpty()) {
                System.err.println("Username required. Aborting.");
                return;
            }

            System.out.print("Password: ");
            String password = sc.nextLine(); // for production: hash (bcrypt) instead of plain text

            System.out.print("Role (admin/doctor/staff) [staff]: ");
            String role = sc.nextLine().trim();
            if (role.isEmpty()) role = "staff";

            String sql = "INSERT INTO users(username, password, role) VALUES (?,?,?)";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, username);
                ps.setString(2, password);
                ps.setString(3, role);

                int rows = ps.executeUpdate();
                System.out.println(rows + " user(s) added successfully.");
            } catch (SQLException sqle) {
                // handle unique username violation
                String msg = sqle.getMessage().toLowerCase();
                if (msg.contains("duplicate") || msg.contains("unique")) {
                    System.err.println("Username already exists. Choose another username.");
                } else {
                    throw sqle;
                }
            }

        } catch (Exception e) {
            System.err.println("Error while adding user:");
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }
}
