package repository;

import java.util.ArrayList;
import model.DanhMuc;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import utilities.JdbcHelper;

/**
 *
 * @author ADMIN
 */
public class DanhMucRepository {

    public ArrayList<DanhMuc> getAllDanhMuc() {
        ArrayList<DanhMuc> listDanhMuc = new ArrayList<>();
        Connection cn = JdbcHelper.getConnection();
        Statement stm;
        String sql = "SELECT * FROM DANH_MUC";
        try {
            stm = cn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                DanhMuc danhMuc = new DanhMuc(rs.getInt("MaDM"), rs.getString("TenDanhMuc"), rs.getBoolean("TrangThai"));
                listDanhMuc.add(danhMuc);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DanhMucRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
        return listDanhMuc;
    }

    public Integer addDanhMuc(DanhMuc danhMuc) {
        Integer row = null;
        String sql = "INSERT INTO DANH_MUC(TenDanhMuc,TrangThai)\n"
                + "VALUES(?,?)";
        Connection cn = JdbcHelper.getConnection();
        try {
            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setString(1, danhMuc.getTenDanhMuc());
            pstm.setBoolean(2, danhMuc.isTrangThai());
            row = pstm.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(MauSacRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
        return row;
    }

    public Integer updateDanhMuc(DanhMuc danhMuc) {
        Integer row = null;
        String sql = "UPDATE DANH_MUC\n"
                + "SET TenDanhMuc = ?, TrangThai = ?\n"
                + "WHERE MaDM = ?";
        Connection cn = JdbcHelper.getConnection();
        try {
            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setString(1, danhMuc.getTenDanhMuc());
            pstm.setBoolean(2, danhMuc.isTrangThai());
            pstm.setInt(3, danhMuc.getMaDM());
            row = pstm.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(MauSacRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
        return row;
    }

    public Integer deleteDanhMuc(int MaDM) {
        Integer row = null;
        Connection cn = JdbcHelper.getConnection();
        String sql = "DELETE DANH_MUC\n"
                + "WHERE MaDM = ?";
        try {
            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setInt(1, MaDM);
            row = pstm.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(DanhMucRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return row;
    }
}
