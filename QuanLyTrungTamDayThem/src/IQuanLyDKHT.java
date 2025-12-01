public interface IQuanLyDKHT {
    void capNhatSiSo(String lopHoc, int siSo);
    void themLop(DangKyHoc dky);
    DangKyHoc timLop(String lopHoc);
    void hienThiDanhSach();
    boolean xoaLop(String lopHoc); 
    void sapXepDanhSach();
    boolean dangKyHocVien(String lopHoc);
}
