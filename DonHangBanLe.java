import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class DonHangBanLe extends DonHang {
    private Map<String, Integer> danhSachMatHang;
    private NhanVien nhanVienBanHang;
    private double phiVanChuyen;
    private String phuongThucVanChuyen;

    public DonHangBanLe() {
        super();
        this.danhSachMatHang = new HashMap<>();
        this.nhanVienBanHang = new NhanVien();
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc); // Nhập thông tin chung
        
System.out.println("--- Nhap chi tiet don ban le ---");
        
        // --- LOGIC CHỌN PHƯƠNG THỨC VẬN CHUYỂN VÀ TỰ ĐỘNG TÍNH PHÍ ---
        do {
            System.out.println("Chon phuong thuc van chuyen:");
            System.out.println("  1. Nhanh (50,000 VND)");
            System.out.println("  2. Tiet kiem (25,000 VND)");
            System.out.print("Lua chon (1 hoac 2): ");
            String choice = sc.nextLine().trim();
            
            if (choice.equals("1")) {
                this.phuongThucVanChuyen = "Nhanh";
                this.phiVanChuyen = 50000.0;
                break;
            } else if (choice.equals("2")) {
                this.phuongThucVanChuyen = "Tiet kiem";
                this.phiVanChuyen = 25000.0;
                break;
            }
            System.out.println(">>> LOI: Phuong thuc van chuyen khong hop le. Vui long chon 1 hoac 2.");
        } while (true);
        System.out.println("--- Nhap thong tin nhan vien ban hang ---");
        this.nhanVienBanHang.nhap(sc);

        // Nhập danh sách mặt hàng
        System.out.print("Nhap so luong loai mat hang: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.print("Ten hang thu" + (i+1) + ": ");
            String tenHang = sc.nextLine();
            System.out.print("So luong: ");
            int sl = Integer.parseInt(sc.nextLine());
            danhSachMatHang.put(tenHang, sl);
        }
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("LOAI: Don Hang Ban Le");
        System.out.printf("Phi VC: %.2f | Phuong thuc: %s\n", phiVanChuyen, phuongThucVanChuyen);
        nhanVienBanHang.xuat();
        System.out.println("Chi tiet hang hoa: " + danhSachMatHang);
        System.out.printf("=> TONG CHI PHI: %.2f VND\n", tinhTongChiPhi());
    }

    @Override
    public double tinhTongChiPhi() {
        return 100000 + phiVanChuyen; // Logic giả định
    }

    @Override
    public String layLoaiDonHang() { return "Ban Le"; }
}