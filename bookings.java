public abstract class bookings implements Chargeable {

    private String theme;
    private int guestNo;
    private int price;

    public bookings(String theme, int guestNo, int price) {
        this.theme = theme;
        this.guestNo = guestNo;
        this.price = price;
    }

    public String getTheme() {
        return this.theme;
    }

    public int getGuestNo() {
        return this.guestNo;
    }

    public int getPrice() {
        return this.price;
    }

    public abstract int ReceiptPrice();

    public int ReceiptPrice(int Vat) {
        return this.price + Vat;
    }
}
