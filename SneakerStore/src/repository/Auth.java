
package repository;

import model.NhanVien;

public class Auth {
    
    public static NhanVien User = null; 
    
    public static void clear() {
        Auth.User = null;
    }

    public static boolean isLogin() {
        if(Auth.User == null) {
            return true;
        } else {
            return false;
        }
    }
    
    public static int isManager() {
        return  User.getChucVu();
    }
 
}
