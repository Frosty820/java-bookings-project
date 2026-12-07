import java.util.ArrayList;

public class main {

    public static void main(String[] args) {

        ArrayList<bookings> system = new ArrayList<bookings>();

        bookings bday1 = new Birthday("Birthday", 15, 50, 15);
        bookings wedding1 = new Wedding("Wedding", 100, 1000, 20);

        system.add(bday1);
        system.add(wedding1);

        for (bookings d : system) {
            System.out.println("Theme:" + d.getTheme());
            System.out.println("GuestCount:" + d.getGuestNo());
            System.out.println("Final Price without Vat:" + d.ReceiptPrice());
        }

        System.out.println("Final Price with Vat and no extra charges :" + wedding1.ReceiptPrice(20));
        System.out.println("Final Price with Vat and no extra charges :" + bday1.ReceiptPrice(20));

        Chargeable c = wedding1;
        System.out.println("Interfaced wedding price:" + c.ReceiptPrice());
    }
}
