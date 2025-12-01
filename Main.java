import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QuanLyXuongImpl qlXuong = new QuanLyXuongImpl();
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== MENU QUAN LY XUONG ===");
            System.out.println("1. Tao don hang ban le");
            System.out.println("2. Tao don hang sua chua");
            System.out.println("3. Tao don hang che tao");
            System.out.println("4. Xem danh sach tat ca don hang");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            
            int chon = Integer.parseInt(sc.nextLine());
            
            if (chon == 0) break;
            
            switch (chon) {
                case 1:
                    DonHangBanLe dhbl = new DonHangBanLe();
                    dhbl.nhap(sc);
                    qlXuong.taoDonBanLe(dhbl);
                    break;
                case 2:
                    DonHangSuaChua dhsc = new DonHangSuaChua();
                    dhsc.nhap(sc);
                    qlXuong.taoDonSuaChua(dhsc);
                    break;
                case 3:
                    DonHangCheTao dhct = new DonHangCheTao();
                    dhct.nhap(sc);
                    qlXuong.taoDonCheTao(dhct);
                    break;
                case 4:
                    // Cần cập nhật hàm inDanhSachDonHang trong QuanLyXuongImpl để gọi hàm xuat()
                    qlXuong.inDanhSachDonHang(); 
                    break;
                default:
                    System.out.println("LUA CHON KHONG HOP LE!");
            }
        }
    }
}