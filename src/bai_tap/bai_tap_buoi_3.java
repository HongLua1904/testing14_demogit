package bai_tap;

import java.util.Scanner;

public class bai_tap_buoi_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Cho phép người dùng nhập chi tiêu cá nhân trong 7 ngày
        //Output: tổng chi tiêu và trung bình chi tiêu mỗi ngày; chi tiêu cao nhất và thấp nhất
//        float[] mangSo = new float[7];
//        double tongChiTieu = 0;
//        float max = 0;
//        float min = 0;
//        for (int i = 0; i < 7; i++) {
//            System.out.print("Nhập chi tiêu ngày " + (i+1) + ": ");
//            mangSo[i] = sc.nextFloat();
//            tongChiTieu += mangSo[i];
//            if (i == 0) {
//                max = mangSo[i];
//                min = mangSo[i];
//            } else {
//                // Từ ngày thứ 2 trở đi mới bắt đầu so sánh
//                if (mangSo[i] > max) max = mangSo[i];
//                if (mangSo[i] < min) min = mangSo[i];
//            }
//
//        }
        //Sửa bài
//        for(float chi:mangSo){
//            if(chi > max){
//                max = chi;
//            }
//            if(chi < min){
//                min = chi;
//            }
//        }
        //--------------------
//        System.out.println("Tổng: " + tongChiTieu);
//        System.out.println("Trung bình: " + (tongChiTieu/7));
//        System.out.println("Số lớn nhất: " + max);
//        System.out.println("Số nhỏ nhất: " + min);
//        System.out.printf("Tổng: %,.0f", tongChiTieu);
//        System.out.printf("%nTrung bình: %.2f", (tongChiTieu/7));
//        System.out.printf("%nSố lớn nhất: %.0f ", max);
//        System.out.printf("%nSố nhỏ nhất: %.0f", min);

//========================================================================================
        //BT2: Nguời dùng nhập điểm 5 môn học
        //Output: trung bình ;cao nhất và thấp nhất và tổng số đểm số >= 5.0
//Khai báo
        float[] mangDiem = new float[5];
        double tongDiem = 0;
        float diemCaoNhat = 0;
        float diemThapNhat = 0;
        int diemLonHon5 = 0;

//Nhập điểm, tính tổng, tìm giá trị lớn nhất, nhỏ nhất, tìm tổng môn lớn hơn 5.0
        for (int i = 0; i < 5; i++) {
            System.out.print("Nhập điểm môn học thứ " + (i + 1) + ": ");
            mangDiem[i] = sc.nextFloat();
            tongDiem += mangDiem[i];

            if(mangDiem[i] >= 5.0){
            diemLonHon5 += 1;
            }

            if (i == 0) {
                //gắn điểm cao nhất, thấp nhất cho phần tử đầu tiên
                diemCaoNhat = mangDiem[i];
                diemThapNhat = mangDiem[i];
            } else {
                // Từ ngày thứ 2 trở đi mới bắt đầu so sánh
                if (mangDiem[i] > diemCaoNhat) diemCaoNhat = mangDiem[i];
                if (mangDiem[i] < diemThapNhat) diemThapNhat = mangDiem[i];
            }

        }
//In kết quả
        System.out.println("Trung bình: " + (tongDiem / 5));
        System.out.println("Số lớn nhất: " + diemCaoNhat);
        System.out.println("Số nhỏ nhất: " + diemThapNhat);
        System.out.println("Tổng số môn lớn hơn 5.0 là: " + diemLonHon5);

//========================================================================================
        //BT3: Nhập thông tin nhân viên, số giờ làm mỗi ngày trong 1 tuần
        //Output: tổng h làm; trung bình ; Số ngày làm việc có số giờ làm >= 8h

//Khai báo
        float[] mangGioLamViec = new float[7];
        double tongGioLam = 0;

//Nhập số ngày và tính tổng
        for (int i = 0; i < 7; i++) {
            System.out.print("Nhập số giờ làm ngày thứ " + (i + 1) + ": ");
            mangGioLamViec[i] = sc.nextFloat();
            tongGioLam += mangGioLamViec[i];

        }

// Tính tổng số ngày làm việc >= 8h
        int soNgayLonHonBang8 = 0;
        for (int i = 0; i < 7; i++) {
            if (mangGioLamViec[i] >= 8.0) {
                soNgayLonHonBang8 += 1;

            }
        }
//In kết quả
        System.out.println("Tổng giò làm: " + tongGioLam);
        System.out.println("Trung bình: " + (tongGioLam / 7));
        System.out.println("Số ngày làm việc lớn hơn hoặc bằng 8h là: " + soNgayLonHonBang8);

        //Đây là dòng code mới - git test
    }
}
