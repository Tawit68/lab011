import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("ชื่อนักศึกษา: ");
        String name = scanner.nextLine();

        System.out.print("ระบุคะเเนนกลางภาคของนักศึกษา: ");
        int mid = scanner.nextInt();

        System.out.print("ระบุคะเเนนปลายภาคของนักศึกษา: ");
        int fin = scanner.nextInt();

        System.out.print("คะเเนนเก็บของนักศึกษา: ");
        int acp = scanner.nextInt();

        int sum = mid + fin + acp;

        String grade = scanner.nextLine();

        if (sum >= 80 - 100) {
            grade = "A";
        } else if (sum > 70 - 79) {
            grade = "B";
        } else if (sum > 60 - 69) {
            grade = "C";
        } else if (sum > 50 - 59) {
            grade = "D";
        } else if (sum > 49) {
            grade = "F";
        }

        System.out.println("ชื่อนักศึกษา: " + name);
        System.out.println("คะเเนนกลางภาค: " + mid);
        System.out.println("คะเเนนปลายภาค: " + fin);
        System.out.println("คะเเนนเก็บ: " + acp);
        System.out.println("คะเเนนรวม: " + sum);
        System.out.println("เกรดที่ได้: " + grade);

        scanner.close();
    }
}
