package bai_tap;

import java.util.Scanner;

public class bai_tap_buoi_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Bài tập: kiểm tra sv cs qua môn học không
        // điều kiẹn là dtb >= 5.0 v không được nghỉ quá 3 buổi

        System.out.println("Nhập điểm trung bình: ");
        double dtb = sc.nextDouble();
        System.out.println("Số buổi nghỉ: ");
        int soBuoiNghi = sc.nextInt();

        Boolean isQuaMon = dtb >= 5.0 && soBuoiNghi <= 3;
        System.out.println("Kết quả sv có qua môn hay không: " + isQuaMon);

        //=================================================================
        //Bài tập 2: kiểm tra xem KH có được giảm giá hay không
        //Điều kiện: là sv hoặc tổng giá trị đơn  >= 50000
        System.out.println("Có phải sinh viên không? (true/false)");
        Boolean isSinhVien = sc.nextBoolean();
        System.out.println("Nhập tổng giá trị đơn hàng: ");
        double giaTriDonHang =  sc.nextDouble();
        Boolean isLonHon500 = giaTriDonHang >= 500000;
        // Hoặc xài Boolean isGiamGia = isSinhVien || giaTriDonHang >= 500000 sau đó in ra isGiamGia
        System.out.println("Khách hàng có được giảm giá không? - " + (isSinhVien || isLonHon500));

        //=================================================================
        if (isQuaMon){
            //logicA
            System.out.println("Sv đã qua môn");
        }
        else {
            System.out.println("sv chưa qua môn");
        }

    }


}
