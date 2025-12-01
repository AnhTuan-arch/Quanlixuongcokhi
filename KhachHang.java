import java.util.Scanner;

public class KhachHang {
    private String maKH;
    private String loaiKhachHang; // "TuNhan" hoặc "DoanhNghiep"
    private String soDienThoai;
    private String email;
    private String tenDuong;
    private String quanHuyen;
    private String thanhPho;
    private String hoTen;      
    private String tenCongTy; 

    public KhachHang() {}

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma KH: ");
        this.maKH = sc.nextLine();
        
        System.out.print("Loai khach hang (1.TuNhan / 2.DoanhNghiep): ");
        int choice = Integer.parseInt(sc.nextLine());
        if (choice == 1) {
            this.loaiKhachHang = "TuNhan";
            System.out.print("Nhap ho ten: ");
            this.hoTen = sc.nextLine();
        } else {
            this.loaiKhachHang = "DoanhNghiep";
            System.out.print("Nhap ten cong ty: ");
            this.tenCongTy = sc.nextLine();
        }

do {
            System.out.print("Nhap SĐT (10 hoặc 11 số): ");
            this.soDienThoai = sc.nextLine();
            if (soDienThoai.length() == 10 || soDienThoai.length() == 11) {
                break;
            }
            System.out.println(">>> LOI: SĐT phai co 10 hoac 11 so. Vui long nhap lai.");
        } while (true);

        // --- BẮT ĐẦU XÁC THỰC EMAIL ---
        do {
            System.out.print("Nhap Email (phai ket thuc bang @gmail.com): ");
            this.email = sc.nextLine();
            if (email.endsWith("@gmail.com")) {
                break;
            }
            System.out.println(">>> LOI: Email phai ket thuc bang @gmail.com. Vui long nhap lai.");
        } while (true);
        System.out.print("Nhap Ten duong: ");
        this.tenDuong = sc.nextLine();
        System.out.print("Nhap Xa: ");
        this.quanHuyen = sc.nextLine();
        System.out.print("Nhap Thanh pho: ");
        this.thanhPho = sc.nextLine();
    }

        public void xuat() {
        String tenHienThi = loaiKhachHang.equals("TuNhan") ? hoTen : tenCongTy;
        System.out.printf("   - KH: [%s] %s (%s) - SĐT: %s - Email: %s - ĐC: %s, %s\n", 
                          maKH, tenHienThi, loaiKhachHang, soDienThoai, email, quanHuyen, thanhPho);
    }
}