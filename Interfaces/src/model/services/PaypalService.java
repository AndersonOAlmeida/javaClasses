package model.services;

public class PaypalService implements OnlinePaymentService {
    /* Métodos */
    public Double paymentFee(Double amount) {
        return amount;
    }

    public Double interest(Double amount, Integer months) {
        Double total = amount * months;
        return total;
    }
}
