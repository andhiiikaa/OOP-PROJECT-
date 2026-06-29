/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.CourseDAO;
import dao.CourseDAOImpl;
import java.util.List;
import model.Course;
/**
 *
 * @author LoQ
 */
public class CourseController {
    
    private CourseDAO dao;

    public CourseController() {
        dao = new CourseDAOImpl();
    }

    public int insert(Course course) {
        return dao.insert(course);
    }

    public int update(Course course , String oldCode) {
        return dao.update(course,oldCode);
    }

    public int delete(String code) {
        return dao.delete(code);
    }

    public List<Course> getAll() {
        return dao.getAll();
    }

    public List<Course> search(String keyword) {
        return dao.search(keyword);
    }

    public List<Course> pagination(int startData, int jumlahData) {
        return dao.pagination(startData, jumlahData);
    }

    public int getTotalData() {
        return dao.getTotalData();
    }
}
