import java.util.Scanner;

public class NhanVien {
    private String maNV;
    private String ten;
    private String chuyenMon;

    public NhanVien() {} // Constructor mặc định cần thiết khi khởi tạo trước khi nhập

    public NhanVien(String maNV, String ten, String chuyenMon) {
        this.maNV = maNV;
        this.ten = ten;
        this.chuyenMon = chuyenMon;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma NV: ");
        this.maNV = sc.nextLine();
        System.out.print("Nhap ten NV: ");
        this.ten = sc.nextLine();
    }

    public void xuat() {
        System.out.printf("   - NV: [%s] %s - Chuyên mon: %s\n", maNV, ten, chuyenMon);
    }
    
    // Getters/Setters giữ nguyên...
}