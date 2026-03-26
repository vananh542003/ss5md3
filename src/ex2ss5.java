public class ex2ss5{
    public static void main(String[] args) {
        // 1. Khởi tạo chuỗi ban đầu với StringBuilder
        StringBuilder sb = new StringBuilder("Hello, Java World!");

        // In chuỗi ban đầu
        System.out.println("Chuỗi ban đầu: " + sb.toString());

        // 2. Xóa các ký tự từ vị trí 5 đến 9
        // Vị trí 5 là dấu phẩy ',', vị trí 6 là dấu cách, vị trí 7 là chữ 'J', vị trí 8 là chữ 'a'
        sb.delete(5, 9);
        System.out.println("Chuỗi sau khi xóa (vị trí 5-9): " + sb.toString());

        // 3. Thay thế đoạn "World" bằng "Universe"
        // Lúc này chuỗi đã bị cắt,  cần tìm vị trí mới của chữ "World"
        int start = sb.indexOf("World");
        int end = start + "World".length();

        if (start != -1) {
            sb.replace(start, end, "Universe");
        }
        System.out.println("Chuỗi sau khi thay thế World bằng Universe: " + sb.toString());
    }
}
