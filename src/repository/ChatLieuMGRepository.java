package repository;

import java.util.ArrayList;
import model.ChatLieuMatGiay;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import utilities.JdbcHelper;

/**
 *
 * @author ADMIN
 */
public class ChatLieuMGRepository {

    //Chất liệu mặt giày
    public ArrayList<ChatLieuMatGiay> getAllChatLieuMG() {
        ArrayList<ChatLieuMatGiay> listChatLieuMG = new ArrayList<>();
        Connection cn = JdbcHelper.getConnection();
        String sql = "SELECT * FROM CHAT_LIEU";
        try {
            Statement stm = cn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                ChatLieuMatGiay chatLieu = new ChatLieuMatGiay(rs.getInt("MaCL"), rs.getString("TenChatLieu"), rs.getBoolean("TrangThai"));
                listChatLieuMG.add(chatLieu);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ChatLieuMGRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
        return listChatLieuMG;
    }

    public Integer addChatLieuMG(ChatLieuMatGiay chatLieu) {
        Integer row = null;
        String sql = "INSERT INTO CHAT_LIEU(TenChatLieu,TrangThai)\n"
                + "VALUES(?,?)";
        Connection cn = JdbcHelper.getConnection();
        try {
            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setString(1, chatLieu.getTenChatLieu());
            pstm.setBoolean(2, chatLieu.isTrangThai());
            row = pstm.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(MauSacRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
        return row;
    }

    public Integer updateChatLieu(ChatLieuMatGiay chatLieu) {
        Integer row = null;
        String sql = "UPDATE CHAT_LIEU\n"
                + "SET TenChatLieu = ?, TrangThai = ?\n"
                + "WHERE MaCL = ?";
        Connection cn = JdbcHelper.getConnection();
        try {
            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setString(1, chatLieu.getTenChatLieu());
            pstm.setBoolean(2, chatLieu.isTrangThai());
            pstm.setInt(3, chatLieu.getMaCL());
            row = pstm.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(MauSacRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
        return row;
    }
    
        public Integer deleteChatLieu(int MaCL) {
        Integer row = null;
        Connection cn = JdbcHelper.getConnection();
        String sql = "DELETE CHAT_LIEU\n"
                + "WHERE MaCL = ?";
        try {
            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setInt(1, MaCL);
            row = pstm.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(DanhMucRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return row;
    }
}
