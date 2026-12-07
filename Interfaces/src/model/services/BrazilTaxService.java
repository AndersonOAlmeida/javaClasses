package model.services;

public class BrazilTaxService implements TaxService {
    /* Methods */
    public double tax(double amount) {
        /* Calculo de imposto baseado no valor final do aluguel */
        if (amount <= 100.00) {
            return amount * .2;
        } else {
            return amount * .15;
        }
    }
}
