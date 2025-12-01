import java.util.Scanner;
public class DonHangCheTao extends DonHang {
    private String tenSanPham;
    private String banVeKyThuat;
    private String moTaNguyenVatLieu;
    private String moTaQuyTrinh;

    public DonHangCheTao() { super(); }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.println("--- Nhap chi tiet don che tao ---");
        System.out.print("Ten san pham: ");
        this.tenSanPham = sc.nextLine();
        System.out.print("Mo ta ban ve: ");
        this.banVeKyThuat = sc.nextLine();
        System.out.print("Mo ta nguyen vat lieu: ");
        this.moTaNguyenVatLieu = sc.nextLine();
        System.out.print("Mo ta quy trinh: ");
        this.moTaQuyTrinh = sc.nextLine();
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("LOAI: Don hang che tao");
        System.out.printf("SP: %s | Ban ve: %s\n", tenSanPham, banVeKyThuat);
        System.out.printf("NVL: %s | Quy trinh: %s\n", moTaNguyenVatLieu, moTaQuyTrinh);
        System.out.printf("=> TONG CHI PHI: %.2f VND\n", tinhTongChiPhi());
    }

    @Override
    public double tinhTongChiPhi() { return 5000000.0; } // Giá trị mẫu
    @Override
    public String layLoaiDonHang() { return "Che Tao"; }
}