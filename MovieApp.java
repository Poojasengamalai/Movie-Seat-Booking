import java.util.*;
public class MovieApp {
    public void start() {
        Booking b = new Booking();
        Scanner sc = new Scanner(System.in);
        int ch;
        do {
            System.out.println("\n1.View 2.Book 3.Cancel 4.Exit");
            ch = sc.nextInt();
            try {
                if (ch == 1) b.display();
                else if (ch == 2 || ch == 3) {
                    System.out.print("Enter seat: ");
                    String s = sc.next().toUpperCase();
                    if (ch == 2) b.book(s);
                    else b.cancel(s);
                }
                else if (ch != 4) System.out.println("Invalid choice!");
            } catch (BookingException e) {
                System.out.println(e.getMessage());
            }
        } while (ch != 4);
        sc.close();
    }
}
