package repository;

import util.DBConnection;
import entity.Patient;
import java.sql.*;

public class PatientRepository {

    public void addPatient(Patient p) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO patient(name, age, doctor_id) VALUES(?,?,?)");

            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setInt(3, p.getDoctorId());

            ps.executeUpdate();
            System.out.println("Patient Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewPatients() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM patient");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("name") + " " +
                        rs.getInt("age") + " " +
                        rs.getString("status") + " " +
                        rs.getInt("doctor_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updatePatient(Patient p) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE patient SET name=?, age=?, doctor_id=?, status=? WHERE id=?");

            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setInt(3, p.getDoctorId());
            ps.setString(4, p.getStatus());
            ps.setInt(5, p.getId());

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Updated" : "Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deletePatient(int id) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM patient WHERE id=?");

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Deleted" : "Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 FEATURE: FIFO QUEUE
    public void serveNextPatient() {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM patient WHERE status='WAITING' ORDER BY id ASC LIMIT 1");

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id");

                PreparedStatement update = con.prepareStatement(
                        "UPDATE patient SET status='SERVED' WHERE id=?");

                update.setInt(1, id);
                update.executeUpdate();

                System.out.println("Serving: " + rs.getString("name"));
            } else {
                System.out.println("No patients waiting");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}