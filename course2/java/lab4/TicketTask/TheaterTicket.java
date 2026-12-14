package languages.lab4.TicketTask;
import java.util.Objects;

public class TheaterTicket extends Ticket {
    private String category; // VIP / стандарт / эконом

    public TheaterTicket(String number, String passengerName, double price, String date, String category) {
        super(number, passengerName, price, date);
        this.category = category;
    }

    @Override
    public double calculateFinalPrice() {
        switch (category) {
            case "VIP": return getPrice() * 2.0;
            case "эконом": return getPrice() * 0.7;
            default: return getPrice(); // стандарт
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", category='" + category + "'";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        TheaterTicket that = (TheaterTicket) o;
        return Objects.equals(category, that.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), category);
    }
}
