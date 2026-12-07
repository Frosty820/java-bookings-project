public class Birthday extends bookings {

    private int age;

    public Birthday(String theme, int guestNo, int price, int age) {
        super(theme, guestNo, price);
        this.age = age;
    }

    @Override
    public int ReceiptPrice() {
        if (this.age < 20) {
            return getPrice() + 100;
        } else {
            return getPrice() + 50;
        }
    }
}
