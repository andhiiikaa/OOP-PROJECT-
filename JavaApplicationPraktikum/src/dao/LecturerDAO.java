/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;
import java.util.List;
import model.Lecturer;
/**
 *
 * @author LoQ
 */
public interface LecturerDAO {
    int insert(Lecturer lecturer);

    int update(Lecturer lecturer, String oldNidn);

    int delete(String nidn);

    List<Lecturer> getAll();

    List<Lecturer> search(String keyword);

    List<Lecturer> pagination(int startData, int jumlahData);

    int getTotalData();
}
