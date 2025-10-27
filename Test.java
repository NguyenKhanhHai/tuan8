import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        IQuanLySach quanLy = new QuanLySachImpl();

        while (true) {
            System.out.println("\n===== MENU QUẢN LÝ SÁCH =====");
            System.out.println("1. Thêm sách giáo trình");
            System.out.println("2. Thêm sách tiểu thuyết");
            System.out.println("3. Hiển thị danh sách");
            System.out.println("4. Tìm kiếm sách theo mã");
            System.out.println("5. Xóa sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int chon = Integer.parseInt(sc.nextLine());

            if (chon == 0) {
                System.out.println("📘 Kết thúc chương trình!");
                break;
            }

            switch (chon) {
                case 1:
                    System.out.print("Mã sách: ");
                    String maGT = sc.nextLine();
                    System.out.print("Tiêu đề: ");
                    String tieuDeGT = sc.nextLine();
                    System.out.print("Tác giả: ");
                    String tacGiaGT = sc.nextLine();
                    System.out.print("Năm xuất bản: ");
                    int namGT = Integer.parseInt(sc.nextLine());
                    System.out.print("Số lượng: ");
                    int soLuongGT = Integer.parseInt(sc.nextLine());
                    System.out.print("Giá cơ bản: ");
                    double giaGT = Double.parseDouble(sc.nextLine());
                    System.out.print("Môn học: ");
                    String mon = sc.nextLine();
                    System.out.print("Cấp độ: ");
                    String cap = sc.nextLine();

                    SachGiaoTrinh gt = new SachGiaoTrinh(maGT, tieuDeGT, tacGiaGT, namGT, soLuongGT, giaGT, mon, cap);
                    quanLy.themSach(gt);
                    break;

                case 2:
                    System.out.print("Mã sách: ");
                    String maTT = sc.nextLine();
                    System.out.print("Tiêu đề: ");
                    String tieuDeTT = sc.nextLine();
                    System.out.print("Tác giả: ");
                    String tacGiaTT = sc.nextLine();
                    System.out.print("Năm xuất bản: ");
                    int namTT = Integer.parseInt(sc.nextLine());
                    System.out.print("Số lượng: ");
                    int soLuongTT = Integer.parseInt(sc.nextLine());
                    System.out.print("Giá cơ bản: ");
                    double giaTT = Double.parseDouble(sc.nextLine());
                    System.out.print("Thể loại: ");
                    String theLoai = sc.nextLine();
                    System.out.print("Là sách series (true/false): ");
                    boolean series = Boolean.parseBoolean(sc.nextLine());

                    SachTieuThuyet tt = new SachTieuThuyet(maTT, tieuDeTT, tacGiaTT, namTT, soLuongTT, giaTT, theLoai, series);
                    quanLy.themSach(tt);
                    break;

                case 3:
                    quanLy.hienThiDanhSach();
                    break;

                case 4:
                    System.out.print("Nhập mã sách cần tìm: ");
                    String maTim = sc.nextLine();
                    Sach sachTim = quanLy.timKiemSach(maTim);
                    if (sachTim != null) System.out.println(sachTim);
                    else System.out.println("⚠️ Không tìm thấy sách!");
                    break;

                case 5:
                    System.out.print("Nhập mã sách cần xóa: ");
                    String maXoa = sc.nextLine();
                    quanLy.xoaSach(maXoa);
                    break;

                default:
                    System.out.println(" Lựa chọn không hợp lệ!");
            }
        }

        sc.close();
    }
}

