import java.util.ArrayList;
import java.util.List;

public class QuanLyXuongImpl implements IQuanLyXuong {
    // 1. Khai báo danh sách lưu trữ đơn hàng
    private List<DonHang> dsDonHang;

    // 2. Constructor để khởi tạo danh sách
    public QuanLyXuongImpl() {
        this.dsDonHang = new ArrayList<>();
    }

    // 3. Triển khai các phương thức từ Interface IQuanLyXuong
    @Override
    public void taoDonBanLe(DonHangBanLe donHang) {
        dsDonHang.add(donHang);
        System.out.println("-> Da them don hang ban le thanh cong!");
    }

    @Override
    public void taoDonSuaChua(DonHangSuaChua donHang) {
        dsDonHang.add(donHang);
        System.out.println("-> Da them don hang sua chua thanh cong!");
    }

    @Override
    public void taoDonCheTao(DonHangCheTao donHang) {
        dsDonHang.add(donHang);
        System.out.println("-> Da them don hang che tao thanh cong!");
    }

    // 4. Phương thức xuất danh sách (Bạn đã viết phần này, nhưng cần đặt nó trong class)
    public void inDanhSachDonHang() {
        if (dsDonHang.isEmpty()) {
            System.out.println("Danh sach don hang dang trong!");
            return;
        }
        
        System.out.println("\n=== DANH SACH CHI TIET DON HANG ===");
        for (DonHang dh : dsDonHang) {
            dh.xuat(); // Gọi đa hình: tự động chạy hàm xuat() của lớp con tương ứng
        }
    }
}