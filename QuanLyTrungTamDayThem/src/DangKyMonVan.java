import java.util.Scanner;

class DangKyMonVan extends DangKyHoc {
    private double phuThuLuyenChuyen;
    private Scanner sc = new Scanner(System.in);

    public DangKyMonVan() {
        super();
    }

    @Override
    public void Nhap() {
        super.Nhap();
        System.out.print("Nhap phu thu luyen chuyen: ");
        this.phuThuLuyenChuyen = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void Xuat() {
        super.Xuat();
        System.out.println("Phu thu luyen chuyen: " + phuThuLuyenChuyen);
        System.out.println("Tong hoc phi: " + tinhHocPhi());
        System.out.println("Lich hoc: " + getLichHoc());
    }

    @Override
    public double tinhHocPhi() {
        return this.hocPhi + this.phuThuLuyenChuyen;
    }

    @Override
    public String getLichHoc() {
        return "Thu 3 - Thu 5 (Ca chieu)";
    }
}