package emu.experimental.jfr.rest;

import org.springframework.web.bind.annotation.RestController;

import emu.experimental.jfr.domain.CreatePaymentUseCase;
import emu.experimental.jfr.domain.PaymentModel;
import emu.experimental.jfr.rest.dto.PaymentRequest;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/v1")
public class PaymentController {

    private final CreatePaymentUseCase createPaymentUseCase;

    public PaymentController(CreatePaymentUseCase createPaymentUseCase) {
        this.createPaymentUseCase = createPaymentUseCase;
    }

    @PostMapping("/payments")
    public ResponseEntity<?> makePayment(@RequestBody PaymentRequest request) {

        createPaymentUseCase.execute(toPaymentModel(request));

        return ResponseEntity.created(URI.create("/payments/" + request.paymentId())).build();
    }

    private PaymentModel toPaymentModel(PaymentRequest request) {
        return new PaymentModel(request.paymentId(), request.amount());
    }
}
