package languages.lab4.DepositProject;

import java.util.Objects;

public class Deposit {
    private double principal; // начальная сумма P
    private double rate; // годовая ставка в десятичной дроби r
    private double years; // на сколько лет брали

    public Deposit(double principal, double rate, double years)
    {
        if (principal <= 0)
        {
            System.out.println("Сумма должна быть положительной! Установлено стандартное значение 1000");
            this.principal = 1000;
        }
        else
        {
            this.principal = principal;
        }

        if (rate < 0) {
            System.out.println("Ставка не может быть отрицательной. Установлено значение 0");
            this.rate = 0;
        } else {
            this.rate = rate;
        }

        if (years <= 0) {
            System.out.println("Срок должен быть положительным! Установлено значение 1");
            this.years = 1;
        }
        else
        {
            this.years = years;
        }
    }

    public double getPrincipal() {
        return principal;
    }

    public double getRate() {
        return rate;
    }

    public double getYears() {
        return years;
    }

    public double calculateFinalAmount()
    {
        return principal * (1 + rate * years);
    }

    @Override
    public String toString() {
        return "Deposit{principal=" + principal + ", rate=" + rate + ", years=" + years + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Deposit deposit = (Deposit) obj;
        return Double.compare(deposit.principal, principal) == 0 &&
                Double.compare(deposit.rate, rate) == 0 &&
                Double.compare(deposit.years, years) == 0;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(principal, rate, years);
    }
}

