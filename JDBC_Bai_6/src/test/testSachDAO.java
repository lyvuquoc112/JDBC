/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import dao.SachDAO;
import model.Sach;

/**
 *
 * @author hanly
 */
public class testSachDAO {
    public static void main(String[] args) {
        /*
        Sach sach1 = new Sach("LTJAVA", "Lap trinh Java", 50000, 2025);
        Sach sach2 = new Sach("LTC", "Lap trinh C", 70000, 2030);
        
        SachDAO.getInstance().insert(sach2);
        */
        
        /*
        for (int i = 0; i < 100; i++) {
            Sach sach = new Sach("LT"+i, "Lap trinh i:"+i, 40000, 2005);
            SachDAO.getInstance().insert(sach);
        }
        */
        
        /* Test update */
//        Sach sach2 = new Sach("LTC", "Lap trinh C", 99999, 2030);
//        SachDAO.getInstance().update(sach2); 

        /* Test delete */
        for (int i = 0; i < 100; i++) {
            Sach sach = new Sach("LT"+i, "Lap trinh i:"+i, 40000, 2005);
            SachDAO.getInstance().delete(sach);
        }
    }
}
