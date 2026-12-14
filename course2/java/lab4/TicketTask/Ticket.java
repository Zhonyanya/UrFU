package languages.lab4.TicketTask;

import java.util.Objects;

public class Ticket {
    private String number;
    private String passengerName;
    private double price;
    private String date;

    public Ticket(String number, String passengerName, double price, String date)
    {
        this.number = number;
        this.passengerName = passengerName;
        this.price = price;
        this.date = date;
    }

    public String getNumber()
    {
        return number;
    }

    public String getPassengerName()
    {
        return passengerName;
    }

    public double getPrice()
    {
        return price;
    }

    public String getDate()
    {
        return date;
    }

    public String getDescription()
    {
        return "Билет №" + number + ", " + passengerName + ", дата: " + date + ", цена: " + price;
    }

    public double calculateFinalPrice()
    {
        return price;
    }

    @Override
    public String toString() {
        return "Ticket{number='" + number + "', passengerName='" + passengerName + "', price=" + price + ", date='" + date + "'}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
        {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass())
        {
            return false;
        }
        Ticket ticket = (Ticket) obj;
        return Double.compare(ticket.price, price) == 0 &&
                Objects.equals(ticket.number, number) &&
                Objects.equals(ticket.passengerName, passengerName) &&
                Objects.equals(ticket.date, date);
    }

    public int hashCode()
    {
        return Objects.hash(number, passengerName, price, date);
    }
}
