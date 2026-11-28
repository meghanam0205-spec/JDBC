import java.sql.*;
import java.util.Scanner;

public class HospitalManagement {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital_db", "root", "root")) {
            int ch;
            do {
                System.out.println("\n1.Register  2.Display  3.Search ID");
                System.out.println("4.Disease  5.Update Doctor  6.Delete");
                System.out.println("7.Doctor Patients  8.Exit");
                System.out.print("Choice: ");
                ch = sc.nextInt();
                sc.nextLine();

                switch (ch) {
                    case 1:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Disease: ");
                        String disease = sc.nextLine();
                        System.out.print("Doctor: ");
                        String doctor = sc.nextLine();
                        run(con, "INSERT INTO patients VALUES(?,?,?,?,?)",
                                id, name, age, disease, doctor);
                        break;

                    case 2:
                        show(con, "SELECT * FROM patients", null);
                        break;

                    case 3:
                        System.out.print("ID: ");
                        show(con, "SELECT * FROM patients WHERE patient_id=?", sc.nextInt());
                        sc.nextLine();
                        break;

                    case 4:
                        System.out.print("Disease: ");
                        show(con, "SELECT * FROM patients WHERE disease LIKE ?",
                                "%" + sc.nextLine() + "%");
                        break;

                    case 5:
                        System.out.print("ID: ");
                        int pid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Doctor: ");
                        run(con, "UPDATE patients SET doctor_name=? WHERE patient_id=?",
                                sc.nextLine(), pid);
                        break;

                    case 6:
                        System.out.print("ID: ");
                        run(con, "DELETE FROM patients WHERE patient_id=?", sc.nextInt());
                        sc.nextLine();
                        break;

                    case 7:
                        System.out.print("Doctor: ");
                        show(con, "SELECT * FROM patients WHERE doctor_name=?",
                                sc.nextLine());
                        break;

                    case 8:
                        System.out.println("Closed!");
                        break;
                }
            } while (ch != 8);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void run(Connection c, String q, Object... v) throws SQLException {
        PreparedStatement p = c.prepareStatement(q);
        for (int i = 0; i < v.length; i++) p.setObject(i + 1, v[i]);
        System.out.println(p.executeUpdate() + " Record(s) Affected!");
        p.close();
    }

    static void show(Connection c, String q, Object v) throws SQLException {
        PreparedStatement p = c.prepareStatement(q);
        if (v != null) p.setObject(1, v);
        ResultSet r = p.executeQuery();
        while (r.next())
            System.out.println(r.getInt(1) + " | " + r.getString(2) + " | "
                    + r.getInt(3) + " | " + r.getString(4) + " | " + r.getString(5));
        r.close();
        p.close();
    }
}