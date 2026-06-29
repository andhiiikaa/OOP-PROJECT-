/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.List;
import model.Student;

/**
 *
 * @author LoQ
 */
public interface StudentDAO {
    int insert(Student student);
    int update(Student student, String oldNim);
    int delete(String nim);
    List<Student> getAll();
    List<Student> search(String keyword);
    List<Student> pagination(int startData, int jumlahData);
    int getTotalData();
}
