import java.util.Scanner;
import java.util.Random;

public class ex7ss5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // 1. Nhập độ dài n
        System.out.print("Nhập độ dài n (1-1000): ");
        int n = sc.nextInt();

        // Kiểm tra điều kiện n
        if (n < 1 || n > 1000) {
            System.out.println("Bé ơi, n phải nằm trong khoảng từ 1 đến 1000 nhé!");
            return;
        }

        // 2. Kho nguyên liệu (Chữ hoa, chữ thường và số)
        String characterSet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "abcdefghijklmnopqrstuvwxyz"
                + "0123456789";

        // 3. Dùng StringBuilder để đạt hiệu suất cao nhất
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            // Chọn một vị trí ngẫu nhiên từ 0 đến độ dài của characterSet - 1
            int randomIndex = random.nextInt(characterSet.length());

            // Lấy ký tự tại vị trí đó và nối vào chuỗi
            char randomChar = characterSet.charAt(randomIndex);
            sb.append(randomChar);
        }

        // 4. In kết quả
        System.out.println("Chuỗi ngẫu nhiên của bé là:");
        System.out.println(sb.toString());

        sc.close();
    }
}