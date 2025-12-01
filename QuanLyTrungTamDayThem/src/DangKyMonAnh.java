import java.util.Scanner;

class DangKyMonAnh extends DangKyHoc {
    private double giaotrinhnuocngoai;
    private Scanner sc = new Scanner(System.in);

    public DangKyMonAnh() {
        super();
    }

    @Override
    public void Nhap() {
        super.Nhap();
        System.out.print("Nhap phi giao trinh nuoc ngoai: ");
        this.giaotrinhnuocngoai = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void Xuat() {
        super.Xuat();
        System.out.println("Giao trinh nuoc ngoai: " + giaotrinhnuocngoai);
        System.out.println("Tong hoc phi: " + tinhHocPhi());
        System.out.println("Lich hoc: " + getLichHoc());
    }

    @Override
    public double tinhHocPhi() {
        return this.hocPhi + this.giaotrinhnuocngoai;
    }

    @Override
    public String getLichHoc() {
        return "Thu 7 - Chu Nhat (Ca toi)";
    }
}