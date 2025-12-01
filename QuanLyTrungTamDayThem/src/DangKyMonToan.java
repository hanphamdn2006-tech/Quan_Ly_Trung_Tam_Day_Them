import java.util.Scanner;

class DangKyMonToan extends DangKyHoc {
    private double phuThuTaiLieu;
    private Scanner sc = new Scanner(System.in);

    public DangKyMonToan() {
        super();
    }

    @Override
    public void Nhap() {
        super.Nhap();
        System.out.print("Nhap phu thu tai lieu: ");
        this.phuThuTaiLieu = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void Xuat() {
        super.Xuat();
        System.out.println("Phu thu tai lieu: " + phuThuTaiLieu);
        System.out.println("Tong hoc phi: " + tinhHocPhi());
        System.out.println("Lich hoc: " + getLichHoc());
    }

    @Override
    public double tinhHocPhi() {
        return this.hocPhi + this.phuThuTaiLieu;
    }

    @Override
    public String getLichHoc() {
        return "Thu 2 - Thu 4 - Thu 6 (Ca sang)";
    }
}