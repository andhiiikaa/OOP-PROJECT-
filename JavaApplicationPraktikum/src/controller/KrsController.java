/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.KrsDAO;
import dao.KrsDAOImpl;
import java.util.List;
import model.KRS;
/**
 *
 * @author LoQ
 */
public class KrsController {
    
     private KrsDAO dao;
 

    public KrsController() {
        dao = new KrsDAOImpl();
    }
 
    public int insert(KRS krs) {
        return dao.insert(krs);
    }
 
    public int update(KRS krs, int oldKrsID) {
        return dao.update(krs, oldKrsID);
    }
 
    public int delete(int krsID) {
        return dao.delete(krsID);
    }
 
    public List<KRS> getAll() {
        return dao.getAll();
    }
 
    public List<KRS> search(String keyword) {
        return dao.search(keyword);
    }
 
    public List<KRS> pagination(int startData, int jumlahData) {
        return dao.pagination(startData, jumlahData);
    }
 
    public int getTotalData() {
        return dao.getTotalData();
    }
}
