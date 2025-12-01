import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class QuanLyDKHTImpl implements IQuanLyDKHT, IReadWrite {
    private List<DangKyHoc> danhSachDky;
    public QuanLyDKHTImpl() {
        this.danhSachDky = new ArrayList<>();
    }
// --- Implement IQuanLyDKHT ---
    @Override
    public void themLop(DangKyHoc dky) {
        danhSachDky.add(dky);
        System.out.println("Da them lop hoc thanh cong.");
    }

    @Override
    public void capNhatSiSo(String lopHoc, int siSoMoi) {
        DangKyHoc dk = timLop(lopHoc);
        if (dk != null) {
            dk.setSiSo(siSoMoi);
            System.out.println("Da cap nhat si so cho lop " + lopHoc);
        } else {
            System.out.println("Khong tim thay lop hoc de cap nhat.");
        }
    }
    @Override
    public DangKyHoc timLop(String lopHoc) {
        for (DangKyHoc dk : danhSachDky) {
            if (dk.getLopHoc().equalsIgnoreCase(lopHoc)) {
                return dk;
            }
        }
        return null;
    }

    @Override
    public boolean xoaLop(String lopHoc) {
        DangKyHoc dk = timLop(lopHoc);
        if (dk != null) {
            danhSachDky.remove(dk);
                return true;
        }
        return false;
    }

    // --- CHUC NANG MOI 2: SAP XEP DANH SACH (Theo ten lop A-Z) ---
    @Override
    public void sapXepDanhSach() {
        if (danhSachDky.isEmpty()) {
            System.out.println(">> Danh sach trong, khong the sap xep.");
            return;
        }
        // Su dung Comparator de sap xep
        Collections.sort(danhSachDky, new Comparator<DangKyHoc>() {
            @Override
            public int compare(DangKyHoc o1, DangKyHoc o2) {
                return o1.getLopHoc().compareToIgnoreCase(o2.getLopHoc());
            }
        });
        System.out.println(">> Da SAP XEP danh sach theo ten lop (A-Z)!");
    }

    @Override
    public void hienThiDanhSach() {
        if (danhSachDky.isEmpty()) {
            System.out.println("\n(Danh sach trong)");
            return;
        }
        System.out.println("\n========================================");
        System.out.println("       DANH SACH DANG KY HOC THEM       ");
        System.out.println("========================================");
        for (DangKyHoc dk : danhSachDky) {
            dk.Xuat();
            System.out.println("----------------------------------------");
        }
    }

    @Override
    public boolean dangKyHocVien(String lopHoc) {
        DangKyHoc dk = timLop(lopHoc);
        if (dk != null) {
            System.out.println(">> Da tim thay lop: " + dk.getLopHoc());
            // Goi ham nhap rieng cho hoc vien
            dk.nhapThongTinHocVien();
            return true;
        } else {
            System.out.println(">> Khong tim thay lop co ten: " + lopHoc);
            return false;
        }
    }

    @Override public void ReadData() {}
    @Override public void WriteData() {}
}












