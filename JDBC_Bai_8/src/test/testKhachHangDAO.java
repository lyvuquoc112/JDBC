/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import dao.KhachHangDAO;
import database.JDBCUtil;
import java.sql.Date;
import java.util.ArrayList;
import model.KhachHang;

/**
 *
 * @author hanly
 */
public class testKhachHangDAO {
    public static void main(String[] args) {
//        KhachHang khachHang1 = new KhachHang(2, "Ly Vu Quoc Huy", Date.valueOf("2005-02-16"), "50 Dinh Tien Hoang");
//        KhachHang khachHang2 = new KhachHang(3, "Ly Vu Quoc", Date.valueOf("2005-02-16"), "50 Dinh Tien Hoang");
//        KhachHangDAO.getInstance().insert(khachHang2);
        
//        for (int i = 0; i < 100; i++) {
//            KhachHang khachHang = new KhachHang(i, "Ly Vu Quoc Huy de "+i, Date.valueOf("2005-02-16"), "Dinh Tien Hoang");
//            KhachHangDAO.getInstance().insert(khachHang);
//        }

        //test update
//        KhachHang khachHang2 = new KhachHang(101, "Manh Thi", Date.valueOf("2005-02-16"), "120 Dinh Tien Hoang");  
//        KhachHangDAO.getInstance().update(khachHang2);
        //test delete
//        for (int i = 0; i < 100; i++) {
//            KhachHang khachHang = new KhachHang(i, "Ly Vu Quoc Huy de "+i, Date.valueOf("2005-02-16"), "Dinh Tien Hoang");
//            KhachHangDAO.getInstance().delete(khachHang);
//        }


         //test select all//
        ArrayList<KhachHang> list = KhachHangDAO.getInstance().selectAll();
        for (KhachHang khachHang : list) {
            System.out.println(khachHang);
        }
        
        System.out.println("--------------------------------------------------");
        
        // test select by id//
        KhachHang find = new KhachHang();
        find.setId(2);
        KhachHang khachHang2 = KhachHangDAO.getInstance().selectById(find);
        System.out.println(khachHang2);
        
        System.out.println("---------------------------------------------------");
        // test select by condition
        ArrayList<KhachHang> list2 = KhachHangDAO.getInstance().selectByCondition("hoVaTen like '%Quoc%'");
        for (KhachHang khachHang : list2) {
            System.out.println(khachHang);
        }
    }
}
