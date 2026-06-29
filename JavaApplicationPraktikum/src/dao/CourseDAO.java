/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.util.List;
import model.Course;
/**
 *
 * @author LoQ
 */
public interface CourseDAO {

    int insert(Course course);

    int update(Course course, String oldCode);

    int delete(String code);

    List<Course> getAll();

    List<Course> search(String keyword);

    List<Course> pagination(int startData, int jumlahData);

    int getTotalData();

}
