package model;

public class ThanhToan {

    private int maTT;
    private String hinhThucThanhToan;

    public ThanhToan() {
    }

    public ThanhToan(int maTT, String hinhThucThanhToan) {
        this.maTT = maTT;
        this.hinhThucThanhToan = hinhThucThanhToan;
    }

    public int getMaTT() {
        return maTT;
    }

    public void setMaTT(int maTT) {
        this.maTT = maTT;
    }

    public String getHinhThucThanhToan() {
        return hinhThucThanhToan;
    }

    public void setHinhThucThanhToan(String hinhThucThanhToan) {
        this.hinhThucThanhToan = hinhThucThanhToan;
    }

}
