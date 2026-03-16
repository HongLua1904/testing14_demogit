package bai_tap;

import java.util.Scanner;

public class bai_tap_buoi_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//    bài 1: tính điểm trung bình của hs, cho phép nhập họ ten, diem toan, ly hoa.
//    Sau đó in ra thông tin của hs đó
        System.out.println("Nhập họ và tên học sinh: ");
        String hoTenHS = sc.nextLine();
        System.out.println("Nhập điểm toán, lý, hóa: ");
        float diemToan = sc.nextFloat();
        float diemLy = sc.nextFloat();
        float diemHoa = sc.nextFloat();
        System.out.println("Học sinh " + hoTenHS + " với điểm toán là " + diemToan +
                ", điểm lý là "+ diemLy + ", điểm hóa là " + diemHoa + ".");
        System.out.printf("Vậy điểm tb là: %.2f", (diemHoa + diemLy + diemToan)/3);
        System.out.println();



//    Bài 2: tính lương nhân viên, cho phép nhập học tên, lương cơ bản, số ngày làm việc.
//    Sau đó in thông tin nhân viên
        sc.nextLine();
        System.out.println("Nhập họ và tên nhân viên: ");
        String hoTenNV = sc.nextLine();
        System.out.println("Nhập lương cơ bản: ");
        int luongCoBan = sc.nextInt();
        System.out.println("Nhập số ngày làm việc: ");
        int soNgayLamViec = sc.nextInt();
        System.out.println("Nhân viên " + hoTenNV + " với lương cơ bản là " + luongCoBan +
                ", số ngày làm việc là "+ soNgayLamViec + ". Tổng lương là " + luongCoBan*soNgayLamViec);
    }


}
