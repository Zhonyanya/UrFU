package languages.lab4.TicketTask;

import java.util.Objects;

public class AirTicket extends Ticket {
    private double baggageWeight;

    public AirTicket(String number, String passengerName, double price, String date, double baggageWeight)
    {
        super(number, passengerName, price, date);
        this.baggageWeight = baggageWeight;
    }

    @Override
    public double calculateFinalPrice() {
        if (baggageWeight > 20)
        {
            return getPrice() + 100 * (baggageWeight - 20);
        }
        return getPrice();
    }

    @Override
    public String toString() {
        return super.toString() + ", baggageWeight=" + baggageWeight;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        AirTicket that = (AirTicket) obj;
        return Double.compare(that.baggageWeight, baggageWeight) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), baggageWeight);
    }
}
