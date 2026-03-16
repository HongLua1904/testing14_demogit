import java.util.Scanner;
public class Buoi_1 {
    //comment -ctrl + /
    //snippet code: gõ nhanh
    //main + Enter (hoặc dùng Tab)

    public static void main(String[] args) {
//      1. Lệnh xuất: xuất dữ liệu dưới terminal
//         print và println (Snippet: sout + Enter (hoặc Tab))
//
//        int x=1;
//        System.out.print("Hello testing 14\n");
//        System.out.print("Hello Lụa " + x + "\n");
//        System.out.println(x);
//        //printf: c
//        System.out.printf("Năm nay %d tuổi", x);
//        2. Biến: tạo ra một khu vực để lưu trữ dữ liệu trên bộ nhớ
//        cú pháp: <kiểu giữ liệu><tên biên> = <giá trị>
//        Kiểu dữ liệu
        /*
         * String: chuỗi
         * float/double: số thập phân với float là 7,8 số sau dấu phẩy; double: 15-16 số sau dấu phẩy
         * int: số nguyên
         * boolean: true/false
         * */
//        String ten = "Lua";
//        int tuoi = 27;
//        float chieuCao = 173;
//        Boolean isStudent1 = false;
//        boolean isStudent2 = true;
        /*
         * cách đặt tên biến
         * chữ đầu viết thường
         * chữ thứ 2 viết hoa
         * những từ khóa của Java không được xài public,..
         * */
        //      System.out.printf("Tôi tên là %s, năm nay %d tuổi, cao %.1f cm",ten,tuoi,chieuCao);
        /*
         * %f là có nhiều số 0, có thể dùng %.1f, %.2f, %.0f để hạn chế số 0
         *
         * */
        //  System.out.println(isStudent1 + " và " + isStudent2);
        //3. Scanner: dùng để nhận dữ liệu từ người dùng
        Scanner sc = new Scanner(System.in);
        // System.out.println("Nhập họ và tên: ");
        //String fullName = sc.nextLine();//nextLine: kiểu string, nextInt: kiểu int, nextDouble: số thực
        //System.out.println("Ho va ten " + fullName);
        /*
         * Nhập và in thông tin học sinh gồm tên tuổi trường lớp
         *
         * */
//
//        System.out.println("Nhập họ tên: ");
//        String ten1 = sc.nextLine();
//        System.out.println("Nhập tuổi: ");
//        int tuoi1 = sc.nextInt();
        //   sc.nextLine(); // khi dùng int nextInt () kề với nextString(), khi người dùng nhập có phím enter, oô tình \n nằm lại trong bộ nhớ đệm
        //nên thêm một sc.nextLine vô để bỏ
//        System.out.println("Nhập trường: ");
//        String school = sc.nextLine();
//        System.out.println("Nhập lớp: ");
//        String lop = sc.nextLine();
//        System.out.println("Bạn tên là " + ten1 + ", học lớp " + lop + " Trường " + school + ". Năm nay " + tuoi1 + " tuổi.");
// 4. Toán tử
        /*
         * Số học: + - * / (chia) và % (chia lấy phần dư
         *
         *
         * */
//        int soA = 5;
//        int soB = 10;
//        int tinhTong = soA + soB;
//        int tinhHieu = soB - soA;
//        int tinhTich = soA * soB;
//        int tinhThuong = soA / soB;
//        int tinhDu = soA % soB;
//        System.out.println("Tổng: " + tinhTong);
//        System.out.println("Hiệu: " + tinhHieu);
//        System.out.println("Tích: " + tinhTich);
//        System.out.println("Thương: " + tinhThuong);
//        System.out.println("Dư: " + tinhDu);
        /*
         * 4.2. Toán tử so sánh
         * So sánh bằng: ==
         *
         *
         * */
//        int soA = 5;
//        int soB = 10;
//        Boolean kp1 = soA == soB;// kết quả chỉ có thể là true hoặc false
//        Boolean kp5 = soA != soB;
//        Boolean kq3 = soA > soB;
//        Boolean kq2 = soA > soB;
//        Boolean kq4 = soA <= soB;
//
//        System.out.println("kết quả" + kp1);
//        System.out.println("kết quả" + kq2);
//        System.out.println("kết quả" + kq3);
//        System.out.println("kết quả" + kq4);

//kiểu string và lớp đối tường String (chữ hoa vs chữ thường)
//khởi tạo trực tiếp hoặc new string VD: a = "hello"; b = "Hello" vs c = new string ("hello")
//    Equal để so sánh string
        String a = "Hello";
        String b = "Hello";
        System.out.println(System.identityHashCode(a)); //tim toi vi tri tren string pool
        System.out.println(System.identityHashCode(b));
        String c = new String("Hello");
        System.out.println(System.identityHashCode(c));
        Boolean kq6 = b.equals(c);
        Boolean kq7 = a.equals(b);
        Boolean kq8 = c.equals(a);
        Boolean kq9 = a == b; //true
        Boolean kq10 = b ==c; //false
        Boolean kq11 = a == c; //false



        System.out.println("" + kq6);
        System.out.println("" + kq7);
        System.out.println("" + kq8);

        System.out.println("" + kq9);
        System.out.println("" + kq10);
        System.out.println("" + kq11);
    }
}
