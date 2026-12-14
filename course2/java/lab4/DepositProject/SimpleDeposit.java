package languages.lab4.DepositProject;
import java.util.Objects;

public class SimpleDeposit extends Deposit {
    private String currency; // собственное поле — валюта

    public SimpleDeposit(double principal, double rate, double years, String currency) {
        super(principal, rate, years); // вызов конструктора родителя
        this.currency = currency;
    }

    public String getCurrency() {
        return currency;
    }

    @Override
    public double calculateFinalAmount() {
        return getPrincipal() * (1 + getRate() * getYears());
    }

    @Override
    public String toString() {
        return "SimpleDeposit{" +
                "principal=" + getPrincipal() +
                ", rate=" + getRate() +
                ", years=" + getYears() +
                ", currency='" + currency + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        SimpleDeposit that = (SimpleDeposit) o;
        return Objects.equals(currency, that.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), currency);
    }
}