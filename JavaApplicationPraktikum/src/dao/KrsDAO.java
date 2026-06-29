/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.util.List;
import model.KRS;
/**
 *
 * @author LoQ
 */
public interface KrsDAO {
    
    int insert(KRS krs);
   
    int update(KRS krs, int oldKrsID);
 
    int delete(int krsID);
  
    List<KRS> getAll();
  
    List<KRS> search(String keyword);
   
    List<KRS> pagination(int startData, int jumlahData);

    int getTotalData();

}
