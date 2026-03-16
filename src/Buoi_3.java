import java.util.Arrays;
import java.util.Scanner;

public class Buoi_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int soA=10;
       int soB= 20;
       //array: mảng là một cấu trúc dùng để lưu trữ nhiều giá trị cùng kiểu dữ liệu và cùng mục đích sd
        //khai báo biến: kiểu dữ liệu tên biến = giá trị
        //khai báo mảng: kiểu dữ liệu [] tên mảng = new kiểu dữ liệu [kích thức mảng];
        int[] mangSo = new int[5];
        //Vị trí của phần tử bên trong mảng gọi là index
        mangSo[0] = 1;
        mangSo[2] = 6;
        mangSo[3] = 7;
        mangSo[4] = 9;
        System.out.println("Gtri của phần tử có index 0: " + mangSo[4]);
        System.out.println("Gtri của mảng: " + Arrays.toString(mangSo));

        //Khai báo mảng: kiểu dữ liệu [] tenMang = {gtri 1, gtri2,..};

        String[] mangTen = {"Trịnh thành An", "Khôi", "Hùng"};
        mangTen[0] = "Nguyễn Bảo Giang";
        System.out.println("Gía trị phần tử có index 0 là:" + mangTen[0]);
        System.out.println("Gía trị phần tử của mảng: " + mangTen.length);

        //for.. each
        //cú pháp: for (kieu du lieu tên biến: tênMang){logic sử dụng tênBiên}
        for(String ten: mangTen){
            System.out.println("Tên học sinh: " + ten);
        }
// Ép kiểu ngầm định: tự động chuyển đổi kiểu dữ liệu nhỏ hơn sang lớn hơn
        //kiểu dữ liệu là số byte < short <int < float < double
        byte so1 = 10;
        int so2 = so1;// ép kiểu ngầm định từ byte sang int
        System.out.println("Gía trị của so2: " + so2);

        // Ép kiểu tường minh: tự động chuyển đổi kiểu dữ lệu lớn hơn sang nhỏ hơn (cùng một loại dữ liệu)
        //Cú pháp: <kiểu dữ liệu cần chuyển> tenBien = (kiểu dữ liệu cần chuyển) giá trị cần chuyển
        double so3 = 3.14;
        int so4 = (int) so3;
        System.out.println("giá trị của số 4: " + so4);
        //ép kiểu sang chuỗi và ngược lại
        int so5 = 100;
        String str5 = Integer.toString(so5);//ép từ số sang chuỗi (*)
        String str5_1 = String.valueOf(so5); //cách khác để ép số sang chuỗi
        String str6 = "200";
        int so6 = Integer.parseInt(str6);
        // cú pháp: kiểu dữ liệu cần chuyển .parseKiểu dữ liệu cần chuyển (giá trị cần chuyển)
    }
}
