package languages.lab4.DepositProject;
import java.util.Objects;

public class CompoundDeposit extends Deposit {
    private int compoundsPerYear; // количество начислений в год n

    public CompoundDeposit(double principal, double rate, double years, int compoundsPerYear) {
        super(principal, rate, years);
        if (compoundsPerYear <= 0) {
            System.out.println("Количество начислений должно быть положительным. Установлено значение 1.");
            this.compoundsPerYear = 1;
        } else {
            this.compoundsPerYear = compoundsPerYear;
        }
    }

    public int getCompoundsPerYear() { return compoundsPerYear; }

    // Переопределяем. Формула сложного процента: A = P * (1 + r/n)^(n*t)
    @Override
    public double calculateFinalAmount() {
        double n = compoundsPerYear;
        return getPrincipal() * Math.pow((1 + getRate() / n), (n * getYears()));
    }

    @Override
    public String toString() {
        return "CompoundDeposit{" +
                "principal=" + getPrincipal() +
                ", rate=" + getRate() +
                ", years=" + getYears() +
                ", compoundsPerYear=" + compoundsPerYear + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        CompoundDeposit that = (CompoundDeposit) o;
        return compoundsPerYear == that.compoundsPerYear;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), compoundsPerYear);
    }
}