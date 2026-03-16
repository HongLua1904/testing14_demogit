package bai_tap;

import java.sql.SQLOutput;
import java.util.Scanner;

public class bai_tap_buoi_2a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        Xếp loại hs dựa trên đtb
//        đtb < 5.0: hs yếu
//        5.0 <= dtb < 7.0: tb
//        7.0 <= dtb < 8.5: khá
//        8.5 <= dtb <=10: giỏi
//        System.out.println("Nhập họ và tên: ");
//        String hoTen = sc.nextLine();
//        System.out.println("Nhập điểm toán: ");
//        double diemToan = sc.nextDouble();
//        System.out.println("Nhập điểm ly: ");
//        double diemLy = sc.nextDouble();
//        System.out.println("Nhập điểm hóa: ");
//        double diemHoa = sc.nextDouble();
//        double dtb = (diemToan + diemLy + diemHoa)/3;
//        String xepLoai = "";
//        if (dtb < 5.0){
//            xepLoai = "Yếu";
//        } else if (dtb >= 5.0 && dtb < 7.0){
//            xepLoai = "Trung binh";
//        } else if (dtb >= 7.0 && dtb < 8.5){
//            xepLoai = "Kha";
//        } else if (dtb >= 8.5 && dtb <= 10){
//            xepLoai = "Gioi";
//        } else {
//            System.out.println("Điểm không hợp lệ - vui lòng nhập lại");
//        }
//        System.out.println("Học sinh " + hoTen + " học lực: " + xepLoai);


        //bài tập 2: Tính tiền điện với điều kiện với số điện tiêu thụ <= 50 thì tính 1000d/kw
        // <= 100 thì tính 1200d/kw
        //nếu >100 thì giá điện là 1500 d/kw
        System.out.println("Nhập số điện tiêu thụ (kW): ");
        float soKW = sc.nextFloat();

        double tienDien = 0;

        if (soKW <= 50){
            tienDien = soKW * 1000;
        } else if (soKW <=100) {
            tienDien = soKW * 1200;
        } else if (soKW >100){
            tienDien = soKW *1500;
        } else {
            System.out.println("Số điện tiêu thụ k hợp lệ - vui lòng nhập lại");
        }
        System.out.println("Tiền điện: " + tienDien + "đ");
        // bài tập 3: Bài tập tính tiền taxi
        // km đầu tiên là 20000đ,
        //  km tiếp theo 2-5km: 15000đ/km
        // km tiếp theo 6 - 10km là 12000/km
        // km tiếp theo > 10km là 10000đ/km
        System.out.println("Nhập số km: ");
        float soKilomet = sc.nextFloat();
        double tienTaxi = 0;
        if (soKilomet > 10){
            tienTaxi = 20000 + 15000*4 + 12000*5+ (soKilomet - 10)*10000;
        } else if (soKilomet >= 6) {
            tienTaxi = 20000 + 15000*4 + (soKilomet - 5)*12000;
        } else if (soKilomet >= 2) {
            tienTaxi = 20000 + (soKilomet - 1)*15000;
        } else {
            tienTaxi = 20000;
        }
        System.out.println("Tiền taxi: " + tienTaxi + "đ.");
        //Sửa bài
//        if (soKilomet <=1){
//            tienTaxi = 20000;
//        } else if (soKilomet > 1 && soKilomet <= 5) {
//            tienTaxi = 20000 + (soKilomet - 1)*15000;
//
//        } else if (soKilomet > 5 && soKilomet <= 10) {
//            tienTaxi = 20000 + 15000*4 + (soKilomet - 5)*12000;
//        } else if (soKilomet > 10){
//            tienTaxi = 20000 + 15000*4 + 12000*5+ (soKilomet - 10)*10000;
//        }
//        System.out.println("Tiền taxi: " + tienTaxi + "đ.");
    }
    // switch case statement


//    =========================================================

}
