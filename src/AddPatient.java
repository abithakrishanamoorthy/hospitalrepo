import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddPatient {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("First name: ");
            String firstName = sc.nextLine().trim();

            System.out.print("Last name: ");
            String lastName = sc.nextLine().trim();

            System.out.print("DOB (yyyy-mm-dd) [leave blank if unknown]: ");
            String dobStr = sc.nextLine().trim();
            Date dob = null;
            if (!dobStr.isEmpty()) {
                try {
                    dob = Date.valueOf(dobStr); // requires yyyy-mm-dd
                } catch (IllegalArgumentException ex) {
                    System.err.println("Invalid DOB format. Use yyyy-mm-dd. Aborting.");
                    return;
                }
            }

            System.out.print("Gender (M/F/Other) [optional]: ");
            String gender = sc.nextLine().trim();
            if (gender.isEmpty()) gender = null;

            System.out.print("Phone [optional]: ");
            String phone = sc.nextLine().trim();
            if (phone.isEmpty()) phone = null;

            System.out.print("Email [optional]: ");
            String email = sc.nextLine().trim();
            if (email.isEmpty()) email = null;

            System.out.print("Address [optional]: ");
            String address = sc.nextLine().trim();
            if (address.isEmpty()) address = null;

            String sql = "INSERT INTO patients(first_name, last_name, dob, gender, phone, email, address) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, firstName);
                ps.setString(2, lastName.isEmpty() ? null : lastName);
                if (dob != null) ps.setDate(3, dob); else ps.setNull(3, java.sql.Types.DATE);
                if (gender != null) ps.setString(4, gender); else ps.setNull(4, java.sql.Types.VARCHAR);
                if (phone != null) ps.setString(5, phone); else ps.setNull(5, java.sql.Types.VARCHAR);
                if (email != null) ps.setString(6, email); else ps.setNull(6, java.sql.Types.VARCHAR);
                if (address != null) ps.setString(7, address); else ps.setNull(7, java.sql.Types.VARCHAR);

                int rows = ps.executeUpdate();
                System.out.println(rows + " patient(s) added successfully.");
            }

        } catch (Exception e) {
            System.err.println("Error while adding patient:");
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }
}
