package service.impl;

import java.util.ArrayList;
import model.Size;
import repository.SizeRepository;
import service.SizeService;

/**
 *
 * @author ADMIN
 */
public class SizeServiceImpl implements SizeService{
    
    private final SizeRepository sizeRepository = new SizeRepository();

    @Override
    public ArrayList<Size> getAllSize() {
        return sizeRepository.getAllSize();
    }

    @Override
    public Integer addSize(Size size) {
        return sizeRepository.addSize(size);
    }

    @Override
    public Integer updateSize(Size size) {
        return sizeRepository.updateSize(size);
    }

    @Override
    public Integer deleteSize(int MaSize) {
        return sizeRepository.deleteSize(MaSize);
    }
    
    
    
}
