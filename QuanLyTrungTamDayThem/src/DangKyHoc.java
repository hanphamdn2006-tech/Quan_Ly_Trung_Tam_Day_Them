
import java.util.Scanner;

abstract class DangKyHoc implements ILichHoc, IThuPhi {
    protected String lopHoc;
    protected double hocPhi;
    protected String ngayDangKy;
    protected HocVien hocVien;
    protected String monHoc;
    protected int siSo;
    protected Scanner sc = new Scanner(System.in);

    public DangKyHoc() {
        this.hocVien = new HocVien();
        this.siSo = 0; // Mac dinh si so la 0 khi moi tao lop
    }

    // --- HAM NAY CHI NHAP THONG TIN LOP ---
    public void Nhap() {
        System.out.println("\n--- TAO LOP HOC MOI (CHUA CO HOC VIEN) ---");
        System.out.print("Nhap ten lop: ");
        this.lopHoc = sc.nextLine();
        System.out.print("Nhap mon hoc: ");
        this.monHoc = sc.nextLine();
        System.out.print("Nhap ngay tao lop: ");
        this.ngayDangKy = sc.nextLine();
        
        // Khong nhap si so thu cong nua, si so tu tang khi dang ky
        System.out.print("Nhap hoc phi co ban: ");
        try { this.hocPhi = Double.parseDouble(sc.nextLine()); } catch (Exception e) { this.hocPhi=0; }
        
        // DA XOA PHAN this.hocVien.Nhap() O DAY
    }

    // --- HAM MOI: DUNG DE DANG KY HOC VIEN SAU ---
    public void nhapThongTinHocVien() {
        this.hocVien.Nhap();
        this.siSo++; // Tu dong tang si so len 1
        System.out.println(">> Da cap nhat thong tin hoc vien va tang si so len: " + this.siSo);
    }

    public void Xuat() {
        System.out.println("+ Lop: " + lopHoc + " | Mon: " + monHoc + " | Si so: " + siSo);
        System.out.println("+ Ngay Tao: " + ngayDangKy + " | Hoc phi goc: " + String.format("%,.0f", hocPhi));
        this.hocVien.Xuat();
    }

    public abstract double tinhHocPhi();
    public abstract String getLichHoc();
    public String getLopHoc() { return lopHoc; }
    public void setSiSo(int siSo) { this.siSo = siSo; }
}
