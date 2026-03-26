package emu.experimental.jfr.domain;

import org.springframework.stereotype.Component;

import emu.experimental.jfr.events.PaymentEvent;

@Component
public class CreatePaymentUseCase {

    public void execute(PaymentModel paymentModel) {
        try {

            PaymentEvent paymentEvent = new PaymentEvent();
            paymentEvent.setPaymentId(paymentModel.paymentId());
            paymentEvent.setAmount(paymentModel.amount());

            paymentEvent.begin();
            Thread.sleep(100);
            paymentEvent.commit();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
