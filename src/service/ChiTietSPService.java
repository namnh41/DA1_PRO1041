package service;

import java.util.ArrayList;
import model.ChiTietSanPham;

/**
 *
 * @author ADMIN
 */
public interface ChiTietSPService {

    ArrayList<ChiTietSanPham> getAllCTSP();

    Integer addCTSP(ChiTietSanPham ctsp);

    Integer updateCTSP(ChiTietSanPham ctsp);

    Integer deleteCTSP(int MaCTSP);

    Integer addCTSPMaGGNull(ChiTietSanPham ctsp);

    ArrayList<ChiTietSanPham> getCTSPByMa(int MaSP);

    ArrayList<ChiTietSanPham> getCTSPMaGGNull();

    Integer updateCTSPMaGGNull(ChiTietSanPham ctsp);

    ArrayList<ChiTietSanPham> getSPByMa(int MaSP);
}
