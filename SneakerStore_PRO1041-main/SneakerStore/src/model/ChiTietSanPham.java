package model;

public class ChiTietSanPham {

    private int MaCTSP;
    private int SoLuong;
    private float DonGia;
    private SanPham MaSP;
    private ChatLieuDeGiay MaCLDe;
    private Size MaSize;
    private MauSac MaMS;
    private ChatLieuMatGiay MaCL;
    private String MoTa;
    private GiamGia MaGG;

    public ChiTietSanPham() {
    }

    public ChiTietSanPham(int MaCTSP, int SoLuong, float DonGia, SanPham MaSP, ChatLieuDeGiay MaCLDe, Size MaSize, MauSac MaMS, ChatLieuMatGiay MaCL, String MoTa, GiamGia MaGG) {
        this.MaCTSP = MaCTSP;
        this.SoLuong = SoLuong;
        this.DonGia = DonGia;
        this.MaSP = MaSP;
        this.MaCLDe = MaCLDe;
        this.MaSize = MaSize;
        this.MaMS = MaMS;
        this.MaCL = MaCL;
        this.MoTa = MoTa;
        this.MaGG = MaGG;
    }

    public int getMaCTSP() {
        return MaCTSP;
    }

    public int getSoLuong() {
        return SoLuong;
    }

    public float getDonGia() {
        return DonGia;
    }

    public SanPham getMaSP() {
        return MaSP;
    }

    public ChatLieuDeGiay getMaCLDe() {
        return MaCLDe;
    }

    public Size getMaSize() {
        return MaSize;
    }

    public MauSac getMaMS() {
        return MaMS;
    }

    public ChatLieuMatGiay getMaCL() {
        return MaCL;
    }

    public String getMoTa() {
        return MoTa;
    }

    public GiamGia getMaGG() {
        return MaGG;
    }

    public void setMaCTSP(int MaCTSP) {
        this.MaCTSP = MaCTSP;
    }

    public void setSoLuong(int SoLuong) {
        this.SoLuong = SoLuong;
    }

    public void setDonGia(float DonGia) {
        this.DonGia = DonGia;
    }

    public void setMaSP(SanPham MaSP) {
        this.MaSP = MaSP;
    }

    public void setMaCLDe(ChatLieuDeGiay MaCLDe) {
        this.MaCLDe = MaCLDe;
    }

    public void setMaSize(Size MaSize) {
        this.MaSize = MaSize;
    }

    public void setMaMS(MauSac MaMS) {
        this.MaMS = MaMS;
    }

    public void setMaCL(ChatLieuMatGiay MaCL) {
        this.MaCL = MaCL;
    }

    public void setMoTa(String MoTa) {
        this.MoTa = MoTa;
    }

    public void setMaGG(GiamGia MaGG) {
        this.MaGG = MaGG;
    }

    public ChiTietSanPham(int MaCTSP, int SoLuong, float DonGia, SanPham MaSP, ChatLieuDeGiay MaCLDe, Size MaSize, MauSac MaMS, ChatLieuMatGiay MaCL, String MoTa) {
        this.MaCTSP = MaCTSP;
        this.SoLuong = SoLuong;
        this.DonGia = DonGia;
        this.MaSP = MaSP;
        this.MaCLDe = MaCLDe;
        this.MaSize = MaSize;
        this.MaMS = MaMS;
        this.MaCL = MaCL;
        this.MoTa = MoTa;
    }

}
