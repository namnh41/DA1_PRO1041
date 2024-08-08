package service;

import java.util.ArrayList;
import model.ChatLieuDeGiay;

/**
 *
 * @author ADMIN
 */
public interface ChatLieuDGService {

    ArrayList<ChatLieuDeGiay> getAllChatLieDG();
    Integer addChatLieuDG(ChatLieuDeGiay cldg);
    Integer updateChatLieuDG(ChatLieuDeGiay cldg);
    Integer deleteChatLieuDG(int MaCLDe);
}
