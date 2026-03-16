package bai_tap;

import java.util.Scanner;

public class bai_tap_buoi_3_lamthu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        Mô tả: Viết một chương trình Java để tìm giá trị lớn nhất trong một mảng các số nguyên (mảng được
//                nhập từ người dùng).
//                Yêu cầu:
//        1.Nhập kích thước và các phần tử của mảng từ người dùng.
//        2.Sử dụng vòng lặp for để tìm giá trị lớn nhất trong mảng.
        System.out.println("Nhập kích thước mảng: ");
        int doDaiMang = sc.nextInt();
        int[] mangSoNguyen = new int[doDaiMang];
        for (int i = 0; i < doDaiMang; i++) {
            System.out.print("Nhập số nguyên thứ " + (i+1) + ": ");
            mangSoNguyen[i] = sc.nextInt();
        }
        //so sanh
   //     int soLonNhat = mangSoNguyen[0];
//        for (int i = 1; i < doDaiMang ; i++) {
//            if (soLonNhat < mangSoNguyen[i]){
//                soLonNhat = mangSoNguyen[i];
//            }
//        }
//        int soLonNhat = mangSoNguyen[doDaiMang-1];
//        doDaiMang--;
//        while (doDaiMang > 0){
//                if (soLonNhat < mangSoNguyen[doDaiMang-1]){
//                    soLonNhat = mangSoNguyen[doDaiMang-1];
//                }
//            doDaiMang--;
//        }
//        System.out.println("Số lớn nhất là: " + soLonNhat);

        int soLonNhat = mangSoNguyen[doDaiMang-1];

        do{
            doDaiMang--;
            if (soLonNhat < mangSoNguyen[doDaiMang]){
                soLonNhat = mangSoNguyen[doDaiMang];
            }
        }while (doDaiMang > 0);

        System.out.println("Số lớn nhất là: " + soLonNhat);

        //
//        System.out.println("Nhập chuỗi: ");
//        String chuoi = sc.nextLine();
//        int doDai = chuoi.length();
//        System.out.println("Độ dài: " + doDai);
//        for (int i = doDai - 1; i >= 0 ; i--) {
//            System.out.print(chuoi.charAt(i));
//        }
    }
}
