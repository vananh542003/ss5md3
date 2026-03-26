import  java.util.Scanner;
public class ex8ss5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("nhap chuoi can nen");
        String inpt = input.nextLine();

        if (input==null|| input.isEmpty()){
            System.out.println("ket qua:\"\"");
            return;
        }
        StringBuilder compressed = new StringBuilder();
        int n = input.length();
        for (int i = 0; i < n; i++) {
            char currentChar = inpt.charAt(i);
            int count = 1 ;
           while(i+1<n && currentChar==inpt.charAt(i+1)) {
               i++;
           }
           compressed.append(currentChar).append(count);

        }
        System.out.println("Chuỗi sau khi nén: " + compressed.toString());

        sc.close();
    }
}
