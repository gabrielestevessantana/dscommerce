package com.ferali.dscommerce.entities;

public enum OrderStatus {
    ;

    private int WAITING_PAYMENT;
    private int PAID;
    private int SHIPPED;
    private int DELIVERED;
    private int CANCELLED;

    public int getWAITING_PAYMENT() {
        return WAITING_PAYMENT;
    }

    public void setWAITING_PAYMENT(int WAITING_PAYMENT) {
        this.WAITING_PAYMENT = WAITING_PAYMENT;
    }

    public int getPAID() {
        return PAID;
    }

    public void setPAID(int PAID) {
        this.PAID = PAID;
    }

    public int getSHIPPED() {
        return SHIPPED;
    }

    public void setSHIPPED(int SHIPPED) {
        this.SHIPPED = SHIPPED;
    }

    public int getDELIVERED() {
        return DELIVERED;
    }

    public void setDELIVERED(int DELIVERED) {
        this.DELIVERED = DELIVERED;
    }

    public int getCANCELLED() {
        return CANCELLED;
    }

    public void setCANCELLED(int CANCELLED) {
        this.CANCELLED = CANCELLED;
    }
}
