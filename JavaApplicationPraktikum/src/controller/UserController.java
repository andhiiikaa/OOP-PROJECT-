/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.UserDAO;
import dao.UserDAOImpl;
import java.util.List;
import model.User;
/**
 *
 * @author LoQ
 */
public class UserController {
     private UserDAO userDAO;

    public UserController() {
        userDAO = new UserDAOImpl();
    }

    public int insert(User user) {
        return userDAO.insert(user);
    }

    public int update(User user, int id) {
        return userDAO.update(user, id);
    }

    public int delete(int id) {
        return userDAO.delete(id);
    }

    public List<User> getAll() {
        return userDAO.getAll();
    }

    public List<User> search(String keyword) {
        return userDAO.search(keyword);
    }

    public List<User> pagination(int startData, int jumlahData) {
        return userDAO.pagination(startData, jumlahData);
    }

    public int getTotalData() {
        return userDAO.getTotalData();
    }

    public User login(String email, String password) {
        return userDAO.login(email, password);
    }

}
