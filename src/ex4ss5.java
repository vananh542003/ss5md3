import java.util.Scanner;

public class ex4ss5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Nhập liệu
        System.out.println("Nhập địa chỉ email của bé:");
        String input = sc.nextLine();

        // 2. Xử lý: Loại bỏ khoảng trắng thừa ở hai đầu
        String email = input.trim();

        // 3. Định nghĩa Biểu thức chính quy (Regex)
        // ^: Bắt đầu chuỗi
        // $: Kết thúc chuỗi
        String regex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$";

        // 4. Kiểm tra và xuất kết quả
        // Phương thức matches() sẽ trả về true nếu chuỗi khớp hoàn toàn với regex
        if (email.matches(regex)) {
            System.out.println("Email hợp lệ");
        } else {
            System.out.println("Email không hợp lệ");
        }

        sc.close();
    }
}