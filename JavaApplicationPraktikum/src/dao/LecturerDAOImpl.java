/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Lecturer;
/**
 *
 * @author LoQ
 */
public class LecturerDAOImpl implements LecturerDAO{
    private Connection connection;

    public LecturerDAOImpl() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(LecturerDAOImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    @Override    
    public int insert(Lecturer lecturer) {

        try {

            String sql = "INSERT INTO lectures(cardID, nidn, name, expertise) VALUES(?,?,?,?)";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, lecturer.getCardID());
            stmt.setString(2, lecturer.getNidn());
            stmt.setString(3, lecturer.getName());
            stmt.setString(4, lecturer.getExpertise());

            stmt.executeUpdate();

            return 1;

        } catch (SQLException e) {

            Logger.getLogger(LecturerDAOImpl.class.getName()).log(Level.SEVERE, null, e);

            return 0;
        }

}
    @Override
    public int update(Lecturer lecturer, String oldNidn) {

        try {

            String sql = "UPDATE lectures SET cardID=?, nidn=?, name=?, expertise=? WHERE nidn=?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, lecturer.getCardID());
            stmt.setString(2, lecturer.getNidn());
            stmt.setString(3, lecturer.getName());
            stmt.setString(4, lecturer.getExpertise());
            stmt.setString(5, oldNidn);

            stmt.executeUpdate();

            return 1;

        } catch (SQLException e) {

            Logger.getLogger(LecturerDAOImpl.class.getName()).log(Level.SEVERE, null, e);

            return 0;
        }
    }
    @Override
    public int delete(String nidn) {

        try {

            String sql = "DELETE FROM lectures WHERE nidn=?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, nidn);

            stmt.executeUpdate();

            return 1;

        } catch (SQLException e) {

            Logger.getLogger(LecturerDAOImpl.class.getName()).log(Level.SEVERE, null, e);

            return 0;
        }

    }
    @Override
    public List<Lecturer> getAll() {

        List<Lecturer> listLecturer = new ArrayList<>();

        try {

            String sql = "SELECT * FROM lectures";

            PreparedStatement stmt = connection.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Lecturer lecturer = new Lecturer(
                        rs.getString("cardID"),
                        rs.getString("name"),
                        rs.getString("nidn"),
                        rs.getString("expertise")
                );

                listLecturer.add(lecturer);

            }

        } catch (SQLException e) {

            Logger.getLogger(LecturerDAOImpl.class.getName()).log(Level.SEVERE, null, e);

        }

        return listLecturer;
    }
    @Override
    public List<Lecturer> search(String keyword) {

        List<Lecturer> listLecturer = new ArrayList<>();

        try {

            String sql = "SELECT * FROM lectures WHERE "
                    + "cardID LIKE ? OR "
                    + "nidn LIKE ? OR "
                    + "name LIKE ? OR "
                    + "expertise LIKE ?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            String cari = "%" + keyword + "%";

            stmt.setString(1, cari);
            stmt.setString(2, cari);
            stmt.setString(3, cari);
            stmt.setString(4, cari);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Lecturer lecturer = new Lecturer(
                        rs.getString("cardID"),
                        rs.getString("name"),
                        rs.getString("nidn"),
                        rs.getString("expertise")
                );

                listLecturer.add(lecturer);
            }

        } catch (SQLException e) {

            Logger.getLogger(LecturerDAOImpl.class.getName()).log(Level.SEVERE, null, e);

        }

        return listLecturer;
    }
    @Override
    public List<Lecturer> pagination(int startData, int jumlahData) {

        List<Lecturer> listLecturer = new ArrayList<>();

        try {

            String sql = "SELECT * FROM lectures LIMIT ?, ?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setInt(1, startData);
            stmt.setInt(2, jumlahData);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Lecturer lecturer = new Lecturer(
                        rs.getString("cardID"),
                        rs.getString("name"),
                        rs.getString("nidn"),
                        rs.getString("expertise")
                );

                listLecturer.add(lecturer);
            }

        } catch (SQLException e) {

            Logger.getLogger(LecturerDAOImpl.class.getName()).log(Level.SEVERE, null, e);

        }

        return listLecturer;
    }
    @Override
    public int getTotalData() {

        int totalData = 0;

        try {

            String sql = "SELECT COUNT(*) AS total FROM lectures";

            PreparedStatement stmt = connection.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                totalData = rs.getInt("total");
            }

        } catch (SQLException e) {

            Logger.getLogger(LecturerDAOImpl.class.getName()).log(Level.SEVERE, null, e);

        }

        return totalData;
    }
}

