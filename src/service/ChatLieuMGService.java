package service;

import java.util.ArrayList;
import model.ChatLieuMatGiay;

/**
 *
 * @author ADMIN
 */
public interface ChatLieuMGService {

    public ArrayList<ChatLieuMatGiay> getAllChatLieuMG();

    Integer addChatLieuMG(ChatLieuMatGiay chatLieu);

    Integer updateChatLieu(ChatLieuMatGiay chatLieu);
    
    Integer deleteChatLieu(int MaCL);
}
