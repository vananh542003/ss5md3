import java.util.Scanner;

public class ex1sss5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Nhập dữ liệu
        System.out.println("Nhập vào chuỗi văn bản:");
        String input = sc.nextLine();

        System.out.println("Nhập vào từ cần tìm:");
        String key = sc.nextLine();

        // 2. Dùng trim() để làm sạch từ cần tìm (tránh người dùng gõ thừa dấu cách)
        String cleanKey = key.trim();

        // 3. Dùng indexOf() để tìm
        int position = input.indexOf(cleanKey);

        // 4. Thông báo kết quả
        if (position != -1) {
            System.out.println("Tìm thấy '" + cleanKey + "' tại vị trí: " + position);
        } else {
            System.out.println("Rất tiếc, không tìm thấy từ '" + cleanKey + "' trong văn bản.");
        }
    }
    }
