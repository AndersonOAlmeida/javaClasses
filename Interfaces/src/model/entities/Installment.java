package model.entities;

import java.util.Date;

public class Installment {
    private Date dueDate;
    private Double amount;

    /* Getters e Setters */
    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    /* Construtores */
    public Installment() {}

    public Installment(Date dueDate, double amount) {
        setDueDate(dueDate);
        setAmount(amount);
    }
}
