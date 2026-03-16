import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Buoi_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //4.3 Toán tử gán: "="; +=, -=, *=,/=
//        String  ngay = "thứ 2: 0.9.03.2026";
//        int soA = 10;
//        soA = soA + 5;
//        //tuong duong với
//        soA += 5;
//        System.out.println("soA: " + soA);
//        soA -= 5;
//        System.out.println("soA: " + soA);
//        soA *= 5;
//        System.out.println("soA: " + soA);
//        soA /= 5;
//        System.out.println("soA: " + soA);

        //==================================================================
        //4.4. Toán tử logic: &&, ||, !: sử dụng những biến kiểu boolean
        // &&: một điều kiện sai thì kết quả trả false
//        Boolean logicA = true;
//        Boolean logicB = false;
//        Boolean logicC = true;
//        Boolean ketQua1 = logicA && logicB && logicC;
//        System.out.println("ketQua1: " + ketQua1);

        // || (hoặc): nếu một điều kiện đúng thì kết quả trả về true
//        Boolean logicD = false;
//        Boolean logicE = false;
//        Boolean logicF = true;
//        Boolean ketQua2 = logicD||logicE||logicF;
//        System.out.println("ketQua2: " + ketQua2);

        //!: phủ định - đảo ngược kết quả
       // System.out.println("Phủ định của ketQua2: " + !ketQua2);

        // tiền tố và hậu tố: ++, --

        //=================================================================
        //Cấu trúc câu điều kiện
        // if statement:
        // if (điều kiện đúng){thực hiện logic};
//        int thu = 2;
//        if (thu == 2 || thu == 6){
//            System.out.println("Hôm nay tôi cần đi học");
//        }

        // if else statement
        // if (điều kiện đúng) {thực hiện logic} else {nếu không thì thực hiện logic này}
        // if (đk đúng) {logic A} else if (điều kiện đúng){logic B} else {logicC}

//=================================================================
        // switch case statement
        // switch (điều kiện cần kiểm tra)
        //case giá trị 1: thực hiện logic 1; break;
        //case giá trị 2: thực hiện logic 2; break;
        //default: thực hiện logic mặc định; break;
        //default chỉ xảy ra nếu không có giá trị nào khớp với đk
//        int soC = 2;
//        switch (soC){
//            case 1:
//                System.out.println("So C là 1");
//                break;
//            case 2:
//                System.out.println("So C là 2");
//                break;
//            case 3:
//                System.out.println("So C là 3");
//                break;
//            default:
//                System.out.println("C không phải là 1, 2, 3");
//                break;
//        }

        ///
//        switch (soC){
//            case 1:
//                System.out.println("So C là 1");
//                break;
//            case 2:
//            case 3:
//                System.out.println("So C là 2 hoặc 3");
//                break;
//            default:
//                System.out.println("C không phải là 1, 2, 3");
//                break;
//        }
        //=================================================================
        //Loop
        //cú pháp: while (điều kiện đúng){thực hiệp logic) chỉ dùng nếu điều kiện không còn đúng nữa
//        int i = 1;
//        while (i <= 3){
//            System.out.println("Vòng lặp thứ " + i );
//            i +=1;
//        }
//        //For
//        for (int j = 0; j < 4 ; j++) {
//            System.out.println("Vòng lặp thứ " + (j + 1));
//        }

        //Vòng lặp do--while: sẽ thực hiện ít nhất một lần logic; sau đó mới kiểm tra điều kiện để tiếp tục
        int soF = 1;
        do {
            System.out.println(soF);
            soF++;
        }while(soF<=3);

        //For
        //Cú pháp: for (giá trị khởi tạo; điều kiện đun; giá trị thay đổi){thực hiêjn logic)
        //lưu ý: dùng khi biết được số lần lặp cụ thể
        for (int i = 0; i < 5 ; i++) {
            System.out.println("i = " + i);
        }
        //If else statment
        //Toán tư3 3 ngôi:
        //Cú pháp: điều kiện đúng? thực hiẹn logic A có kết quả:thực hiện logic B
        int diem = 90;
        System.out.println(diem >= 80? "Hoc Sinh Gioi":"Hoc Sinh chưa đạt đk");

    }

}
