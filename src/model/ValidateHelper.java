/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import model.DanhMuc;
import model.SanPham;
import service.ChiTietSPService;
import service.impl.DanhMucServiceImpl;
import service.impl.SanPhamServiceImpl;
import service.DanhMucService;
import service.SanPhamService;
import service.impl.ChiTietSPServiceImpl;

/**
 *
 * @author ASUS
 */
public class ValidateHelper {
      public static Boolean CheckNull(JTextField txt, String mss ) {
        if (txt.getText().equals("") || txt.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, mss);
              
            txt.setText("");
            txt.requestFocus();
            return true;
        }
        return false;
    }

    public static Boolean CheckSelectedRow(int index, String mss) {
        if (index < 0) {
            JOptionPane.showMessageDialog(null, mss);
            return true;
        }
        return false;
    }

    public static Boolean confirmDelete(Integer confirm) {
        if (confirm != JOptionPane.YES_OPTION) {
            return true;
        }
        return false;
    }

    public static Boolean checkRowCount(int getRowCount, String mss) {
        if (getRowCount < 1) {
            JOptionPane.showMessageDialog(null, mss);
            return true;
        }
        return false;
    }

    public static Boolean checkDanhMuc(int index, String mss) {
        if (index == -1) {
            JOptionPane.showMessageDialog(null, mss);
            return true;
        }
        return false;
    }

    public static Boolean checkTrungTen(JTextField txt, String mss) {
        SanPhamService sanPhamService = new SanPhamServiceImpl();
        DanhMucService danhMucService = new DanhMucServiceImpl();
        for (SanPham sp : sanPhamService.getAllSanPham()) {
            if (sp.getTenSP().replaceAll("\\s", "").toLowerCase().equals(txt.getText().replaceAll("\\s", "").toLowerCase())) {
                JOptionPane.showMessageDialog(null, mss);
                txt.setText("");
                txt.requestFocus();
                return true;
            }
        }
        for (DanhMuc dm : danhMucService.getAllDanhMuc()) {
            if (dm.getTenDanhMuc().replaceAll("\\s", "").toLowerCase().equals(txt.getText().replaceAll("\\s", "").toLowerCase())) {
                JOptionPane.showMessageDialog(null, mss);
                return true;
            }
        }
        return false;
    }
//      public static Boolean checkTrungTenSPCT(JTextField txt, String mss) {
//        SanPhamService sanPhamService = new SanPhamServiceImpl();
//        DanhMucService danhMucService = new DanhMucServiceImpl();
//        for (ChiTietSanPham ctsp : ChiTietSPService.get()) {
//            if (sp.getTenSP().replaceAll("\\s", "").toLowerCase().equals(txt.getText().replaceAll("\\s", "").toLowerCase())) {
//                JOptionPane.showMessageDialog(null, mss);
//                txt.setText("");
//                txt.requestFocus();
//                return true;
//            }
//        }
//        for (DanhMuc dm : danhMucService.getAllDanhMuc()) {
//            if (dm.getTenDanhMuc().replaceAll("\\s", "").toLowerCase().equals(txt.getText().replaceAll("\\s", "").toLowerCase())) {
//                JOptionPane.showMessageDialog(null, mss);
//                return true;
//            }
//        }
//        return false;
//    }
//  



    public static Boolean checkIsInteger(JTextField txt, String mss) {
        try {
          int so=  Integer.parseInt(txt.getText());
            if (so < 0) {
                throw new NumberFormatException("Âm");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, mss);
            txt.setText("");
            txt.requestFocus();
            return true;
        }
        return false;
    }
    

    public static Boolean checkIsFloat(JTextField txt, String mss) {
        try {
            float so1=Float.parseFloat(txt.getText());
            if (so1<0) {
                throw new Exception();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, mss);
            txt.setText("");
            txt.requestFocus();
            return true;
        }
        return false;
    }

//    public static Boolean checkDescription(JTextField txt, String[] bannedWords, String mss) {
//        String description = txt.getText().trim();
//        
//        // Kiểm tra xem mô tả có chứa bất kỳ từ cấm nào không
//        for (String bannedWord : bannedWords) {
//            if (description.toLowerCase().contains(bannedWord.toLowerCase())) {
//                JOptionPane.showMessageDialog(null, mss);
//                txt.setText("");
//                txt.requestFocus();
//                return true;
//            }
//        }
//        // Kiểm tra ký tự đặc biệt nếu cần
//        if (description.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) {
//            JOptionPane.showMessageDialog(null, "Không được có ký tự đặc biệt");
//            txt.setText("");
//            txt.requestFocus();
//            return true;
//        }
//        return false;
//    }

    
    
    public static Boolean checkSize(JTextField txt, String mss) {
        if (Integer.parseInt(txt.getText()) < 36 || Integer.parseInt(txt.getText()) > 46) {
            JOptionPane.showMessageDialog(null, mss);
            txt.setText("");
            txt.requestFocus();
            return true;
        }
        return false;
    }
    
}

