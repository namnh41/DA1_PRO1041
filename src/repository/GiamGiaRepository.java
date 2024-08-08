package repository;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.GiamGia;
import utilities.JdbcHelper;

/**
 *
 * @author ADMIN
 */
public class GiamGiaRepository {

    public ArrayList<GiamGia> getAllGiamGia() {
        ArrayList<GiamGia> listGiamGia = new ArrayList<>();
        Connection cn = JdbcHelper.getConnection();
        Statement stm;
        String sql = "SELECT * FROM Giam_Gia";
        try {
            stm = cn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                GiamGia giamGia = new GiamGia(rs.getInt("MaGG"), rs.getString("TenMaGiam"), rs.getFloat("MucGiam"), rs.getDate("NgayBatDau"), rs.getDate("NgayKetThuc"), rs.getString("GhiChu"));
                listGiamGia.add(giamGia);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DanhMucRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
        return listGiamGia;
    }

}
