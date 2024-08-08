package repository;

import java.util.ArrayList;
import model.Size;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import utilities.JdbcHelper;

/**
 *
 * @author ADMIN
 */
public class SizeRepository {

    public ArrayList<Size> getAllSize() {
        ArrayList<Size> listSize = new ArrayList<>();
        Connection cn = JdbcHelper.getConnection();
        String sql = "select * from SIZE";
        try {
            Statement stm = cn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                Size size = new Size(rs.getInt("MaSize"), rs.getInt("KichThuoc"), rs.getBoolean("TrangThai"));
                listSize.add(size);
            }
        } catch (SQLException ex) {
            Logger.getLogger(SizeRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
        return listSize;
    }

    public Integer addSize(Size size) {
        Integer row = null;
        String sql = "INSERT INTO SIZE(KichThuoc,TrangThai)\n"
                + "VALUES (?,?)";
        Connection cn = JdbcHelper.getConnection();
        try {
            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setInt(1, size.getKichThuoc());
            pstm.setBoolean(2, size.isTrangThai());
            row = pstm.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(SizeRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
        return row;
    }

    public Integer updateSize(Size size) {
        Integer row = null;
        String sql = "UPDATE SIZE\n"
                + "SET KichThuoc = ?, TrangThai = ?\n"
                + "WHERE MaSize = ?";
        Connection cn = JdbcHelper.getConnection();
        try {
            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setInt(1, size.getKichThuoc());
            pstm.setBoolean(2, size.isTrangThai());
            pstm.setInt(3, size.getMaSize());
            row = pstm.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(SizeRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
        return row;
    }

    public Integer deleteSize(int MaSize) {
        Integer row = null;
        Connection cn = JdbcHelper.getConnection();
        String sql = "DELETE SIZE\n"
                + "WHERE MaSize = ?";
        try {
            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setInt(1, MaSize);
            row = pstm.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(SizeRepository.class.getName()).log(Level.SEVERE, null, ex);
        }

        return row;
    }
}
