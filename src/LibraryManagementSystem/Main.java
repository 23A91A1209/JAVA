
package LibraryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<LibraryItem> items = new ArrayList<>();

        items.add(new Book(101, "Python"));
        items.add(new Magazine(102, "Technology Today"));
        items.add(new DVD(103, "Java Tutorial"));

        for (LibraryItem it : items) {
            System.out.println("ID: " + it.getId());
            System.out.println("Title: " + it.getTitle());
            System.out.println("Loan days: " + it.getLoanDays());
            System.out.println("Fine for 5 days: " + it.calculatedFine(5));
            System.out.println("----------------------");
        }

        Member member = new Member();

        Book b1 = new Book(201, "Java");
        Magazine m1 = new Magazine(202, "Science");
        DVD d1 = new DVD(203, "Java Tutorial");
        Book b2 = new Book(204, "Python");

        System.out.println("\nBORROWING ITEMS");
        try {
            member.borrowItem(b1);
            System.out.println("Book borrowed successfully");

            member.borrowItem(m1);
            System.out.println("Magazine borrowed successfully");

            member.borrowItem(d1);
            System.out.println("DVD borrowed successfully");

            member.borrowItem(b2);
            System.out.println("Fourth item borrowed successfully");

        } catch (LimitExceededException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        System.out.println("\nRETURNING ITEM");

        double fine = member.returnItem(b1, 5);
        System.out.println("Fine to pay: " + fine);

        System.out.println("\nEQUALS AND HASHCODE");

        Book b3 = new Book(101, "Different Java Book");

        System.out.println("Are items equal? " + items.get(0).equals(b3));

        System.out.println("HashCode 1: " + items.get(0).hashCode());

        System.out.println("HashCode 2: " + b3.hashCode());


    }
}
