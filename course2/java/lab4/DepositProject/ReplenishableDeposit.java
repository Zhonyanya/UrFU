package languages.lab4.DepositProject;
import java.util.Objects;

public class ReplenishableDeposit extends Deposit {
    private double monthlyAddition; // ежемесячное пополнение

    public ReplenishableDeposit(double principal, double rate, double years, double monthlyAddition) {
        super(principal, rate, years);
        if (monthlyAddition < 0) {
            System.out.println("Пополнение не может быть отрицательным. Установлено значение 0.");
            this.monthlyAddition = 0;
        } else {
            this.monthlyAddition = monthlyAddition;
        }
    }

    public double getMonthlyAddition() { return monthlyAddition; }

    // Формула: итог = P*(1+r*t) + monthlyAddition * 12 * t * (1 + r/2)
    @Override
    public double calculateFinalAmount() {
        double base = getPrincipal() * (1 + getRate() * getYears());
        double months = getYears() * 12;
        double additions = monthlyAddition * months;
        double interestOnAdditions = monthlyAddition * months * getRate() / 2;
        return base + additions + interestOnAdditions;
    }

    @Override
    public String toString() {
        return "ReplenishableDeposit{" +
                "principal=" + getPrincipal() +
                ", rate=" + getRate() +
                ", years=" + getYears() +
                ", monthlyAddition=" + monthlyAddition + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        ReplenishableDeposit that = (ReplenishableDeposit) o;
        return Double.compare(that.monthlyAddition, monthlyAddition) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), monthlyAddition);
    }
}