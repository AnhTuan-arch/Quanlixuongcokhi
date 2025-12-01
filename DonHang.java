import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public abstract class DonHang {
    protected String maDonHang;
    protected Date ngayTao;
    protected KhachHang khachHang;

    public DonHang() {
        this.khachHang = new KhachHang(); // Khởi tạo sẵn đối tượng khách hàng
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma don hang: ");
        this.maDonHang = sc.nextLine();
        this.ngayTao = new Date(); // Mặc định lấy ngày hiện tại
        
        System.out.println("--- Nhap thong tin khach hang ---");
        this.khachHang.nhap(sc);
    }

    public void xuat() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("--------------------------------------------------");
        System.out.printf("MA DON: %s | NGAY: %s | TRANG THAI: %s\n", 
                          maDonHang, sdf.format(ngayTao) );
        khachHang.xuat();
    }

    public abstract double tinhTongChiPhi();
    public abstract String layLoaiDonHang();
}