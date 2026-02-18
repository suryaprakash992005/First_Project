package decision_making;


import java.util.Scanner;

public class Notes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the amount: ");
        int amount = sc.nextInt();

        int totalNotes = 0,count=0;

        if (amount >= 500) {
            count = amount / 500;
            System.out.println("500 :" + count );
            totalNotes += count;
            amount = amount % 500;
            // amount=amount - (count * 500);
        }

        if (amount >= 200) {
            count = amount / 200;
            System.out.println("200 : " + count );
            totalNotes += count;
            amount = amount % 200;
        }

        if (amount >= 100) {
            count = amount / 100;
            System.out.println("100 :" + count );
            totalNotes += count;
            amount = amount % 100;
        }

        if (amount >= 50) {
            count = amount / 50;
            System.out.println("50 : " + count );
            totalNotes += count;
            amount = amount % 50;
        }

        if (amount >= 20) {
             count = amount / 20;
            System.out.println("20 :" + count);
            totalNotes += count;
            amount = amount % 20;
        }

        if (amount >= 10) {
            count = amount / 10;
            System.out.println("10 : " + count);
            totalNotes += count;
            amount = amount % 10;
        }

        System.out.println("\nRemaining amount: " + amount);
        System.out.println("Total number of notes: " + totalNotes);
    }
}