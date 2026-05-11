package model;

public class Voucher {
    private String voucherCode;
    private int discountAmount;
    private boolean active;

    public Voucher() {}

    public Voucher(String voucherCode, int discountAmount, boolean active) {
        this.voucherCode = voucherCode;
        this.discountAmount = discountAmount;
        this.active = active;
    }

    public String getVoucherCode() { return voucherCode; }
    public void setVoucherCode(String voucherCode) { this.voucherCode = voucherCode; }

    public int getDiscountAmount() { return discountAmount; }
    public void setDiscountAmount(int discountAmount) { this.discountAmount = discountAmount; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}