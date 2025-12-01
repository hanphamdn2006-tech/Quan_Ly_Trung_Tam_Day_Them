import java.util.Scanner;

public class Main {

    private static QuanLyDKHTImpl quanLy = new QuanLyDKHTImpl();
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Menu();
    }

    public static void Menu() {
        while (true) {
            System.out.println("\n======== MENU QUAN LY ========");
            System.out.println("1. Tao lop moi (CHI NHAP THONG TIN LOP)");
            System.out.println("2. Dang ky hoc vien vao lop (NHAP THONG TIN HV)");
            System.out.println("3. Tim kiem lop hoc");
            System.out.println("4. Hien thi danh sach");
            System.out.println("5. Cap nhat si so");
            System.out.println("6. Xoa lop hoc");
            System.out.println("7. Sap xep danh sach (A-Z)");
            System.out.println("0. Thoat");
            System.out.print(">> Chon chuc nang: ");

            int chon = -1;
            try { chon = Integer.parseInt(sc.nextLine()); } catch (Exception e) {}

            switch (chon) {
                case 1:
                    System.out.println("   [1] Toan | [2] Van | [3] Anh");
                    System.out.print("   >> Chon mon (1-3): ");
                    int loai = 0;
                    try { loai = Integer.parseInt(sc.nextLine()); } catch (Exception e) {}
                    
                    DangKyHoc dk = null;
                    if (loai == 1) dk = new DangKyMonToan();
                    else if (loai == 2) dk = new DangKyMonVan();
                    else if (loai == 3) dk = new DangKyMonAnh();
                    
                    if (dk != null) {
                        dk.Nhap(); // Chi nhap thong tin lop
                        quanLy.themLop(dk);
                    } else System.out.println("   >> Sai loai lop!");
                    break;
                
                case 2:
                    System.out.print("Nhap ten lop muon dang ky hoc vien: ");
                    String tenLopDK = sc.nextLine();
                    boolean kqDK = quanLy.dangKyHocVien(tenLopDK);
                    if (!kqDK) System.out.println(">> Vui long tao lop truoc khi dang ky!");
                    break;

                case 3:
                    System.out.print("Nhap ten lop can tim: ");
                    DangKyHoc kq = quanLy.timLop(sc.nextLine());
                    if (kq != null) {
                        System.out.println("\n>> KET QUA TIM KIEM:");
                        kq.Xuat();
                    } else System.out.println(">> Khong tim thay!");
                    break;

                case 4:
                    quanLy.hienThiDanhSach();
                    break;

                case 5:
                    System.out.print("Nhap ten lop: ");
                    String tenUp = sc.nextLine();
                    System.out.print("Nhap si so moi: ");
                    try {
                        int siSo = Integer.parseInt(sc.nextLine());
                        quanLy.capNhatSiSo(tenUp, siSo);
                    } catch (Exception e) { System.out.println("Loi nhap so!"); }
                    break;
                
                case 6:
                    System.out.print("Nhap ten lop muon XOA: ");
                    String tenXoa = sc.nextLine();
                    System.out.print("Ban co chac chan? (y/n): ");
                    if (sc.nextLine().equalsIgnoreCase("y")) {
                        boolean isDeleted = quanLy.xoaLop(tenXoa);
                        if (isDeleted) System.out.println(">> Thanh cong: Da xoa lop " + tenXoa);
                        else System.out.println(">> That bai: Khong tim thay lop " + tenXoa);
                    } else System.out.println(">> Da huy.");
                    break;

                case 7:
                    quanLy.sapXepDanhSach();
                    quanLy.hienThiDanhSach();
                    break;

                case 0:
                    System.out.println("Ket thuc.");
                    return;

                default:
                    System.out.println("Chon sai!");
            }
        }
    }
}
