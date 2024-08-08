package service;

import java.util.ArrayList;
import model.Size;

/**
 *
 * @author ADMIN
 */
public interface SizeService {
    ArrayList<Size> getAllSize();
    Integer addSize(Size size);
    Integer updateSize(Size size);
    Integer deleteSize(int MaSize);
}
