public class ex5ss5{
    public static void main(String[] args) {
        int soLanNoi = 100_000; //  100k lần để máy chạy không bị quá tải
        long startTime, endTime;

        // --- CUỘC ĐUA VỚI STRING ---
        String str = "Hello";
        startTime = System.currentTimeMillis();
        for (int i = 0; i < soLanNoi; i++) {
            str += " World"; // Mỗi lần nối là tạo một đối tượng mới hoàn toàn
        }
        endTime = System.currentTimeMillis();
        System.out.println("Thời gian của String: " + (endTime - startTime) + " ms");

        // --- CUỘC ĐUA VỚI STRINGBUFFER ---
        StringBuffer sBuffer = new StringBuffer("Hello");
        startTime = System.currentTimeMillis();
        for (int i = 0; i < soLanNoi; i++) {
            sBuffer.append(" World");
        }
        endTime = System.currentTimeMillis();
        System.out.println("Thời gian của StringBuffer: " + (endTime - startTime) + " ms");

        // --- CUỘC ĐUA VỚI STRINGBUILDER ---
        StringBuilder sBuilder = new StringBuilder("Hello");
        startTime = System.currentTimeMillis();
        for (int i = 0; i < soLanNoi; i++) {
            sBuilder.append(" World");
        }
        endTime = System.currentTimeMillis();
        System.out.println("Thời gian của StringBuilder: " + (endTime - startTime) + " ms");
    }
}
