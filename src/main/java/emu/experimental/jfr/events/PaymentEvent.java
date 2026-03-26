package emu.experimental.jfr.events;

import jdk.jfr.Category;
import jdk.jfr.Description;
import jdk.jfr.Label;
import jdk.jfr.Name;

@Category({ "Payment" })
@Name("Payment Created")
@Label("Payment Created")
public class PaymentEvent extends jdk.jfr.Event {
    @Description("Payment ID")
    private String paymentId;

    @Description("Amount")
    private double amount;

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
