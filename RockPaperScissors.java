import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String p1Choice, p2Choice;

        do {
            System.out.println("--------------------------------");
            System.out.println("กรุณาเลือก: ค้อน, กรรไกร, กระดาษ");

            System.out.print("ผู้เล่น 1 (พิมพ์คำตอบ): ");
            p1Choice = scanner.next();

            System.out.print("ผู้เล่น 2 (พิมพ์คำตอบ): ");
            p2Choice = scanner.next();

            if (p1Choice.equals(p2Choice)) {
                System.out.println(">> ผลลัพธ์: เสมอ! (เหมือนกัน) กรุณาเป่าใหม่ <<");
            } else {
                boolean p1Wins = false;

                if (p1Choice.equals("ค้อน") && p2Choice.equals("กรรไกร")) {
                    p1Wins = true;
                } else if (p1Choice.equals("กรรไกร") && p2Choice.equals("กระดาษ")) {
                    p1Wins = true;
                } else if (p1Choice.equals("กระดาษ") && p2Choice.equals("ค้อน")) {
                    p1Wins = true;
                }

                if (p1Wins) {
                    System.out.println(">> ผลลัพธ์: Player 1 ชนะ! <<");
                } else {
                    System.out.println(">> ผลลัพธ์: Player 2 ชนะ! <<");
                }
                break; 
            }

        } while (p1Choice.equals(p2Choice));

        System.out.println("จบเกม");
        scanner.close();
    }
}