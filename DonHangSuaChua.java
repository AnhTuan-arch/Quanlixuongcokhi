import java.util.Scanner;
public class DonHangSuaChua extends DonHang {
    private String moTaSuCo;
    private double phiDichVu;
    private String danhSachVatTuTieuHao;
    private NhanVien thoSuaChua;

    public DonHangSuaChua() {
        super();
        this.thoSuaChua = new NhanVien();
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.println("--- Nhap chi tiet don sua chua ---");
        System.out.print("Mo ta su co: ");
        this.moTaSuCo = sc.nextLine();
        System.out.print("Phi dich vu: ");
        this.phiDichVu = Double.parseDouble(sc.nextLine());
        System.out.print("Danh sach vat tu tieu hao: ");
        this.danhSachVatTuTieuHao = sc.nextLine();
        
        System.out.println("--- Nhap thong tin tho sua chua ---");
        this.thoSuaChua.nhap(sc);
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("LOAI: Don hang sua chua");
        System.out.printf("Su co: %s | Vat tu: %s\n", moTaSuCo, danhSachVatTuTieuHao);
        thoSuaChua.xuat();
        System.out.printf("=> TONG CHI PHI: %.2f VND\n", tinhTongChiPhi());
    }

    @Override
    public double tinhTongChiPhi() { return phiDichVu; }
    @Override
    public String layLoaiDonHang() { return "Sua Chua"; }
}