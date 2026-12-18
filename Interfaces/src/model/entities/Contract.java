package model.entities;

import java.util.Date;
import model.entities.Installment;

public class Contract {
    /* Atributos */
    private Integer number;
    private Date date;
    private Double totalValue;

    /* Composições */
    private Installment installments;

    /* Getters e Setters */
    public Integer getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(Double totalValue) {
        this.totalValue = totalValue;
    }

    public Installment getInstallment() {
        return installments;
    }

    public void setInstallment(Installment installment) {
        this.installments = installment;
    }

    /* Construtores */
    public Contract() {  }

    public Contract(int number, Date date, double totalValue, Installment installment) {
        setDate(date);
        setNumber(number);
        setTotalValue(totalValue);
        setInstallment(installment);
    }
}
