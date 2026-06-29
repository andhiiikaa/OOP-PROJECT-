/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import dao.LecturerDAO;
import dao.LecturerDAOImpl;
import java.util.List;
import model.Lecturer;

/**
 *
 * @author LoQ
 */
public class LecturerController {
    
    private LecturerDAO lecturerDAO;

    public LecturerController() {
        lecturerDAO = new LecturerDAOImpl();
    }

    public int insert(Lecturer lecturer) {
        return lecturerDAO.insert(lecturer);
    }

    public int update(Lecturer lecturer, String oldNidn) {
        return lecturerDAO.update(lecturer, oldNidn);
    }

    public int delete(String nidn) {
        return lecturerDAO.delete(nidn);
    }

    public List<Lecturer> getAll() {
        return lecturerDAO.getAll();
    }

    public List<Lecturer> search(String keyword) {
        return lecturerDAO.search(keyword);
    }

    public List<Lecturer> pagination(int startData, int jumlahData) {
        return lecturerDAO.pagination(startData, jumlahData);
    }

    public int getTotalData() {
        return lecturerDAO.getTotalData();
    }
}
