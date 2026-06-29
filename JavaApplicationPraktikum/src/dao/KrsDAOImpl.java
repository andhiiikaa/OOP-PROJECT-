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
import model.Course;
import model.KRS;
import model.Lecturer;
import model.Student;
/**
 *
 * @author LoQ
 */
public class KrsDAOImpl implements KrsDAO{
   private Connection connection;

    public KrsDAOImpl() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(KrsDAOImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // ================= INSERT =================
    @Override
    public int insert(KRS krs) {
        try {
            String sql = "INSERT INTO krs (code, nim, nidn, semester, score, grade) VALUES (?,?,?,?,?,?)";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, krs.getCourse().getCode());
            stmt.setString(2, krs.getStudent().getNim());
            stmt.setString(3, krs.getLecturer().getNidn());
            stmt.setInt(4, krs.getSemester());
            stmt.setDouble(5, krs.getScore());
            stmt.setString(6, krs.getGrade());

            return stmt.executeUpdate();

        } catch (SQLException e) {
            Logger.getLogger(KrsDAOImpl.class.getName()).log(Level.SEVERE, null, e);
            return 0;
        }
    }

    // ================= UPDATE (PAKAI krsID) =================
    @Override
    public int update(KRS krs, int krsID) {
        try {
            String sql = "UPDATE krs SET code=?, nim=?, nidn=?, semester=?, score=?, grade=? WHERE krsID=?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, krs.getCourse().getCode());
            stmt.setString(2, krs.getStudent().getNim());
            stmt.setString(3, krs.getLecturer().getNidn());
            stmt.setInt(4, krs.getSemester());

            // score & grade otomatis sinkron dari model
            stmt.setDouble(5, krs.getScore());
            stmt.setString(6, krs.getGrade());

            stmt.setInt(7, krsID);

            return stmt.executeUpdate();

        } catch (SQLException e) {
            Logger.getLogger(KrsDAOImpl.class.getName()).log(Level.SEVERE, null, e);
            return 0;
        }
    }

