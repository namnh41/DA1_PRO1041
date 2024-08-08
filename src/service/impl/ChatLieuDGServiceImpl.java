/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.impl;

import java.util.ArrayList;
import model.ChatLieuDeGiay;
import repository.ChatLieuDGRepository;
import service.ChatLieuDGService;

/**
 *
 * @author ADMIN
 */
public class ChatLieuDGServiceImpl implements ChatLieuDGService{
    
    private final ChatLieuDGRepository chatLieuDGRepository = new ChatLieuDGRepository();

    @Override
    public ArrayList<ChatLieuDeGiay> getAllChatLieDG() {
        return chatLieuDGRepository.getAllChatLieDG();
    }

    @Override
    public Integer addChatLieuDG(ChatLieuDeGiay cldg) {
        return chatLieuDGRepository.addChatLieuDG(cldg);
    }

    @Override
    public Integer updateChatLieuDG(ChatLieuDeGiay cldg) {
        return chatLieuDGRepository.updateChatLieuDG(cldg);
    }

    @Override
    public Integer deleteChatLieuDG(int MaCLDe) {
        return chatLieuDGRepository.deleteChatLieuDG(MaCLDe);
    }
    
}
