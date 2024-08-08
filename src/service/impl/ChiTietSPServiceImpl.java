package service.impl;

import java.util.ArrayList;
import model.ChiTietSanPham;
import repository.ChiTietSPRepository;
import service.ChiTietSPService;

/**
 *
 * @author ADMIN
 */
public class ChiTietSPServiceImpl implements ChiTietSPService {

    private final ChiTietSPRepository chiTietSPRepository = new ChiTietSPRepository();

    @Override
    public ArrayList<ChiTietSanPham> getAllCTSP() {
        return chiTietSPRepository.getAllCTSP();
    }

    @Override
    public Integer addCTSP(ChiTietSanPham ctsp) {
        return chiTietSPRepository.addCTSP(ctsp);
    }

    @Override
    public Integer updateCTSP(ChiTietSanPham ctsp) {
        return chiTietSPRepository.updateCTSP(ctsp);
    }

    @Override
    public Integer deleteCTSP(int MaCTSP) {
        return chiTietSPRepository.deleteCTSP(MaCTSP);
    }

    @Override
    public Integer addCTSPMaGGNull(ChiTietSanPham ctsp) {
        return chiTietSPRepository.addCTSPMaGGNull(ctsp);
    }


    @Override
    public ArrayList<ChiTietSanPham> getCTSPByMa(int MaSP) {
        return chiTietSPRepository.getCTSPByMaSP(MaSP);
    }

    @Override
    public ArrayList<ChiTietSanPham> getCTSPMaGGNull() {
        return chiTietSPRepository.getCTSPMaGGNull();
    }

    @Override
    public Integer updateCTSPMaGGNull(ChiTietSanPham ctsp) {
        return chiTietSPRepository.updateCTSPMaGGNull(ctsp);
    }

    @Override
    public ArrayList<ChiTietSanPham> getSPByMa(int MaSP) {
        return chiTietSPRepository.getSPByMa(MaSP);
    }
    
    

}
