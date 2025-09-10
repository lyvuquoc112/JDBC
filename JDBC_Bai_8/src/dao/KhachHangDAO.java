/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import database.JDBCUtil;
import java.sql.Statement;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.Date;
import model.KhachHang;

/**
 *
 * @author hanly
 */
public class KhachHangDAO implements DAOInterface<KhachHang> {

    public static KhachHangDAO getInstance() {
        return new KhachHangDAO();
    }

    @Override
    public int insert(KhachHang t) {
        int ketQua = 0;
        try {
            // Step 1: ket noi
            Connection con = JDBCUtil.getConnection();
            // Step 2: tao statement
            Statement st = con.createStatement();
            // Step 3: thuc thi cau lenh SQL
            String sql = "insert into khacHang(id, hoVaTen, ngaySinh, diaChi) VALUES("
                    + t.getId() + ", '"
                    + t.getHoVaTen() + "','"
                    + t.getNgaySinh() + "','"
                    + t.getDiaChi() + "')";

            ketQua = st.executeUpdate(sql);
            System.out.println("Ban thuc thi cau lenh: " + sql);
            System.out.println("Co: " + ketQua + " dong thay doi");
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public int update(KhachHang t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            Statement st = con.createStatement();
            String sql = "UPDATE khacHang SET "
                    + " hoVaTen='" + t.getHoVaTen() + "',"
                    + " ngaySinh='" + t.getNgaySinh() + "',"
                    + " diaChi='" + t.getDiaChi() + "'"
                    + " WHERE id=" + t.getId();
            ketQua = st.executeUpdate(sql);
            System.out.println("Thuc hien cau lenh: " + sql);
            System.out.println("Co: " + ketQua + " dong thay doi");
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public int delete(KhachHang t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            Statement st = con.createStatement();
            String sql = "DELETE from khacHang"
                    + " WHERE id=" + t.getId();
            ketQua = st.executeUpdate(sql);
            System.out.println("Thuc hien cau lenh: " + sql);
            System.out.println("Co: " + ketQua + " dong thay doi");
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public ArrayList<KhachHang> selectAll() {
        ArrayList<KhachHang> ketQua = new ArrayList<KhachHang>();
        try {
            Connection con = JDBCUtil.getConnection();

            Statement st = con.createStatement();

            String sql = "SELECT * FROM khacHang";
            System.out.println("Ban vua thuc thi cau lenh: " + sql);

            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                int id = rs.getInt("id");
                String hoVaTen = rs.getString("hoVaTen");
                Date ngaySinh = rs.getDate("ngaySinh");
                String diaChi = rs.getString("diaChi");
                KhachHang khachHang = new KhachHang(id, hoVaTen, ngaySinh, diaChi);
                ketQua.add(khachHang);
            }
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public KhachHang selectById(KhachHang t) {
        KhachHang ketQua = null;
        try {
            Connection con = JDBCUtil.getConnection();

            Statement st = con.createStatement();

            String sql = "SELECT * FROM khacHang WHERE id=" + t.getId();
            System.out.println("Ban vua thuc thi dong lenh: " + sql);

            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                int id = rs.getInt("id");
                String hoVaTen = rs.getString("hoVaTen");
                Date ngaySinh = rs.getDate("ngaySinh");
                String diaChi = rs.getString("diaChi");

                ketQua = new KhachHang(id, hoVaTen, ngaySinh, diaChi);
            }
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public ArrayList<KhachHang> selectByCondition(String condition) {
        ArrayList<KhachHang> ketQua = new ArrayList<KhachHang>();

        try {
            Connection con = JDBCUtil.getConnection();

            Statement st = con.createStatement();

            String sql = "SELECT * FROM khacHang WHERE "+condition;
            System.out.println("Ban vua thuc thi dong lenh: " + sql);

            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                int id = rs.getInt("id");
                String hoVaTen = rs.getString("hoVaTen");
                Date ngaySinh = rs.getDate("ngaySinh");
                String diaChi = rs.getString("diaChi");

                KhachHang khachHang = new KhachHang(id, hoVaTen, ngaySinh, diaChi);

                ketQua.add(khachHang);
            }
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }
}
