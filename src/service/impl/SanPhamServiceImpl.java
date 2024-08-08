/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.impl;

import java.util.ArrayList;
import model.SanPham;
import repository.SanPhamRopository;
import service.SanPhamService;

/**
 *
 * @author ADMIN
 */
public class SanPhamServiceImpl implements SanPhamService {

    public final SanPhamRopository sanPhamRopository = new SanPhamRopository();

    @Override
    public ArrayList<SanPham> getAllSanPham() {
        return sanPhamRopository.getAllSanPham();
    }

    @Override
    public Integer deleteSanPham(int MaSP) {
        return sanPhamRopository.deleteSanPham(MaSP);
    }

    @Override
    public Integer addSanPham(SanPham sanPham) {
        return sanPhamRopository.addSanPham(sanPham);
    }

    @Override
    public Integer updateSanPham(SanPham sanPham) {
        return sanPhamRopository.updateSanPham(sanPham);
    }

    
    
}
