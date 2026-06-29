/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;
import java.util.List;
import model.User;

/**
 *
 * @author LoQ
 */
public interface UserDAO {
    int insert(User user);

    int update(User user, int oldId);

    int delete(int id);

    List<User> getAll();

    List<User> search(String keyword);

    List<User> pagination(int startData, int jumlahData);

    int getTotalData();

    User login(String email, String password);
}
