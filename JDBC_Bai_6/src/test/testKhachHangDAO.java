/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import dao.KhachHangDAO;
import database.JDBCUtil;
import java.sql.Date;
import model.KhachHang;

/**
 *
 * @author hanly
 */
public class testKhachHangDAO {
    public static void main(String[] args) {
//        KhachHang khachHang1 = new KhachHang(1, "Ly Vu Quoc Huy", Date.valueOf("2005-02-16"), "50 Dinh Tien Hoang");
//        KhachHang khachHang2 = new KhachHang(101, "Ly Vu Quoc", Date.valueOf("2005-02-16"), "50 Dinh Tien Hoang");
//        
//        KhachHangDAO.getInstance().insert(khachHang2);
        
//        for (int i = 0; i < 100; i++) {
//            KhachHang khachHang = new KhachHang(i, "Ly Vu Quoc Huy de "+i, Date.valueOf("2005-02-16"), "Dinh Tien Hoang");
//            KhachHangDAO.getInstance().insert(khachHang);
//        }

        //test update
//        KhachHang khachHang2 = new KhachHang(101, "Manh Thi", Date.valueOf("2005-02-16"), "120 Dinh Tien Hoang");  
//        KhachHangDAO.getInstance().update(khachHang2);
        //test delete
        for (int i = 0; i < 100; i++) {
            KhachHang khachHang = new KhachHang(i, "Ly Vu Quoc Huy de "+i, Date.valueOf("2005-02-16"), "Dinh Tien Hoang");
            KhachHangDAO.getInstance().delete(khachHang);
        }
    }
}
