/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import dao.SachDAO;
import java.util.ArrayList;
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
//        for (int i = 0; i < 100; i++) {
//            Sach sach = new Sach("LT"+i, "Lap trinh i:"+i, 40000, 2005);
//            SachDAO.getInstance().delete(sach);
//        }

        // Test select all//
//        ArrayList<Sach> list = SachDAO.getInstance().selectAll();
//        for (Sach sach : list) {
//            System.out.println(sach.toString());
//        }

        // Test select by ID//
//        Sach find = new Sach();
//        find.setId("LTC");
//        Sach sach2 = SachDAO.getInstance().selectById(find);
//        System.out.println(sach2);

        // Test select with condition
        
//        ArrayList<Sach> list2 = SachDAO.getInstance().selectByCondition("giaBan < 70000");
//        for (Sach sach : list2) {
//            System.out.println(sach.toString());
//        }
    }
}
