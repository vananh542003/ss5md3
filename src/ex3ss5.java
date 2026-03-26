import java.util.Scanner;

public class ex3ss5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Nhập chuỗi từ bàn phím
        System.out.println("Nhập vào chuỗi của bé:");
        String input = sc.nextLine();

        // 2. Sử dụng replaceAll để thay thế tất cả số từ 0-9 bằng dấu *
        // [0-9] là biểu thức chính quy đại diện cho mọi chữ số
        String result = input.replaceAll("[0-9]", "*");

        // 3. In kết quả ra màn hình
        System.out.println("Chuỗi sau khi đã mã hóa: " + result);

        sc.close();
    }
}