/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.StudentDAO;
import dao.StudentDAOImpl;
import java.util.List;
import model.Student;

/**
 *
 * @author LoQ
 */
public class StudentController {
    
    private StudentDAO studentDAO;

    public StudentController() {
        studentDAO = new StudentDAOImpl();
    }

    public int insert(Student student) {
        return studentDAO.insert(student);
    }

    public int update(Student student, String oldNim) {
        return studentDAO.update(student, oldNim);
    }

    public int delete(String nim) {
        return studentDAO.delete(nim);
    }

    public List<Student> getAll() {
        return studentDAO.getAll();
    }

    public List<Student> search(String keyword) {
        return studentDAO.search(keyword);
    }

    public List<Student> pagination(int startData, int jumlahData) {
        return studentDAO.pagination(startData, jumlahData);
    }

    public int getTotalData() {
        return studentDAO.getTotalData();
    }
    
}
