
package Interface;

import java.util.List;

public interface NhanVienInterface <NhanVien123> {
    
    void insert (NhanVien123 nhanvien);
    void update (NhanVien123 nhanvien, String index);
    void delete (int id);
    List<NhanVien123> findAll();
    NhanVien123 findById (String index);

}
