package model;

import java.time.LocalDate;

public class SanPham {

    private int MaSP;
    private String TenSP;
    private LocalDate NgayNhap;
    private LocalDate NgayCapNhat;
    private boolean TrangThai;
    private DanhMuc MaDM;

    public SanPham() {
    }

    public SanPham(int MaSP, String TenSP, LocalDate NgayNhap, LocalDate NgayCapNhat, boolean TrangThai, DanhMuc MaDM) {
        this.MaSP = MaSP;
        this.TenSP = TenSP;
        this.NgayNhap = NgayNhap;
        this.NgayCapNhat = NgayCapNhat;
        this.TrangThai = TrangThai;
        this.MaDM = MaDM;
    }

    public int getMaSP() {
        return MaSP;
    }

    public String getTenSP() {
        return TenSP;
    }

    public LocalDate getNgayNhap() {
        return NgayNhap;
    }

    public LocalDate getNgayCapNhat() {
        return NgayCapNhat;
    }

    public boolean isTrangThai() {
        return TrangThai;
    }

    public DanhMuc getMaDM() {
        return MaDM;
    }

    public void setMaSP(int MaSP) {
        this.MaSP = MaSP;
    }

    public void setTenSP(String TenSP) {
        this.TenSP = TenSP;
    }

    public void setNgayNhap(LocalDate NgayNhap) {
        this.NgayNhap = NgayNhap;
    }

    public void setNgayCapNhat(LocalDate NgayCapNhat) {
        this.NgayCapNhat = NgayCapNhat;
    }

    public void setTrangThai(boolean TrangThai) {
        this.TrangThai = TrangThai;
    }

    public void setMaDM(DanhMuc MaDM) {
        this.MaDM = MaDM;
    }

    public SanPham(String TenSP) {
        this.TenSP = TenSP;
    }

    public SanPham(int MaSP) {
        this.MaSP = MaSP;
    }

    public SanPham(String TenSP, boolean TrangThai) {
        this.TenSP = TenSP;
        this.TrangThai = TrangThai;
    }

    @Override
    public String toString() {
        return TenSP;
    }

    Object replaceAll(String s, String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    

}
