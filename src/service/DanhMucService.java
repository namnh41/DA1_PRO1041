package service;

import java.util.ArrayList;
import model.DanhMuc;

/**
 *
 * @author ADMIN
 */
public interface DanhMucService {

    public ArrayList<DanhMuc> getAllDanhMuc();
    Integer addDanhMuc(DanhMuc danhMuc);
    Integer updateDanhMuc(DanhMuc danhMuc);
    Integer deleteDanhMuc(int MaDM);
}
