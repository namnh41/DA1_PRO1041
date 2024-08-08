package service;

import java.util.ArrayList;
import model.SanPham;

/**
 *
 * @author ADMIN
 */
public interface SanPhamService {
    ArrayList<SanPham> getAllSanPham();
    Integer deleteSanPham(int MaSP);
    Integer addSanPham(SanPham sanPham);
    Integer updateSanPham(SanPham sanPham);
}
