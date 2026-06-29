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
/**
 *
 * @author LoQ
 */
public class CourseDAOImpl implements CourseDAO{
    
     private Connection connection;

    public CourseDAOImpl() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(CourseDAOImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    @Override
    public int insert(Course course) {

        try {

            String sql = "INSERT INTO courses(code, name, sks, semester) VALUES(?,?,?,?)";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, course.getCode());
            stmt.setString(2, course.getCourseName());
            stmt.setInt(3, course.getSks());
            stmt.setInt(4, course.getSemester());

            stmt.executeUpdate();

            return 1;

        } catch (SQLException e) {

            Logger.getLogger(CourseDAOImpl.class.getName()).log(Level.SEVERE, null, e);

            return 0;
        }
    }
    @Override
    public int update(Course course, String oldCode) {
        try {
            String sql = "UPDATE courses SET code=?, name=?, sks=?, semester=? WHERE code=?";

            PreparedStatement stmt = connection.prepareStatement(sql); // ← ini yang kurang!

            stmt.setString(1, course.getCode());
            stmt.setString(2, course.getCourseName());
            stmt.setInt(3, course.getSks());
            stmt.setInt(4, course.getSemester());
            stmt.setString(5, oldCode);

            stmt.executeUpdate();

            return 1;

        } catch (SQLException e) {
            Logger.getLogger(CourseDAOImpl.class.getName()).log(Level.SEVERE, null, e);
            return 0;
        }
    }
    @Override
    public int delete(String code) {

        try {

            String sql = "DELETE FROM courses WHERE code=?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, code);

            stmt.executeUpdate();

            return 1;

        } catch (SQLException e) {

            Logger.getLogger(CourseDAOImpl.class.getName()).log(Level.SEVERE, null, e);

            return 0;
        }
    }
    @Override
    public List<Course> getAll() {

        List<Course> listCourse = new ArrayList<>();

        try {

            String sql = "SELECT * FROM courses";

            PreparedStatement stmt = connection.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Course course = new Course(
                        rs.getString("code"),
                        rs.getString("name"),
                        rs.getInt("sks"),
                        rs.getInt("semester")
                );

                listCourse.add(course);

            }

        } catch (SQLException e) {

            Logger.getLogger(CourseDAOImpl.class.getName()).log(Level.SEVERE, null, e);

        }

        return listCourse;
    }
    @Override
    public List<Course> search(String keyword) {

        List<Course> listCourse = new ArrayList<>();

        try {

            String sql = "SELECT * FROM courses WHERE code LIKE ? OR name LIKE ?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            String cari = "%" + keyword + "%";

            stmt.setString(1, cari);
            stmt.setString(2, cari);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Course course = new Course(
                        rs.getString("code"),
                        rs.getString("name"),
                        rs.getInt("sks"),
                        rs.getInt("semester")
                );

                listCourse.add(course);

            }

        } catch (SQLException e) {

            Logger.getLogger(CourseDAOImpl.class.getName()).log(Level.SEVERE, null, e);

        }

        return listCourse;
    }
    @Override
    public List<Course> pagination(int startData, int jumlahData) {

        List<Course> listCourse = new ArrayList<>();

        try {

            String sql = "SELECT * FROM courses LIMIT ?, ?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setInt(1, startData);
            stmt.setInt(2, jumlahData);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Course course = new Course(
                        rs.getString("code"),
                        rs.getString("name"),
                        rs.getInt("sks"),
                        rs.getInt("semester")
                );

                listCourse.add(course);

            }

        } catch (SQLException e) {

            Logger.getLogger(CourseDAOImpl.class.getName()).log(Level.SEVERE, null, e);

        }

        return listCourse;
    }
    @Override
    public int getTotalData() {

        try {

        String sql = "SELECT COUNT(*) FROM courses";

        PreparedStatement stmt = connection.prepareStatement(sql);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return rs.getInt(1);
        }

    } catch (SQLException e) {
        Logger.getLogger(CourseDAOImpl.class.getName()).log(Level.SEVERE, null, e);
    }

    return 0;
    }
}
