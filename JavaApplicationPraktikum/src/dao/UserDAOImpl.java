/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import org.mindrot.jbcrypt.BCrypt;
import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.User;
/**
 *
 * @author LoQ
 */
public class UserDAOImpl implements UserDAO {
     private Connection connection;

    public UserDAOImpl() {

        try {

            connection = DBConnection.getConnection();

        } catch (SQLException ex) {

            Logger.getLogger(UserDAOImpl.class.getName()).log(Level.SEVERE, null, ex);

        }

    }

    @Override
    public int insert(User user) {

        try {

            String sql = "INSERT INTO users(first_name,last_name,email,country,password) VALUES(?,?,?,?,?)";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, user.getFirstName());
            stmt.setString(2, user.getLastName());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getCountry());
            String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());

            stmt.setString(5, hashedPassword);

            stmt.executeUpdate();

            return 1;

        } catch (SQLException e) {

            Logger.getLogger(UserDAOImpl.class.getName()).log(Level.SEVERE, null, e);

            return 0;
        }

    }

    @Override
    public int update(User user, int oldId) {

        try {

            String sql = "UPDATE users SET first_name=?,last_name=?,email=?,country=?,password=? WHERE id=?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, user.getFirstName());
            stmt.setString(2, user.getLastName());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getCountry());
            String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
            stmt.setString(5, hashedPassword);
            stmt.setInt(6, oldId);

            stmt.executeUpdate();

            return 1;

        } catch (SQLException e) {

            Logger.getLogger(UserDAOImpl.class.getName()).log(Level.SEVERE, null, e);

            return 0;

        }

    }

    @Override
    public int delete(int id) {

        try {

            String sql = "DELETE FROM users WHERE id=?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setInt(1, id);

            stmt.executeUpdate();

            return 1;

        } catch (SQLException e) {

            Logger.getLogger(UserDAOImpl.class.getName()).log(Level.SEVERE, null, e);

            return 0;

        }

    }

    @Override
    public List<User> getAll() {

        List<User> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM users";

            PreparedStatement stmt = connection.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                User user = new User(
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("country"),
                        rs.getString("password")
                );

                user.setId(rs.getInt("id"));

                list.add(user);

            }

        } catch (SQLException e) {

            Logger.getLogger(UserDAOImpl.class.getName()).log(Level.SEVERE, null, e);

        }

        return list;

    }

    @Override
    public List<User> search(String keyword) {

        List<User> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM users WHERE first_name LIKE ? OR last_name LIKE ? OR email LIKE ? OR country LIKE ?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            String cari = "%" + keyword + "%";

            stmt.setString(1, cari);
            stmt.setString(2, cari);
            stmt.setString(3, cari);
            stmt.setString(4, cari);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                User user = new User(
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("country"),
                        rs.getString("password")
                );

                user.setId(rs.getInt("id"));

                list.add(user);

            }

        } catch (SQLException e) {

            Logger.getLogger(UserDAOImpl.class.getName()).log(Level.SEVERE, null, e);

        }

        return list;

    }

    @Override
    public List<User> pagination(int startData, int jumlahData) {

        List<User> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM users LIMIT ?,?";

            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setInt(1, startData);
            stmt.setInt(2, jumlahData);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                User user = new User(
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("country"),
                        rs.getString("password")
                );

                user.setId(rs.getInt("id"));

                list.add(user);

            }

        } catch (SQLException e) {

            Logger.getLogger(UserDAOImpl.class.getName()).log(Level.SEVERE, null, e);

        }

        return list;

    }

    @Override
    public int getTotalData() {

        try {

            String sql = "SELECT COUNT(*) FROM users";

            PreparedStatement stmt = connection.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (SQLException e) {

            Logger.getLogger(UserDAOImpl.class.getName()).log(Level.SEVERE, null, e);

        }

        return 0;

    }

   @Override
public User login(String email, String password) {

    String sql = "SELECT * FROM users WHERE email=?";

    try (PreparedStatement stmt = connection.prepareStatement(sql)) {

        stmt.setString(1, email);

        try (ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {

                String hashedPassword = rs.getString("password");

                if (BCrypt.checkpw(password, hashedPassword)) {

                    User user = new User(
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getString("email"),
                            rs.getString("country"),
                            rs.getString("password")
                    );

                    user.setId(rs.getInt("id"));

                    return user;
                }
            }
        }

    } catch (SQLException e) {
        Logger.getLogger(UserDAOImpl.class.getName()).log(Level.SEVERE, null, e);
    }

    return null;
}
}
 