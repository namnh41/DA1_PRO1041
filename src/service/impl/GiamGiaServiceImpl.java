package service.impl;

import java.util.ArrayList;
import model.GiamGia;
import repository.GiamGiaRepository;
import service.GiamGiaService;

/**
 *
 * @author ADMIN
 */
public class GiamGiaServiceImpl implements GiamGiaService{
    private final GiamGiaRepository giamGiaRepository = new GiamGiaRepository();

    @Override
    public ArrayList<GiamGia> getAllGiamGia() {
        return giamGiaRepository.getAllGiamGia();
    }
    
}
