public class Wedding extends bookings {

    private int cateringStaffNo;

    public Wedding(String theme, int guestNo, int price, int cateringStaffNo) {
        super(theme, guestNo, price);
        this.cateringStaffNo = cateringStaffNo;
    }

    public int getCateringStaff() {
        return this.cateringStaffNo;
    }

    @Override
    public int ReceiptPrice() {
        int Staffcharge = getCateringStaff() * 14;
        return getPrice() + Staffcharge;
    }
}
