
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;


public class HocVien {
    private String maHocVien;
    private String hoTen;
    private String ngaySinh; // Dùng String cho đơn giản khi nhập liệu, thực tế có thể dùn
    private String diaChi;
    private String SDT;
    private String email;
    private Scanner sc = new Scanner(System.in);

    public HocVien() {
    }

    public void Nhap() {

        System.out.println("   >>> NHAP THONG TIN HOC VIEN <<<");
        System.out.print("   - Nhap ma hoc vien: ");
        this.maHocVien = sc.nextLine();
        System.out.print("   - Nhap ho ten: ");
        this.hoTen = sc.nextLine();

        while (true) {
            System.out.print("   - Nhap ngay sinh (dd/MM/yyyy): ");
            String inputDate = sc.nextLine();
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate birthDate = LocalDate.parse(inputDate, formatter);
                LocalDate today = LocalDate.now();
                
                if (birthDate.isAfter(today)) {
                    System.out.println("     >>> Loi: Ngay sinh tuong lai!");
                } else if (today.getYear() - birthDate.getYear() > 100) {
                     System.out.println("     >>> Loi: Nam sinh qua cu.");
                } else {
                    this.ngaySinh = inputDate; 
                    break;
                }
            } catch (DateTimeParseException e) {
                System.out.println("     >>> Loi: Sai dinh dang ngay (dd/MM/yyyy).");
            }
        }
        
        System.out.print("Nhap dia chi: ");
        this.diaChi = sc.nextLine();
        System.out.print("Nhap SDT: ");
        this.SDT = sc.nextLine();
        System.out.print("Nhap email: ");
        this.email = sc.nextLine();
    }

    public void Xuat() {
        System.out.println("Ma HV: " + maHocVien + ", Ten: " + hoTen + ", Ngay sinh: " + ngaySinh);
        System.out.println("Dia chi: " + diaChi + ", SDT: " + SDT + ", Email: " + email);
    }
}
    

