package emu.experimental.jfr.rest.dto;

public record PaymentRequest(
        String paymentId,
        double amount) {

}
