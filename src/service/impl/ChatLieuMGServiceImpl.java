package service.impl;

import java.util.ArrayList;
import model.ChatLieuMatGiay;
import repository.ChatLieuMGRepository;
import service.ChatLieuMGService;

/**
 *
 * @author ADMIN
 */
public class ChatLieuMGServiceImpl implements ChatLieuMGService {

    private final ChatLieuMGRepository chatLieuMGRepository = new ChatLieuMGRepository();

    @Override
    public ArrayList<ChatLieuMatGiay> getAllChatLieuMG() {
        return chatLieuMGRepository.getAllChatLieuMG();
    }

    @Override
    public Integer addChatLieuMG(ChatLieuMatGiay chatLieu) {
        return chatLieuMGRepository.addChatLieuMG(chatLieu);
    }

    @Override
    public Integer updateChatLieu(ChatLieuMatGiay chatLieu) {
        return chatLieuMGRepository.updateChatLieu(chatLieu);
    }

    @Override
    public Integer deleteChatLieu(int MaCL) {
        return chatLieuMGRepository.deleteChatLieu(MaCL);
    }
    
    
}