    // ================= DELETE =================
    @Override
    public int delete(int krsID) {
        try {
            String sql = "DELETE FROM krs WHERE krsID=?";

            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, krsID);

            return stmt.executeUpdate();

        } catch (SQLException e) {
            Logger.getLogger(KrsDAOImpl.class.getName()).log(Level.SEVERE, null, e);
            return 0;
        }
    }

    // ================= GET ALL =================
    @Override
    public List<KRS> getAll() {
        List<KRS> list = new ArrayList<>();

        try {
            String sql =
                "SELECT k.*, " +
                "s.nim, s.name AS studentName, s.studyProgram, " +
                "l.nidn, l.name AS lecturerName, l.expertise, " +
                "c.code, c.name AS courseName, c.sks, c.semester AS courseSemester " +
                "FROM krs k " +
                "JOIN students s ON k.nim = s.nim " +
                "JOIN lectures l ON k.nidn = l.nidn " +
                "JOIN courses c ON k.code = c.code";

            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Student student = new Student(
                        rs.getString("nim"),
                        rs.getString("studentName"),
                        rs.getString("nim"),
                        rs.getString("studyProgram")
                );

                Lecturer lecturer = new Lecturer(
                        rs.getString("nidn"),
                        rs.getString("lecturerName"),
                        rs.getString("nidn"),
                        rs.getString("expertise")
                );

                Course course = new Course(
                        rs.getString("code"),
                        rs.getString("courseName"),
                        rs.getInt("sks"),
                        rs.getInt("courseSemester")
                );

                KRS krs = new KRS(
                        student,
                        lecturer,
                        course,
                        rs.getInt("semester"),
                        rs.getDouble("score")
                );

                krs.setKrsID(rs.getInt("krsID"));

                list.add(krs);
            }

        } catch (SQLException e) {
            Logger.getLogger(KrsDAOImpl.class.getName()).log(Level.SEVERE, null, e);
        }

        return list;
    }

    // ================= SEARCH (ALL FIELD) =================
    @Override
    public List<KRS> search(String keyword) {
        List<KRS> list = new ArrayList<>();

        try {
            String sql =
                "SELECT k.*, " +
                "s.nim, s.name AS studentName, s.studyProgram, " +
                "l.nidn, l.name AS lecturerName, l.expertise, " +
                "c.code, c.name AS courseName, c.sks, c.semester AS courseSemester " +
                "FROM krs k " +
                "JOIN students s ON k.nim = s.nim " +
                "JOIN lectures l ON k.nidn = l.nidn " +
                "JOIN courses c ON k.code = c.code " +
                "WHERE s.name LIKE ? OR s.nim LIKE ? OR c.name LIKE ? OR l.name LIKE ?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            String cari = "%" + keyword + "%";
            stmt.setString(1, cari);
            stmt.setString(2, cari);
            stmt.setString(3, cari);
            stmt.setString(4, cari);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Student student = new Student(
                        rs.getString("nim"),
                        rs.getString("studentName"),
                        rs.getString("nim"),
                        rs.getString("studyProgram")
                );

                Lecturer lecturer = new Lecturer(
                        rs.getString("nidn"),
                        rs.getString("lecturerName"),
                        rs.getString("nidn"),
                        rs.getString("expertise")
                );

                Course course = new Course(
                        rs.getString("code"),
                        rs.getString("courseName"),
                        rs.getInt("sks"),
                        rs.getInt("courseSemester")
                );

                KRS krs = new KRS(
                        student,
                        lecturer,
                        course,
                        rs.getInt("semester"),
                        rs.getDouble("score")
                );

                krs.setKrsID(rs.getInt("krsID"));

                list.add(krs);
            }

        } catch (SQLException e) {
            Logger.getLogger(KrsDAOImpl.class.getName()).log(Level.SEVERE, null, e);
        }

        return list;
    }

    // ================= PAGINATION =================
    @Override
    public List<KRS> pagination(int startData, int jumlahData) {
        List<KRS> list = new ArrayList<>();

        try {
            String sql =
                "SELECT k.*, " +
                "s.nim, s.name AS studentName, s.studyProgram, " +
                "l.nidn, l.name AS lecturerName, l.expertise, " +
                "c.code, c.name AS courseName, c.sks, c.semester AS courseSemester " +
                "FROM krs k " +
                "JOIN students s ON k.nim = s.nim " +
                "JOIN lectures l ON k.nidn = l.nidn " +
                "JOIN courses c ON k.code = c.code " +
                "LIMIT ? OFFSET ?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setInt(1, jumlahData);
            stmt.setInt(2, startData);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Student student = new Student(
                        rs.getString("nim"),
                        rs.getString("studentName"),
                        rs.getString("nim"),
                        rs.getString("studyProgram")
                );

                Lecturer lecturer = new Lecturer(
                        rs.getString("nidn"),
                        rs.getString("lecturerName"),
                        rs.getString("nidn"),
                        rs.getString("expertise")
                );

                Course course = new Course(
                        rs.getString("code"),
                        rs.getString("courseName"),
                        rs.getInt("sks"),
                        rs.getInt("courseSemester")
                );

                KRS krs = new KRS(
                        student,
                        lecturer,
                        course,
                        rs.getInt("semester"),
                        rs.getDouble("score")
                );

                krs.setKrsID(rs.getInt("krsID"));

                list.add(krs);
            }

        } catch (SQLException e) {
            Logger.getLogger(KrsDAOImpl.class.getName()).log(Level.SEVERE, null, e);
        }

        return list;
    }

    // ================= COUNT =================
    @Override
    public int getTotalData() {
        try {
            String sql = "SELECT COUNT(*) FROM krs";

            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            Logger.getLogger(KrsDAOImpl.class.getName()).log(Level.SEVERE, null, e);
        }

        return 0;
    }    
}
