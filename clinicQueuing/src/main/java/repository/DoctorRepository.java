package repository;

import util.DBConnection;
import java.sql.*;

public class DoctorRepository {

    public void addDoctor(String name) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("INSERT INTO doctor(name) VALUES(?)");

            ps.setString(1, name);
            ps.executeUpdate();

            System.out.println("Doctor Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewDoctors() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM doctor");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " " + rs.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateDoctor(int id, String name) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE doctor SET name=? WHERE id=?");

            ps.setString(1, name);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Updated" : "Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteDoctor(int id) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM doctor WHERE id=?");

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Deleted" : "Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}