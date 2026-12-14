package languages.lab4.TicketTask;

import java.util.Objects;

public class TrainTicket extends Ticket {
    private int wagonNumber;

    public TrainTicket(String number, String passengerName, double price, String date, int wagonNumber)
    {
        super(number, passengerName, price, date);
        this.wagonNumber = wagonNumber;
    }

    @Override
    public double calculateFinalPrice() {
        return getPrice() + 50;
    }

    @Override
    public String toString() {
        return super.toString() + ", wagonNumber=" + wagonNumber;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj))
        {
            return false;
        }
        TrainTicket that = (TrainTicket) obj;
        return wagonNumber == that.wagonNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), wagonNumber);
    }
}
