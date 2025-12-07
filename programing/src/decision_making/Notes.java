package decision_making;

import java.util.Scanner;

public class Notes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the amount: ");
        int amount = sc.nextInt();

        int totalNotes = 0;

        int[] notes = {500, 200, 100, 50, 20, 10};

        System.out.println("\nCurrency Count:");

        for (int i = 0; i < notes.length; i++) {
            int count = amount / notes[i];

            if (count != 0) {
                System.out.println(notes[i] + " x " + count + " = " + (notes[i] * count));
                totalNotes += count;
            }

            amount = amount % notes[i];
        }

        System.out.println("\nRemaining amount (less than 10): " + amount);
        System.out.println("Total number of notes: " + totalNotes);
    }
}
/*import java.util.Scanner;

public class CountNotes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the amount: ");
        int amount = sc.nextInt();

        int totalNotes = 0;

        if (amount >= 500) {
            int count = amount / 500;
            System.out.println("500 x " + count + " = " + (500 * count));
            totalNotes += count;
            amount = amount % 500;
        }

        if (amount >= 200) {
            int count = amount / 200;
            System.out.println("200 x " + count + " = " + (200 * count));
            totalNotes += count;
            amount = amount % 200;
        }

        if (amount >= 100) {
            int count = amount / 100;
            System.out.println("100 x " + count + " = " + (100 * count));
            totalNotes += count;
            amount = amount % 100;
        }

        if (amount >= 50) {
            int count = amount / 50;
            System.out.println("50 x " + count + " = " + (50 * count));
            totalNotes += count;
            amount = amount % 50;
        }

        if (amount >= 20) {
            int count = amount / 20;
            System.out.println("20 x " + count + " = " + (20 * count));
            totalNotes += count;
            amount = amount % 20;
        }

        if (amount >= 10) {
            int count = amount / 10;
            System.out.println("10 x " + count + " = " + (10 * count));
            totalNotes += count;
            amount = amount % 10;
        }

        System.out.println("\nRemaining amount: " + amount);
        System.out.println("Total number of notes: " + totalNotes);
    }
}
*/