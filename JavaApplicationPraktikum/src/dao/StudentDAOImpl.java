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
import model.Student;
/**
 *
 * @author LoQ
 */
public class StudentDAOImpl implements StudentDAO {
    private Connection connection;

    public StudentDAOImpl() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    @Override
    public int insert(Student student) {
        try {
           String sql = "INSERT INTO students(cardID, NIM, name, studyProgram) VALUES(?,?,?,?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, student.getCardID());
            stmt.setString(2, student.getNim());
            stmt.setString(3, student.getName());
            stmt.setString(4, student.getStudyProgram());
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            Logger.getLogger(StudentDAOImpl.class.getName()).log(Level.SEVERE, null, e);
            return 0;
        }
    }
    @Override
    public int update(Student student, String oldNim) {
        try {

        String sql = "UPDATE students SET cardID=?, NIM=?, name=?, studyProgram=? WHERE NIM=?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setString(1, student.getCardID());
        stmt.setString(2, student.getNim());
        stmt.setString(3, student.getName());
        stmt.setString(4, student.getStudyProgram());
        stmt.setString(5, oldNim);

        stmt.executeUpdate();

        return 1;

    } catch (SQLException e) {
        Logger.getLogger(StudentDAOImpl.class.getName()).log(Level.SEVERE, null, e);
        return 0;
    }
    }
    @Override
    public int delete(String nim) {
        try {
            String sql = "DELETE FROM students WHERE NIM=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, nim);
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
             Logger.getLogger(StudentDAOImpl.class.getName()).log(Level.SEVERE, null, e);
            return 0;
        }
    }
        @Override
    public List<Student> getAll() {
        List<Student> listStudent = new ArrayList<>();

        try {
            String sql = "SELECT * FROM students";
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Student student = new Student(
                    rs.getString("cardID"),
                    rs.getString("name"),
                    rs.getString("NIM"),
                    rs.getString("studyProgram")
                );

                listStudent.add(student);
            }
        } catch (SQLException e) {
            Logger.getLogger(StudentDAOImpl.class.getName()).log(Level.SEVERE, null, e);
        }

        return listStudent;
    }
    @Override
public List<Student> search(String keyword) {

    List<Student> listStudent = new ArrayList<>();

    try {

        String sql = "SELECT * FROM students WHERE "
                   + "NIM LIKE ? OR "
                   + "name LIKE ? OR "
                   + "studyProgram LIKE ? OR "
                   + "cardID LIKE ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        String cari = "%" + keyword + "%";

        stmt.setString(1, cari);
        stmt.setString(2, cari);
        stmt.setString(3, cari);
        stmt.setString(4, cari);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {

            Student student = new Student(
                    rs.getString("cardID"),
                    rs.getString("name"),
                    rs.getString("NIM"),
                    rs.getString("studyProgram")
            );

            listStudent.add(student);
        }

    } catch (SQLException e) {
        Logger.getLogger(StudentDAOImpl.class.getName()).log(Level.SEVERE, null, e);
    }

    return listStudent;
}
    @Override
    public List<Student> pagination(int startData, int jumlahData) {
        List<Student> listStudent = new ArrayList<>();

        try {
            String sql = "SELECT * FROM students LIMIT ?, ?";
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setInt(1, startData);
            stmt.setInt(2, jumlahData);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Student student = new Student(
                    rs.getString("cardID"),
                    rs.getString("name"),
                    rs.getString("NIM"),
                    rs.getString("studyProgram")
                );

                listStudent.add(student);
            }

        } catch (SQLException e) {
            Logger.getLogger(StudentDAOImpl.class.getName()).log(Level.SEVERE, null, e);
        }

        return listStudent;
    }
    @Override
    public int getTotalData() {
        int totalData = 0;

        try {
            String sql = "SELECT COUNT(*) AS total FROM students";
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                totalData = rs.getInt("total");
            }

        } catch (SQLException e) {
            Logger.getLogger(StudentDAOImpl.class.getName()).log(Level.SEVERE, null, e);
        }

        return totalData;
    }
}
